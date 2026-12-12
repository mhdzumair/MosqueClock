package com.mosque.prayerclock.ui.components.screenfaces

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import com.mosque.prayerclock.ui.theme.AppColorThemes
import com.mosque.prayerclock.ui.theme.LocalColorTheme
import com.mosque.prayerclock.ui.components.screenfaces.shared.LocalInlineCountdownPrayer
import androidx.compose.ui.Modifier
import com.mosque.prayerclock.ui.components.DuaForJoiningSaff
import com.mosque.prayerclock.ui.components.FullScreenCountdown
import com.mosque.prayerclock.ui.components.JummahInProgress

/** A complete visual family for every state shown by the mosque display. */
interface ScreenFace {
    val id: String
    val name: String
    val description: String
    val recommendedColorThemeId: String? get() = null
    val legacyIds: Set<String> get() = emptySet()

    /** True for faces that read LocalColorTheme by role; they receive [AppColorThemes.forFaces]. */
    val usesFacePalette: Boolean get() = false

    @Composable
    fun Dashboard(
        data: ScreenDisplayData,
        callbacks: ScreenFaceCallbacks,
        modifier: Modifier,
    )

    @Composable
    fun Countdown(data: ScreenDisplayData, countdown: FullScreenCountdownData, modifier: Modifier) {
        FullScreenCountdown(
            prayerName = countdown.prayerName,
            prayerType = countdown.prayerType,
            isIqamah = countdown.isIqamah,
            minutes = countdown.minutes,
            seconds = countdown.seconds,
            azanTime = countdown.azanTime,
            show24Hour = data.settings.show24HourFormat,
            modifier = modifier,
        )
    }

    /** Thursday-night Isha countdown when the configured Friday bayan delay is active. */
    @Composable
    fun FridayNightBayanCountdown(
        data: ScreenDisplayData,
        countdown: FullScreenCountdownData,
        modifier: Modifier,
    ) {
        Countdown(data, countdown, modifier)
    }

    @Composable
    fun Dua(data: ScreenDisplayData, modifier: Modifier) {
        DuaForJoiningSaff(modifier)
    }

    @Composable
    fun FridayBayan(data: ScreenDisplayData, bayan: JummahData, modifier: Modifier) {
        JummahInProgress(
            hoursRemaining = bayan.hoursRemaining,
            minutesRemaining = bayan.minutesRemaining,
            secondsRemaining = bayan.secondsRemaining,
            modifier = modifier,
        )
    }
}

/** Owns scene priority once, so implementations cannot drift apart. */
@Composable
fun ScreenFace.Render(
    data: ScreenDisplayData,
    callbacks: ScreenFaceCallbacks,
    modifier: Modifier = Modifier,
) {
    val theme = LocalColorTheme.current
    val faceTheme = if (usesFacePalette) remember(theme) { AppColorThemes.forFaces(theme) } else theme
    CompositionLocalProvider(LocalColorTheme provides faceTheme) {
        Box(modifier = modifier.fillMaxSize()) {
            CompositionLocalProvider(LocalInlineCountdownPrayer provides data.inlineCountdownPrayer) {
                Dashboard(data, callbacks, Modifier.fillMaxSize())
            }
            data.fullScreenCountdownData
                ?.takeIf { data.shouldShowFullScreenCountdown }
                ?.let {
                    if (it.kind == CountdownKind.FRIDAY_NIGHT_BAYAN) {
                        FridayNightBayanCountdown(data, it, Modifier.fillMaxSize())
                    } else {
                        Countdown(data, it, Modifier.fillMaxSize())
                    }
                }
            if (data.shouldShowDua) Dua(data, Modifier.fillMaxSize())
            data.jummahData?.let { FridayBayan(data, it, Modifier.fillMaxSize()) }
        }
    }
}

object ScreenFaceRegistry {
    val faces: List<ScreenFace> = listOf(
        ClassicScreenFace,
        HorizonScreenFace,
        UfuqScreenFace,
        SafaaScreenFace,
        NoorScreenFace,
        SaharScreenFace,
        KaashScreenFace,
        MihrabScreenFace,
        FalakScreenFace,
        ZellijScreenFace,
        MobileScreenFace,
        HorizonMobileScreenFace,
    )

    fun get(id: String): ScreenFace = faces.firstOrNull { it.id == id || id in it.legacyIds }
        ?: ClassicScreenFace
}
