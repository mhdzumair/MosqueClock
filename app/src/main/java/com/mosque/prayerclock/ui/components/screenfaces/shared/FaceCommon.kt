package com.mosque.prayerclock.ui.components.screenfaces.shared

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import com.mosque.prayerclock.R
import com.mosque.prayerclock.data.model.PrayerInfo
import com.mosque.prayerclock.data.model.PrayerType
import com.mosque.prayerclock.ui.components.TvAutoSizeText
import com.mosque.prayerclock.ui.components.rememberTvTextScale
import com.mosque.prayerclock.ui.components.screenfaces.ScreenDisplayData
import com.mosque.prayerclock.ui.localizedStringResource
import com.mosque.prayerclock.ui.theme.LocalColorTheme
import com.mosque.prayerclock.utils.TimeUtils

/** Name / azan / iqamah table shared by the Falak and Zellij faces; the next prayer's row is tinted. */
@Composable
fun FaceTimetable(
    data: ScreenDisplayData,
    rows: List<PrayerInfo>,
    next: PrayerType?,
    modifier: Modifier = Modifier,
) {
    val c = LocalColorTheme.current
    val show24 = data.settings.show24HourFormat
    BoxWithConstraints(modifier) {
        val s = rememberTvTextScale(maxWidth, maxHeight)
        val side = s.widthDp(.025f)
        Column(Modifier.fillMaxSize()) {
            Row(
                Modifier.weight(.6f).fillMaxWidth().padding(horizontal = side),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Spacer(Modifier.weight(1.1f))
                for (label in listOf(R.string.azan, R.string.iqamah)) {
                    TvAutoSizeText(
                        localizedStringResource(label), c.textSecondary, s.height(.05f), s.height(.03f),
                        modifier = Modifier.weight(1f), textAlign = TextAlign.End, maxLines = 1,
                    )
                }
            }
            rows.forEach { p ->
                val isNext = p.type == next
                Row(
                    Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .background(if (isNext) c.primaryAccent.copy(alpha = .16f) else Color.Transparent)
                        .padding(horizontal = side),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    TvAutoSizeText(
                        p.name, if (isNext) c.primaryAccent else c.textPrimary, s.height(.085f), s.height(.04f),
                        modifier = Modifier.weight(1.1f),
                        fontWeight = if (isNext) FontWeight.Bold else FontWeight.Medium, maxLines = 1,
                    )
                    TvAutoSizeText(
                        TimeUtils.formatTimeBasedOnPreference(p.azanTime, show24),
                        if (p.type == PrayerType.SUNRISE) c.uiTertiary else c.textPrimary,
                        s.height(.095f), s.height(.045f),
                        modifier = Modifier.weight(1f),
                        fontWeight = FontWeight.Bold, textAlign = TextAlign.End, maxLines = 1,
                    )
                    TvAutoSizeText(
                        p.iqamahTime?.let { TimeUtils.formatTimeBasedOnPreference(it, show24) }.orEmpty(),
                        c.textSecondary, s.height(.095f), s.height(.045f),
                        modifier = Modifier.weight(1f),
                        fontWeight = FontWeight.SemiBold, textAlign = TextAlign.End, maxLines = 1,
                    )
                }
            }
        }
    }
}

/** Plain twelve-mark analog dial; angles come from clockHourAngle / clockMinuteAngle / clockSecondAngle. */
fun DrawScope.drawFaceDial(
    center: Offset,
    r: Float,
    ink: Color,
    accent: Color,
    hourAngle: Float,
    minuteAngle: Float,
    secondAngle: Float?,
) {
    repeat(12) { i ->
        val major = i % 3 == 0
        val angle = i * 30f - 90f
        drawLine(
            if (major) accent else ink,
            polarOffset(center, r * if (major) .80f else .87f, angle),
            polarOffset(center, r * .96f, angle),
            r * if (major) .032f else .016f,
            StrokeCap.Round,
        )
    }
    drawLine(
        ink, polarOffset(center, r * .08f, hourAngle + 180f), polarOffset(center, r * .50f, hourAngle),
        r * .06f, StrokeCap.Round,
    )
    drawLine(
        ink, polarOffset(center, r * .10f, minuteAngle + 180f), polarOffset(center, r * .78f, minuteAngle),
        r * .036f, StrokeCap.Round,
    )
    secondAngle?.let {
        drawLine(
            accent, polarOffset(center, r * .14f, it + 180f), polarOffset(center, r * .84f, it),
            r * .012f, StrokeCap.Round,
        )
    }
    drawCircle(accent, r * .05f, center)
}
