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
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.mosque.prayerclock.R
import com.mosque.prayerclock.data.model.ClockType
import com.mosque.prayerclock.data.model.PrayerInfo
import com.mosque.prayerclock.ui.components.*
import com.mosque.prayerclock.ui.components.screenfaces.shared.*
import com.mosque.prayerclock.ui.localizedStringResource
import com.mosque.prayerclock.ui.theme.LocalColorTheme
import com.mosque.prayerclock.utils.TimeUtils
import com.mosque.prayerclock.viewmodel.MainUiState

/** A solid glazed-tile block for the next prayer, a star frieze, then the clock and timetable. */
object ZellijScreenFace : ScreenFace {
    override val id = "zellij"
    override val name = "Zellij"
    override val description = "Bold tile-colour block for the next prayer beside the clock and timetable"
    override val recommendedColorThemeId = "cobalt_tile"
    override val usesFacePalette = true

    @Composable override fun Dashboard(
        data: ScreenDisplayData,
        callbacks: ScreenFaceCallbacks,
        modifier: Modifier,
    ) = ZellijDashboard(data, callbacks, modifier)

    @Composable override fun Countdown(
        data: ScreenDisplayData,
        countdown: FullScreenCountdownData,
        modifier: Modifier,
    ) = ZellijScene(
        modifier,
        fullScreenCountdownTitle(countdown.prayerName, countdown.prayerType, countdown.isIqamah, countdown.kind),
        "%02d:%02d".format(countdown.minutes, countdown.seconds),
        TimeUtils.formatTimeBasedOnPreference(countdown.targetTime, data.settings.show24HourFormat),
    )

    @Composable override fun Dua(
        data: ScreenDisplayData,
        modifier: Modifier,
    ) = ZellijDua(modifier)

    @Composable override fun FridayBayan(
        data: ScreenDisplayData,
        bayan: JummahData,
        modifier: Modifier,
    ) = ZellijScene(
        modifier,
        localizedStringResource(R.string.jummah_in_progress_title),
        bayan.formattedRemaining(),
        localizedStringResource(R.string.jummah_prayer_reminder),
    )
}

/** Shared frame: accent block on the left, tile frieze, content on the theme background. */
@Composable private fun ZellijFrame(
    modifier: Modifier,
    block: @Composable ColumnScope.(TvTextScale) -> Unit,
    content: @Composable ColumnScope.(TvTextScale) -> Unit,
) {
    val c = LocalColorTheme.current
    BoxWithConstraints(modifier.background(c.backgroundMain)) {
        val full = rememberTvTextScale(maxWidth, maxHeight)
        Row(Modifier.fillMaxSize()) {
            BoxWithConstraints(Modifier.weight(.36f).fillMaxHeight().background(c.primaryAccent)) {
                val s = rememberTvTextScale(maxWidth, maxHeight)
                Column(
                    Modifier.fillMaxSize().padding(horizontal = s.widthDp(.07f), vertical = s.heightDp(.045f)),
                ) { block(s) }
            }
            ZellijFrieze(Modifier.width(full.widthDp(.042f)).fillMaxHeight())
            BoxWithConstraints(Modifier.weight(.64f).fillMaxHeight()) {
                val s = rememberTvTextScale(maxWidth, maxHeight)
                Column(
                    Modifier.fillMaxSize().padding(horizontal = s.widthDp(.03f), vertical = s.heightDp(.035f)),
                ) { content(s) }
            }
        }
    }
}

/** A column of eight-point stars (two overlaid squares), the basic unit of zellij tilework. */
@Composable private fun ZellijFrieze(modifier: Modifier) {
    val c = LocalColorTheme.current
    Canvas(modifier.background(c.surfaceCard)) {
        val tile = size.width
        val count = (size.height / tile).toInt().coerceAtLeast(1)
        val step = size.height / count
        val half = tile * .30f
        repeat(count) { index ->
            val at = Offset(tile / 2f, step * (index + .5f))
            val topLeft = Offset(at.x - half, at.y - half)
            val square = Size(half * 2f, half * 2f)
            drawRect(c.primaryAccent, topLeft, square)
            rotate(45f, at) { drawRect(c.primaryAccent, topLeft, square) }
            drawCircle(c.surfaceCard, tile * .10f, at)
        }
    }
}

@Composable private fun ZellijDashboard(
    data: ScreenDisplayData,
    cb: ScreenFaceCallbacks,
    modifier: Modifier,
) {
    val c = LocalColorTheme.current
    val state = data.mainState
    if (state !is MainUiState.Success) {
        Box(modifier.background(c.backgroundMain)) { PrayerDataUnavailable(data, cb, Modifier.fillMaxSize()) }
        return
    }
    val h = headerData(data)
    val rows = prayerRows(state.prayerTimes, data.currentTime)
    val next = resolveDisplayNextPrayer(rows, state.nextPrayer, data.currentTime, state.nextDayFajr)
    val countdown = if (data.isCountdownVisibleForWeight) inlineCountdown(data, next) else null
    val analog =
        countdown == null && (data.settings.clockType == ClockType.ANALOG ||
            data.settings.clockType == ClockType.BOTH && (data.clock.minute / 2) % 2 != 0)
    val onBlock = c.backgroundMain
    ZellijFrame(
        modifier.clickable(onClick = cb.onOpenSettings),
        block = { s ->
            TvAutoSizeText(h.mosque, onBlock, s.height(.052f), s.height(.03f), fontWeight = FontWeight.Bold, maxLines = 2)
            Spacer(Modifier.height(s.heightDp(.015f)))
            TvAutoSizeText(h.hijri, onBlock, s.height(.036f), s.height(.022f), fontWeight = FontWeight.SemiBold, maxLines = 1)
            TvAutoSizeText(
                "${h.weekday}, ${h.gregorian}", onBlock.copy(alpha = .78f), s.height(.032f), s.height(.02f), maxLines = 1,
            )
            if (h.weatherAvailable) {
                TvAutoSizeText(
                    "${h.temperature}  ${h.condition}", onBlock.copy(alpha = .78f),
                    s.height(.032f), s.height(.02f), maxLines = 1,
                )
            }
            Spacer(Modifier.weight(1f))
            TvAutoSizeText(
                if (countdown != null) prayerWithEventLabel(next, countdown.isIqamah)
                else localizedStringResource(R.string.next_prayer),
                onBlock.copy(alpha = .78f), s.height(.045f), s.height(.026f), maxLines = 1,
            )
            TvAutoSizeText(
                if (countdown != null) "%02d:%02d".format(countdown.minutes, countdown.seconds) else next.name,
                onBlock, s.height(.19f), s.height(.07f), fontWeight = FontWeight.ExtraBold, maxLines = 1,
            )
            Spacer(Modifier.height(s.heightDp(.03f)))
            Row(horizontalArrangement = Arrangement.spacedBy(s.widthDp(.08f))) {
                ZellijBlockTime(
                    localizedStringResource(R.string.azan),
                    TimeUtils.formatTimeBasedOnPreference(next.azanTime, data.settings.show24HourFormat),
                    s, Modifier.weight(1f),
                )
                next.iqamahTime?.let {
                    ZellijBlockTime(
                        localizedStringResource(R.string.iqamah),
                        TimeUtils.formatTimeBasedOnPreference(it, data.settings.show24HourFormat),
                        s, Modifier.weight(1f),
                    )
                }
            }
            Spacer(Modifier.weight(.5f))
        },
        content = { s ->
            Row(
                Modifier.weight(.38f).fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(s.widthDp(.025f)),
            ) {
                if (analog) {
                    ZellijDial(data, Modifier.fillMaxHeight().aspectRatio(1f))
                    FaceTickClock(
                        clock = data.clock, primaryColor = c.textPrimary, mutedColor = c.textSecondary,
                        style = FaceClockStyle.Uniform, maxHeightFraction = .9f,
                        modifier = Modifier.weight(1f).height(s.heightDp(.17f)),
                        amLabel = localizedStringResource(R.string.am),
                        pmLabel = localizedStringResource(R.string.pm),
                    )
                } else {
                    FacePanelClock(
                        clock = data.clock, primaryColor = c.textPrimary, mutedColor = c.textSecondary,
                        modifier = Modifier.weight(1f).fillMaxHeight(),
                        fontWeight = FontWeight.ExtraBold,
                        amLabel = localizedStringResource(R.string.am),
                        pmLabel = localizedStringResource(R.string.pm),
                    )
                }
            }
            Box(Modifier.fillMaxWidth().height(2.dp).background(c.primaryAccent.copy(alpha = .5f)))
            FaceTimetable(data, rows, next.type, Modifier.weight(.62f).fillMaxWidth())
        },
    )
}

@Composable private fun ZellijBlockTime(
    label: String,
    time: String,
    s: TvTextScale,
    modifier: Modifier,
) {
    val onBlock = LocalColorTheme.current.backgroundMain
    Column(modifier) {
        TvAutoSizeText(label, onBlock.copy(alpha = .78f), s.height(.034f), s.height(.02f), maxLines = 1)
        TvAutoSizeText(time, onBlock, s.height(.062f), s.height(.03f), fontWeight = FontWeight.Bold, maxLines = 1)
    }
}

@Composable private fun ZellijDial(
    data: ScreenDisplayData,
    modifier: Modifier,
) {
    val c = LocalColorTheme.current
    val hourAngle by rememberClockwiseHandAngle(clockHourAngle(data.clock.hour12, data.clock.minute, data.clock.second), "zellij_hour")
    val minuteAngle by rememberClockwiseHandAngle(clockMinuteAngle(data.clock.minute, data.clock.second), "zellij_minute")
    val secondAngle by rememberClockwiseHandAngle(clockSecondAngle(data.clock.second), "zellij_second")
    Canvas(modifier) {
        val r = size.minDimension * .48f
        drawCircle(c.surfaceCard, r, center)
        drawFaceDial(
            center, r, c.textPrimary, c.primaryAccent,
            hourAngle, minuteAngle, secondAngle.takeIf { data.clock.showSeconds },
        )
    }
}

@Composable private fun ZellijScene(
    modifier: Modifier,
    title: String,
    hero: String,
    footer: String,
) {
    val c = LocalColorTheme.current
    ZellijFrame(
        modifier,
        block = { s ->
            Spacer(Modifier.weight(1f))
            TvAutoSizeText(
                title, c.backgroundMain, s.height(.11f), s.height(.045f),
                fontWeight = FontWeight.ExtraBold, maxLines = 3,
            )
            Spacer(Modifier.weight(1f))
        },
        content = { s ->
            Spacer(Modifier.weight(1f))
            TvAutoSizeText(
                hero, c.textPrimary, s.height(.36f), s.height(.14f),
                fontWeight = FontWeight.ExtraBold, maxLines = 1,
            )
            Box(Modifier.fillMaxWidth(.25f).height(3.dp).background(c.primaryAccent))
            Spacer(Modifier.height(s.heightDp(.04f)))
            TvAutoSizeText(
                footer, c.textSecondary, s.height(.085f), s.height(.04f),
                fontWeight = FontWeight.SemiBold, maxLines = 4,
            )
            Spacer(Modifier.weight(1f))
        },
    )
}

@Composable private fun ZellijDua(modifier: Modifier) {
    val c = LocalColorTheme.current
    ZellijFrame(
        modifier,
        block = { s ->
            Spacer(Modifier.weight(1f))
            TvAutoSizeText(
                localizedStringResource(R.string.silent_your_phone), c.backgroundMain,
                s.height(.10f), s.height(.045f), fontWeight = FontWeight.ExtraBold, maxLines = 3,
            )
            Spacer(Modifier.weight(1f))
        },
        content = { s ->
            Spacer(Modifier.weight(1f))
            TvAutoSizeText(
                localizedStringResource(R.string.dua_joining_saff_arabic), c.textPrimary,
                s.height(.17f), s.height(.08f), modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center, maxLines = 2,
            )
            Spacer(Modifier.height(s.heightDp(.05f)))
            TvAutoSizeText(
                localizedStringResource(R.string.dua_joining_saff_transliteration), c.primaryAccent,
                s.height(.07f), s.height(.034f), fontWeight = FontWeight.Bold, maxLines = 2,
            )
            Spacer(Modifier.height(s.heightDp(.02f)))
            TvAutoSizeText(
                localizedStringResource(R.string.dua_joining_saff_meaning), c.textSecondary,
                s.height(.055f), s.height(.028f), maxLines = 3,
            )
            Spacer(Modifier.weight(1f))
        },
    )
}
