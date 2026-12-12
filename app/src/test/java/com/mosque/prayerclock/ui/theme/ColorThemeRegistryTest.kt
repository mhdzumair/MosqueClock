package com.mosque.prayerclock.ui.theme

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ColorThemeRegistryTest {
    @Test
    fun `theme ids are unique`() {
        val themes = AppColorThemes.getAllThemes()

        assertEquals(themes.size, themes.map { it.id }.distinct().size)
    }

    @Test
    fun `forFaces remaps only classic-era themes`() {
        // Role-authored themes pass through untouched so each face keeps its designed look.
        assertEquals(AppColorThemes.SandTerracotta, AppColorThemes.forFaces(AppColorThemes.SandTerracotta))
        assertEquals(AppColorThemes.MorningMist, AppColorThemes.forFaces(AppColorThemes.MorningMist))

        val classic = AppColorThemes.forFaces(AppColorThemes.ClassicMosque)
        assertEquals(AppColorThemes.ClassicMosque.primaryAccent, classic.primaryAccent)
        assertEquals(AppColorThemes.ClassicMosque.sunriseTime, classic.uiTertiary) // alert, not green

        // Midnight Blue's silver accent would vanish next to white ink; its hue is used instead.
        val midnight = AppColorThemes.forFaces(AppColorThemes.MidnightBlue)
        assertEquals(AppColorThemes.MidnightBlue.nextAzanTime, midnight.primaryAccent)
        assertTrue(midnight.backgroundMain != AppColorThemes.MidnightBlue.backgroundMain)
    }

    @Test
    fun `v2 portable palettes are registered`() {
        val ids = AppColorThemes.getAllThemes().map { it.id }

        assertTrue(
            ids.containsAll(
                listOf(
                    "daylight_ivory", "morning_mist", "parchment_sepia", "sand_terracotta",
                    "slate_steel", "forest_moss", "rose_copper", "ink_saffron",
                    "jewel_amethyst", "mono_contrast",
                    "horizon_dusk", "notice_paper", "amber_matrix",
                ),
            ),
        )
    }
}
