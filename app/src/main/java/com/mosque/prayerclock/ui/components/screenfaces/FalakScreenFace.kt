package com.mosque.prayerclock.ui.components.screenfaces

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.mosque.prayerclock.R
import com.mosque.prayerclock.data.model.ClockType
import com.mosque.prayerclock.data.model.PrayerInfo
import com.mosque.prayerclock.data.model.PrayerType
import com.mosque.prayerclock.ui.components.*
import com.mosque.prayerclock.ui.components.screenfaces.shared.*
import com.mosque.prayerclock.ui.localizedStringResource
import com.mosque.prayerclock.ui.theme.LocalColorTheme
import com.mosque.prayerclock.utils.TimeUtils
import com.mosque.prayerclock.viewmodel.MainUiState
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime

/** The day as a single 24-hour ring: noon at the top, midnight at the bottom. */
object FalakScreenFace : ScreenFace {
    override val id = "falak"
    override val name = "Falak"
    override val description = "The whole day on one ring, with every prayer in its place"
    override val recommendedColorThemeId = "astral_indigo"
    override val usesFacePalette = true

    @Composable override fun Dashboard(
        data: ScreenDisplayData,
        callbacks: ScreenFaceCallbacks,
        modifier: Modifier,
    ) = FalakDashboard(data, callbacks, modifier)

    @Composable override fun Countdown(
        data: ScreenDisplayData,
        countdown: FullScreenCountdownData,
        modifier: Modifier,
    ) = FalakScene(
        modifier,
        fullScreenCountdownTitle(countdown.prayerName, countdown.prayerType, countdown.isIqamah, countdown.kind),
        "%02d:%02d".format(countdown.minutes, countdown.seconds),
        TimeUtils.formatTimeBasedOnPreference(countdown.targetTime, data.settings.show24HourFormat),
        remaining = 1f - countdown.elapsedFraction(),
    )

    @Composable override fun Dua(
        data: ScreenDisplayData,
        modifier: Modifier,
    ) = FalakDua(modifier)

    @Composable override fun FridayBayan(
        data: ScreenDisplayData,
        bayan: JummahData,
        modifier: Modifier,
    ) = FalakScene(
        modifier,
        localizedStringResource(R.string.jummah_in_progress_title),
        bayan.formattedRemaining(),
        localizedStringResource(R.string.jummah_prayer_reminder),
        remaining = 1f,
    )
}

/** Ring angle for a minute of the day: 00:00 at the bottom, 12:00 at the top, clockwise. */
private fun dayAngle(minuteOfDay: Float) = minuteOfDay / 1440f * 360f + 90f

@Composable private fun FalakDashboard(
    data: ScreenDisplayData,
    cb: ScreenFaceCallbacks,
    modifier: Modifier,
) {
    val c = LocalColorTheme.current
    BoxWithConstraints(modifier.background(c.backgroundMain).padding(horizontal = 20.dp, vertical = 12.dp)) {
        val s = rememberTvTextScale(maxWidth, maxHeight)
        Column(Modifier.fillMaxSize()) {
            FalakHeader(data, Modifier.height(s.heightDp(.12f)).fillMaxWidth())
            when (val state = data.mainState) {
                is MainUiState.Success -> {
                    val rows = prayerRows(state.prayerTimes, data.currentTime)
                    val next = resolveDisplayNextPrayer(rows, state.nextPrayer, data.currentTime, state.nextDayFajr)
                    Row(
                        Modifier.weight(1f).fillMaxWidth().clickable(onClick = cb.onOpenSettings),
                        horizontalArrangement = Arrangement.spacedBy(s.widthDp(.03f)),
                    ) {
                        FalakRing(data, rows, next, Modifier.weight(1f).fillMaxHeight())
                        FalakSide(data, rows, next, Modifier.weight(1f).fillMaxHeight())
                    }
                }

                else -> PrayerDataUnavailable(data, cb, Modifier.fillMaxSize())
            }
        }
    }
}

@Composable private fun FalakHeader(
    data: ScreenDisplayData,
    modifier: Modifier,
) {
    val c = LocalColorTheme.current
    val h = headerData(data)
    BoxWithConstraints(modifier) {
        val s = rememberTvTextScale(maxWidth, maxHeight)
        Row(Modifier.fillMaxSize(), verticalAlignment = Alignment.CenterVertically) {
            TvAutoSizeText(
                h.mosque, c.textPrimary, s.height(.46f), s.height(.20f),
                modifier = Modifier.weight(1.3f), fontWeight = FontWeight.Bold, maxLines = 1,
            )
            Column(Modifier.weight(1f), horizontalAlignment = Alignment.End) {
                TvAutoSizeText(
                    h.hijri, c.primaryAccent, s.height(.34f), s.height(.16f),
                    fontWeight = FontWeight.SemiBold, textAlign = TextAlign.End, maxLines = 1,
                )
                TvAutoSizeText(
                    buildString {
                        append("${h.weekday}, ${h.gregorian}")
                        if (h.weatherAvailable) append("  ${h.temperature}")
                    },
                    c.textSecondary, s.height(.27f), s.height(.13f), textAlign = TextAlign.End, maxLines = 1,
                )
            }
        }
    }
}

@Composable private fun FalakRing(
    data: ScreenDisplayData,
    rows: List<PrayerInfo>,
    next: PrayerInfo,
    modifier: Modifier,
) {
    val c = LocalColorTheme.current
    val local = data.currentTime.toLocalDateTime(TimeZone.currentSystemDefault())
    val nowMinute = local.hour * 60 + local.minute + local.second / 60f
    val countdown = inlineCountdown(data, next)
    val untilNext = ((minutesOfDay(countdown.targetTime) - nowMinute) % 1440f + 1440f) % 1440f
    val showCountdown = data.isCountdownVisibleForWeight
    val analog =
        !showCountdown && (data.settings.clockType == ClockType.ANALOG ||
            data.settings.clockType == ClockType.BOTH && (data.clock.minute / 2) % 2 != 0)
    val hourAngle by rememberClockwiseHandAngle(clockHourAngle(data.clock.hour12, data.clock.minute, data.clock.second), "falak_hour")
    val minuteAngle by rememberClockwiseHandAngle(clockMinuteAngle(data.clock.minute, data.clock.second), "falak_minute")
    val secondAngle by rememberClockwiseHandAngle(clockSecondAngle(data.clock.second), "falak_second")
    val sunrise = rows.firstOrNull { it.type == PrayerType.SUNRISE }?.let { minutesOfDay(it.azanTime) }
    val sunset = rows.firstOrNull { it.type == PrayerType.MAGHRIB }?.let { minutesOfDay(it.azanTime) }

    BoxWithConstraints(modifier, contentAlignment = Alignment.Center) {
        val d = minOf(maxWidth, maxHeight)
        val s = rememberTvTextScale(d, d)
        Canvas(Modifier.size(d)) {
            val band = size.minDimension * .034f
            val r = size.minDimension / 2f - band * 1.7f
            val arcTopLeft = Offset(center.x - r, center.y - r)
            val arcSize = Size(r * 2f, r * 2f)

            drawCircle(c.textPrimary.copy(alpha = .12f), r, center, style = Stroke(band))
            if (sunrise != null && sunset != null && sunset > sunrise) {
                // Daylight hours read as a brighter stretch across the top of the ring.
                drawArc(
                    c.primaryAccent.copy(alpha = .28f), dayAngle(sunrise.toFloat()),
                    (sunset - sunrise) / 1440f * 360f, false, arcTopLeft, arcSize, style = Stroke(band),
                )
            }
            repeat(24) { hour ->
                val angle = dayAngle(hour * 60f)
                drawLine(
                    c.textPrimary.copy(alpha = .32f),
                    polarOffset(center, r - band * 1.1f, angle),
                    polarOffset(center, r - band * if (hour % 6 == 0) 2.3f else 1.6f, angle),
                    band * .12f, StrokeCap.Round,
                )
            }
            drawArc(
                c.primaryAccent, dayAngle(nowMinute), untilNext / 1440f * 360f, false,
                arcTopLeft, arcSize, style = Stroke(band, cap = StrokeCap.Round),
            )
            rows.forEach { p ->
                val at = polarOffset(center, r, dayAngle(minutesOfDay(p.azanTime).toFloat()))
                if (p.type == next.type) {
                    drawCircle(c.backgroundMain, band * .95f, at)
                    drawCircle(c.primaryAccent, band * .95f, at, style = Stroke(band * .32f))
                } else {
                    drawCircle(if (p.type == PrayerType.SUNRISE) c.uiTertiary else c.textPrimary, band * .30f, at)
                }
            }
            drawProgressSunMarker(polarOffset(center, r, dayAngle(nowMinute)), band * 1.15f, c.primaryAccent)
            if (analog) {
                drawFaceDial(
                    center, r * .76f, c.textPrimary, c.primaryAccent,
                    hourAngle, minuteAngle, secondAngle.takeIf { data.clock.showSeconds },
                )
            }
        }
        if (!analog) {
            // Stays clear of the ring's inner hour ticks.
            Column(Modifier.width(d * .70f), horizontalAlignment = Alignment.CenterHorizontally) {
                if (showCountdown) {
                    TvAutoSizeText(
                        prayerWithEventLabel(next, countdown.isIqamah), c.textSecondary,
                        s.height(.065f), s.height(.035f), textAlign = TextAlign.Center, maxLines = 1,
                    )
                    TvAutoSizeText(
                        "%02d:%02d".format(countdown.minutes, countdown.seconds), c.primaryAccent,
                        s.height(.25f), s.height(.12f),
                        fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, maxLines = 1,
                    )
                    FaceTickClock(
                        clock = data.clock, primaryColor = c.textSecondary, mutedColor = c.textSecondary,
                        style = FaceClockStyle.Uniform, maxHeightFraction = .9f,
                        modifier = Modifier.fillMaxWidth().height(d * .09f),
                        horizontalArrangement = Arrangement.Center,
                        amLabel = localizedStringResource(R.string.am),
                        pmLabel = localizedStringResource(R.string.pm),
                    )
                } else {
                    FacePanelClock(
                        clock = data.clock, primaryColor = c.textPrimary, mutedColor = c.textSecondary,
                        modifier = Modifier.fillMaxWidth().height(d * .34f),
                        horizontalArrangement = Arrangement.Center,
                        amLabel = localizedStringResource(R.string.am),
                        pmLabel = localizedStringResource(R.string.pm),
                    )
                }
            }
        }
    }
}

@Composable private fun FalakSide(
    data: ScreenDisplayData,
    rows: List<PrayerInfo>,
    next: PrayerInfo,
    modifier: Modifier,
) {
    val c = LocalColorTheme.current
    val analog =
        !data.isCountdownVisibleForWeight && (data.settings.clockType == ClockType.ANALOG ||
            data.settings.clockType == ClockType.BOTH && (data.clock.minute / 2) % 2 != 0)
    BoxWithConstraints(modifier) {
        val s = rememberTvTextScale(maxWidth, maxHeight)
        Column(Modifier.fillMaxSize().padding(vertical = s.heightDp(.02f))) {
            if (analog) {
                FaceTickClock(
                    clock = data.clock, primaryColor = c.textPrimary, mutedColor = c.textSecondary,
                    style = FaceClockStyle.Uniform, maxHeightFraction = .9f,
                    modifier = Modifier.fillMaxWidth().height(s.heightDp(.12f)),
                    amLabel = localizedStringResource(R.string.am),
                    pmLabel = localizedStringResource(R.string.pm),
                )
            }
            Column(Modifier.weight(.34f).fillMaxWidth(), verticalArrangement = Arrangement.Center) {
                TvAutoSizeText(
                    localizedStringResource(R.string.next_prayer), c.textSecondary,
                    s.height(.045f), s.height(.03f), maxLines = 1,
                )
                TvAutoSizeText(
                    next.name, c.primaryAccent, s.height(.15f), s.height(.07f),
                    fontWeight = FontWeight.Bold, maxLines = 1,
                )
                TvAutoSizeText(
                    buildString {
                        append("${localizedStringResource(R.string.azan)} ")
                        append(TimeUtils.formatTimeBasedOnPreference(next.azanTime, data.settings.show24HourFormat))
                        next.iqamahTime?.let {
                            append("   ${localizedStringResource(R.string.iqamah)} ")
                            append(TimeUtils.formatTimeBasedOnPreference(it, data.settings.show24HourFormat))
                        }
                    },
                    c.textPrimary, s.height(.062f), s.height(.03f), fontWeight = FontWeight.SemiBold, maxLines = 1,
                )
            }
            Box(Modifier.fillMaxWidth().height(1.dp).background(c.textPrimary.copy(alpha = .22f)))
            FaceTimetable(data, rows, next.type, Modifier.weight(.66f).fillMaxWidth())
        }
    }
}

@Composable private fun FalakScene(
    modifier: Modifier,
    title: String,
    hero: String,
    footer: String,
    remaining: Float,
) {
    val c = LocalColorTheme.current
    BoxWithConstraints(modifier.background(c.backgroundMain).padding(24.dp)) {
        val s = rememberTvTextScale(maxWidth, maxHeight)
        Row(
            Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(s.widthDp(.04f)),
        ) {
            BoxWithConstraints(Modifier.weight(.8f).fillMaxHeight(), contentAlignment = Alignment.Center) {
                val d = minOf(maxWidth, maxHeight)
                val ringScale = rememberTvTextScale(d, d)
                Canvas(Modifier.size(d)) {
                    val band = size.minDimension * .034f
                    val r = size.minDimension / 2f - band * 1.7f
                    val sweep = remaining.coerceIn(0f, 1f) * 360f
                    drawCircle(c.textPrimary.copy(alpha = .12f), r, center, style = Stroke(band))
                    drawArc(
                        c.primaryAccent, -90f, sweep, false,
                        Offset(center.x - r, center.y - r), Size(r * 2f, r * 2f),
                        style = Stroke(band, cap = StrokeCap.Round),
                    )
                    drawProgressSunMarker(polarOffset(center, r, sweep - 90f), band * 1.15f, c.primaryAccent)
                }
                TvAutoSizeText(
                    hero, c.textPrimary, ringScale.height(.26f), ringScale.height(.10f),
                    modifier = Modifier.width(d * .70f),
                    fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, maxLines = 1,
                )
            }
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(s.heightDp(.04f))) {
                TvAutoSizeText(
                    title, c.primaryAccent, s.height(.10f), s.height(.05f),
                    fontWeight = FontWeight.Bold, maxLines = 2,
                )
                Box(Modifier.fillMaxWidth(.3f).height(2.dp).background(c.primaryAccent))
                TvAutoSizeText(
                    footer, c.textSecondary, s.height(.08f), s.height(.04f),
                    fontWeight = FontWeight.SemiBold, maxLines = 4,
                )
            }
        }
    }
}

@Composable private fun FalakDua(modifier: Modifier) {
    val c = LocalColorTheme.current
    BoxWithConstraints(modifier.background(c.backgroundMain), contentAlignment = Alignment.Center) {
        val s = rememberTvTextScale(maxWidth, maxHeight)
        Column(
            Modifier.fillMaxWidth(.86f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(s.heightDp(.03f)),
        ) {
            TvAutoSizeText(
                localizedStringResource(R.string.silent_your_phone), c.uiTertiary,
                s.height(.055f), s.height(.03f), fontWeight = FontWeight.Bold, textAlign = TextAlign.Center,
            )
            TvAutoSizeText(
                localizedStringResource(R.string.dua_joining_saff_arabic), c.textPrimary,
                s.height(.15f), s.height(.075f), textAlign = TextAlign.Center, maxLines = 2,
            )
            Box(Modifier.fillMaxWidth(.14f).height(2.dp).background(c.primaryAccent))
            TvAutoSizeText(
                localizedStringResource(R.string.dua_joining_saff_transliteration), c.primaryAccent,
                s.height(.065f), s.height(.032f),
                fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, maxLines = 2,
            )
            TvAutoSizeText(
                localizedStringResource(R.string.dua_joining_saff_meaning), c.textSecondary,
                s.height(.05f), s.height(.025f), textAlign = TextAlign.Center, maxLines = 3,
            )
        }
    }
}
