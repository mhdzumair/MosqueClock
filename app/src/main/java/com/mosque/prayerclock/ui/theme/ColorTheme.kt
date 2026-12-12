package com.mosque.prayerclock.ui.theme

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp

/**
 * CompositionLocal for providing the current color theme throughout the app
 */
val LocalColorTheme = staticCompositionLocalOf { AppColorThemes.ClassicMosque }

/**
 * Color Theme System for Mosque Clock
 *
 * Each theme provides a complete color palette for the application,
 * ensuring visual consistency and allowing users to customize their experience.
 *
 * Represents a complete color theme for the application
 * Optimized for TV viewing from long distances with high contrast
 */
data class ColorTheme(
    val id: String,
    val name: String,
    val description: String,
    // Primary accent colors - Used for premium accents, text, and decorative elements
    val primaryAccent: Color,
    val primaryAccentLight: Color,
    val primaryAccentDark: Color,
    // Surface colors for cards and backgrounds (clock face, flip digits, etc.)
    val surfacePrimary: Color,
    val surfaceSecondary: Color,
    val surfaceTertiary: Color,
    val surfaceDark: Color,
    val surfaceCenter: Color,
    // Secondary accent - Used for secondary hands, subtle accents
    val secondaryAccent: Color,
    // Prayer status indicators (must be highly visible from distance)
    val azanTime: Color,
    val iqamahTime: Color,
    val sunriseTime: Color,
    // Next prayer highlighting colors (brighter/more vibrant for emphasis)
    val nextAzanTime: Color,
    val nextIqamahTime: Color,
    val nextSunriseTime: Color,
    // Background and surface - TV optimized
    val backgroundMain: Color, // Main app background
    val surfaceCard: Color, // Card backgrounds
    val cardBackground: Color, // Elevated components
    // Standard UI Colors - Success states and active elements
    val uiPrimary: Color, // Primary UI color (buttons, switches)
    val uiSecondary: Color, // Secondary UI elements
    val uiTertiary: Color, // Tertiary UI elements
    // Text colors - High contrast for TV
    val textPrimary: Color, // Main text
    val textSecondary: Color, // Secondary text
    // Shadow and effect colors
    val shadowColor: Color, // Shadows for depth
    val overlayColor: Color, // Overlays and gradients
)

/**
 * Available color themes
 */
object AppColorThemes {
    /**
     * Expands the five portable face roles from the v2 design document into the
     * application's richer theme contract. Keeping this mapping in one place means
     * face packs never need to know which named palette is active.
     */
    private fun portableTheme(
        id: String,
        name: String,
        description: String,
        background: Color,
        panel: Color,
        ink: Color,
        accent: Color,
        alert: Color,
    ) = ColorTheme(
        id = id,
        name = name,
        description = description,
        primaryAccent = accent,
        primaryAccentLight = accent,
        primaryAccentDark = accent.copy(alpha = 0.82f),
        surfacePrimary = panel,
        surfaceSecondary = panel.copy(alpha = 0.92f),
        surfaceTertiary = accent.copy(alpha = 0.24f),
        surfaceDark = background,
        surfaceCenter = panel,
        secondaryAccent = ink,
        azanTime = accent,
        iqamahTime = ink.copy(alpha = 0.82f),
        sunriseTime = alert,
        nextAzanTime = accent,
        nextIqamahTime = accent,
        nextSunriseTime = alert,
        backgroundMain = background,
        surfaceCard = panel,
        cardBackground = panel,
        uiPrimary = accent,
        uiSecondary = ink.copy(alpha = 0.78f),
        uiTertiary = alert,
        textPrimary = ink,
        textSecondary = ink.copy(alpha = 0.62f),
        shadowColor = Color.Black,
        overlayColor = background,
    )

    val DaylightIvory = ColorTheme(
        id = "daylight_ivory", name = "Daylight Ivory", description = "Sahar's warm hairline daylight palette",
        primaryAccent = Color(0xFF1F6F5C), primaryAccentLight = Color(0xFF1F6F5C), primaryAccentDark = Color(0xFF185747),
        surfacePrimary = Color(0xFFFFFFFF), surfaceSecondary = Color(0xFFDED8CB), surfaceTertiary = Color(0xFFC2BBAE),
        surfaceDark = Color(0xFFF4F1EA), surfaceCenter = Color(0xFFA39C90), secondaryAccent = Color(0xFF6F6A60),
        azanTime = Color(0xFF191713), iqamahTime = Color(0xFF6F6A60), sunriseTime = Color(0xFFB4552B),
        nextAzanTime = Color(0xFF1F6F5C), nextIqamahTime = Color(0xFF1F6F5C), nextSunriseTime = Color(0xFFB4552B),
        backgroundMain = Color(0xFFF4F1EA), surfaceCard = Color(0xFFFFFFFF), cardBackground = Color(0xFFDED8CB),
        uiPrimary = Color(0xFF1F6F5C), uiSecondary = Color(0xFF6F6A60), uiTertiary = Color(0xFFB4552B),
        textPrimary = Color(0xFF191713), textSecondary = Color(0xFF6F6A60), shadowColor = Color(0x22000000),
        overlayColor = Color(0xFFF4F1EA),
    )
    val MorningMist = portableTheme(
        "morning_mist", "Morning Mist", "Cool daylight palette with blue accents",
        Color(0xFFEEF1F4), Color(0xFFFFFFFF), Color(0xFF16202A), Color(0xFF2F7D94), Color(0xFFA8571F),
    )
    val ParchmentSepia = portableTheme(
        "parchment_sepia", "Parchment Sepia", "Printed parchment with sepia ink",
        Color(0xFFEFE6D3), Color(0xFFF9F3E6), Color(0xFF33291B), Color(0xFF8A6A34), Color(0xFFA6432C),
    )
    val SandTerracotta = ColorTheme(
        id = "sand_terracotta", name = "Sand Terracotta", description = "Mihrab's dark ornamental earth and gradient gold",
        primaryAccent = Color(0xFFE3B169), primaryAccentLight = Color(0xFFEEC388), primaryAccentDark = Color(0xFFB07B3C),
        surfacePrimary = Color(0xFF221913), surfaceSecondary = Color(0xFF3D2C21), surfaceTertiary = Color(0xFFC98F4A),
        surfaceDark = Color(0xFF17110E), surfaceCenter = Color(0xFF221913), secondaryAccent = Color(0xFFA08C7D),
        azanTime = Color(0xFFF4E8DD), iqamahTime = Color(0xFFA08C7D), sunriseTime = Color(0xFFD97742),
        nextAzanTime = Color(0xFFE3B169), nextIqamahTime = Color(0xFFE3B169), nextSunriseTime = Color(0xFFD97742),
        backgroundMain = Color(0xFF17110E), surfaceCard = Color(0xFF221913), cardBackground = Color(0xFF3D2C21),
        uiPrimary = Color(0xFFE3B169), uiSecondary = Color(0xFFA08C7D), uiTertiary = Color(0xFFD97742),
        textPrimary = Color(0xFFF4E8DD), textSecondary = Color(0xFFA08C7D), shadowColor = Color.Black,
        overlayColor = Color(0xFF17110E),
    )
    val SlateSteel = portableTheme(
        "slate_steel", "Slate & Steel", "Cool slate with steel-blue accents",
        Color(0xFF101418), Color(0xFF1A2027), Color(0xFFE8EDF2), Color(0xFF7FA6C9), Color(0xFFD98A5A),
    )
    val ForestMoss = portableTheme(
        "forest_moss", "Forest Moss", "Deep woodland green and moss",
        Color(0xFF0D130F), Color(0xFF151D17), Color(0xFFE9F1E6), Color(0xFF8FBF6A), Color(0xFFD9A05A),
    )
    val RoseCopper = portableTheme(
        "rose_copper", "Rose Copper", "Dark rose with copper highlights",
        Color(0xFF1A1315), Color(0xFF241A1D), Color(0xFFF6E9E6), Color(0xFFD98A72), Color(0xFFC96A86),
    )
    val InkSaffron = ColorTheme(
        id = "ink_saffron", name = "Ink & Saffron", description = "Kaash's outlined bento board and saffron signal",
        primaryAccent = Color(0xFFF0B429), primaryAccentLight = Color(0xFFF4C654), primaryAccentDark = Color(0xFFC9921C),
        surfacePrimary = Color(0xFF101216), surfaceSecondary = Color(0xFF1B1E24), surfaceTertiary = Color(0xFF2B2F36),
        surfaceDark = Color(0xFF07080A), surfaceCenter = Color(0xFF585D66), secondaryAccent = Color(0xFF8B8F98),
        azanTime = Color(0xFFF2EFE9), iqamahTime = Color(0xFF8B8F98), sunriseTime = Color(0xFFE2703A),
        nextAzanTime = Color(0xFFF0B429), nextIqamahTime = Color(0xFFF0B429), nextSunriseTime = Color(0xFFE2703A),
        backgroundMain = Color(0xFF07080A), surfaceCard = Color(0xFF101216), cardBackground = Color(0xFF1B1E24),
        uiPrimary = Color(0xFFF0B429), uiSecondary = Color(0xFF8B8F98), uiTertiary = Color(0xFFE2703A),
        textPrimary = Color(0xFFF2EFE9), textSecondary = Color(0xFF8B8F98), shadowColor = Color.Black,
        overlayColor = Color(0xFF07080A),
    )
    val JewelAmethyst = portableTheme(
        "jewel_amethyst", "Jewel Amethyst", "Deep violet with amethyst accents",
        Color(0xFF130E1C), Color(0xFF1D1629), Color(0xFFEFE9F6), Color(0xFFA97CE0), Color(0xFFE08A9C),
    )
    val MonoContrast = portableTheme(
        "mono_contrast", "Mono Contrast", "Maximum-contrast monochrome display",
        Color(0xFF000000), Color(0xFF141414), Color(0xFFFFFFFF), Color(0xFFE0E0E0), Color(0xFF8F8F8F),
    )

    val AstralIndigo = portableTheme(
        "astral_indigo", "Astral Indigo", "Falak's night-sky indigo with starlight gold",
        Color(0xFF0B1033), Color(0xFF151C4A), Color(0xFFF2F0E6), Color(0xFFE9C46A), Color(0xFFF4845F),
    )
    val CobaltTile = portableTheme(
        "cobalt_tile", "Cobalt Tile", "Zellij's glazed cobalt with turquoise and tomato",
        Color(0xFF123A8C), Color(0xFF1B4BA8), Color(0xFFF8F6EF), Color(0xFF6FE0D2), Color(0xFFFF8A6B),
    )

    val HorizonDusk = ColorTheme(
        id = "horizon_dusk", name = "Horizon Dusk", description = "Ufuq's dusk sky and horizon rail",
        primaryAccent = Color(0xFFE8B04B), primaryAccentLight = Color(0xFFF2C66E), primaryAccentDark = Color(0xFFC78D2D),
        surfacePrimary = Color(0xFF1D4459), surfaceSecondary = Color(0xFF2F6274), surfaceTertiary = Color(0xFF1C3542),
        surfaceDark = Color(0xFF0E1A22), surfaceCenter = Color(0xFF12232D), secondaryAccent = Color(0xFF5D8595),
        azanTime = Color(0xFFE8B04B), iqamahTime = Color(0xFF5D8595), sunriseTime = Color(0xFFD9694A),
        nextAzanTime = Color(0xFFE8B04B), nextIqamahTime = Color(0xFFE9F0F3), nextSunriseTime = Color(0xFFD9694A),
        backgroundMain = Color(0xFF0E1A22), surfaceCard = Color(0xFF12232D), cardBackground = Color(0xFF1C3542),
        uiPrimary = Color(0xFFE8B04B), uiSecondary = Color(0xFF5D8595), uiTertiary = Color(0xFFD9694A),
        textPrimary = Color(0xFFE9F0F3), textSecondary = Color(0xFF5D8595), shadowColor = Color.Black,
        overlayColor = Color(0xFF0E1A22),
    )

    val NoticePaper = ColorTheme(
        id = "notice_paper", name = "Notice Paper", description = "Safaa's ruled ivory notice sheet",
        primaryAccent = Color(0xFF7A2E2E), primaryAccentLight = Color(0xFF9B4C4C), primaryAccentDark = Color(0xFF5D2020),
        surfacePrimary = Color(0xFFFDFBF6), surfaceSecondary = Color(0xFFCFC8BB), surfaceTertiary = Color(0xFFA09A86),
        surfaceDark = Color(0xFFF7F4EE), surfaceCenter = Color(0xFFFDFBF6), secondaryAccent = Color(0xFF5D5847),
        azanTime = Color(0xFF17150F), iqamahTime = Color(0xFF5D5847), sunriseTime = Color(0xFFB5651F),
        nextAzanTime = Color(0xFF7A2E2E), nextIqamahTime = Color(0xFF7A2E2E), nextSunriseTime = Color(0xFFB5651F),
        backgroundMain = Color(0xFFF7F4EE), surfaceCard = Color(0xFFFDFBF6), cardBackground = Color(0xFFFDFBF6),
        uiPrimary = Color(0xFF7A2E2E), uiSecondary = Color(0xFF5D5847), uiTertiary = Color(0xFFB5651F),
        textPrimary = Color(0xFF17150F), textSecondary = Color(0xFF5D5847), shadowColor = Color(0x33000000),
        overlayColor = Color(0xFFF7F4EE),
    )

    val AmberMatrix = ColorTheme(
        id = "amber_matrix", name = "Amber Matrix", description = "Noor's high-contrast amber LED board",
        primaryAccent = Color(0xFFFFD27A), primaryAccentLight = Color(0xFFFFE0A0), primaryAccentDark = Color(0xFFA5741A),
        surfacePrimary = Color(0xFF0B0906), surfaceSecondary = Color(0xFF201606), surfaceTertiary = Color(0xFFA5741A),
        surfaceDark = Color(0xFF050608), surfaceCenter = Color(0xFF0B0906), secondaryAccent = Color(0xFFA5741A),
        azanTime = Color(0xFFFFB000), iqamahTime = Color(0xFFA5741A), sunriseTime = Color(0xFFE0762A),
        nextAzanTime = Color(0xFFFFD27A), nextIqamahTime = Color(0xFFFFD27A), nextSunriseTime = Color(0xFFE0762A),
        backgroundMain = Color(0xFF050608), surfaceCard = Color(0xFF0B0906), cardBackground = Color(0xFF201606),
        uiPrimary = Color(0xFFFFB000), uiSecondary = Color(0xFFA5741A), uiTertiary = Color(0xFFE0762A),
        textPrimary = Color(0xFFFFB000), textSecondary = Color(0xFFC79A45), shadowColor = Color.Black,
        overlayColor = Color(0xFF050608),
    )

    /**
     * Classic Mosque Theme (Default)
     * Deep forest green with brass/gold accents
     * Traditional and elegant, perfect for mosque environments
     * Optimized for TV viewing with high contrast
     */
    val ClassicMosque =
        ColorTheme(
            id = "classic_mosque",
            name = "Classic Mosque",
            description = "Traditional forest green with elegant brass accents",
            // Brass/Gold accents - warm and elegant (original colors)
            primaryAccent = Color(0xFFB08D57), // Original brass/gold
            primaryAccentLight = Color(0xFFC4A56E), // Light brass
            primaryAccentDark = Color(0xFF9C7A45), // Dark brass
            // Deep forest green surfaces
            surfacePrimary = Color(0xFF2D4A22), // Deep forest green
            surfaceSecondary = Color(0xFF3A5F2A), // Medium forest green
            surfaceTertiary = Color(0xFF4A7234), // Light forest green
            surfaceDark = Color(0xFF1A2E0A), // Darkest green
            surfaceCenter = Color(0xFF2D5016), // Center green
            secondaryAccent = Color(0xFFF5F5DC), // Cream/Beige
            // Prayer status indicators (original colors)
            azanTime = Color(0xFF4CAF50), // Green (original)
            iqamahTime = Color(0xFF2196F3), // Blue (original)
            sunriseTime = Color(0xFFFF5722), // Orange/Red (original)
            // Next prayer highlighting colors (brighter versions for emphasis)
            nextAzanTime = Color(0xFF66BB6A), // Brighter green (Material Green 400)
            nextIqamahTime = Color(0xFF42A5F5), // Brighter blue (Material Blue 400)
            nextSunriseTime = Color(0xFFFF7043), // Brighter orange (Material Deep Orange 400)
            // Pure black background for maximum contrast
            backgroundMain = Color(0xFF000000), // Pure black
            surfaceCard = Color(0xFF1A1A1A), // Dark gray
            cardBackground = Color(0xFF2A2A2A), // Elevated dark gray
            // UI colors match original theme
            uiPrimary = Color(0xFF66BB6A), // Bright green (original Material Green 400)
            uiSecondary = Color(0xFF81C784), // Medium green (original Material Green 300)
            uiTertiary = Color(0xFF4CAF50), // Dark green (original Material Green 500)
            // High-contrast text
            textPrimary = Color(0xFFFFFFFF), // Pure white
            textSecondary = Color(0xFFB0B0B0), // Light gray (original)
            // Shadows and effects
            shadowColor = Color(0xFF000000), // Pure black shadow
            overlayColor = Color(0xFF000000), // Black overlay
        )

    /**
     * Midnight Blue Theme
     * Deep navy blue with bright silver/cyan accents
     * Modern and serene, inspired by night sky
     * Cool and calming for evening prayers, optimized for readability
     */
    val MidnightBlue =
        ColorTheme(
            id = "midnight_blue",
            name = "Midnight Blue",
            description = "Deep navy blue with elegant silver accents",
            // Bright silver accents for excellent TV visibility
            primaryAccent = Color(0xFFF0F0F0), // Very bright silver (almost white)
            primaryAccentLight = Color(0xFFFFFFFF), // Pure white
            primaryAccentDark = Color(0xFFD0D0D0), // Light silver
            // Deep navy surfaces with better contrast
            surfacePrimary = Color(0xFF1B3A5F), // Brighter navy (more visible)
            surfaceSecondary = Color(0xFF2A4A73), // Medium navy (lighter)
            surfaceTertiary = Color(0xFF3D5E8C), // Light navy (much lighter)
            surfaceDark = Color(0xFF0D1F35), // Darkest navy
            surfaceCenter = Color(0xFF1E3B5A), // Center navy
            secondaryAccent = Color(0xFFFFFFFF), // Pure white
            // Prayer indicators matching navy/blue theme (no green!)
            azanTime = Color(0xFF40C8FF), // Bright sky blue (matches theme)
            iqamahTime = Color(0xFF8FC7EA), // Very bright cyan-blue
            sunriseTime = Color(0xFFFFAA33), // Bright orange (sunrise always warm)
            // Next prayer highlighting colors (even brighter for emphasis)
            nextAzanTime = Color(0xFF5DD5FF), // Very bright sky blue
            nextIqamahTime = Color(0xFFB0E0FF), // Extremely bright cyan-blue
            nextSunriseTime = Color(0xFFFFCC66), // Very bright orange
            backgroundMain = Color(0xFF000000), // Pure black
            surfaceCard = Color(0xFF0D1A2D), // Dark navy (not gray)
            cardBackground = Color(0xFF162844), // Elevated navy
            // Bright UI elements for high contrast (blues match prayer indicators)
            uiPrimary = Color(0xFF5A9FD4), // Bright sky blue
            uiSecondary = Color(0xFF8FC7EA), // Very light blue
            uiTertiary = Color(0xFF3E7FA8), // Medium blue
            // Extra bright text for maximum contrast on dark navy
            textPrimary = Color(0xFFFFFFFF), // Pure white
            textSecondary = Color(0xFFE0E8F0), // Very bright blue-tinted white
            shadowColor = Color(0xFF000000),
            overlayColor = Color(0xFF000000),
        )

    /**
     * Desert Sand Theme
     * Warm beige and sand tones with copper accents
     * Inspired by Middle Eastern desert landscapes
     * Warm and inviting, excellent for daytime viewing
     */
    val DesertSand =
        ColorTheme(
            id = "desert_sand",
            name = "Desert Sand",
            description = "Warm desert tones with copper accents",
            // Bright copper/bronze accents
            primaryAccent = Color(0xFFE39A5D), // Bright copper (higher visibility)
            primaryAccentLight = Color(0xFFF5B678), // Light copper
            primaryAccentDark = Color(0xFFCD7F32), // Bronze
            // Warm brown surfaces
            surfacePrimary = Color(0xFF3E3228), // Deep brown
            surfaceSecondary = Color(0xFF4E3E2F), // Medium brown
            surfaceTertiary = Color(0xFF665542), // Light brown
            surfaceDark = Color(0xFF2A1F18), // Darkest brown
            surfaceCenter = Color(0xFF3A2D22), // Center brown
            secondaryAccent = Color(0xFFFFE4B5), // Moccasin (brighter beige)
            // Warm copper/bronze prayer indicators (match desert theme)
            azanTime = Color(0xFFFFA558), // Bright copper/orange (warm, no green)
            iqamahTime = Color(0xFFFFCC80), // Light copper/peach
            sunriseTime = Color(0xFFFF8A50), // Bright coral/orange
            // Next prayer highlighting colors (even warmer and brighter)
            nextAzanTime = Color(0xFFFFBF7A), // Very bright copper
            nextIqamahTime = Color(0xFFFFE0A0), // Very light copper/peach
            nextSunriseTime = Color(0xFFFFAA77), // Very bright coral
            backgroundMain = Color(0xFF000000), // Pure black
            surfaceCard = Color(0xFF1C1410), // Dark warm gray
            cardBackground = Color(0xFF2A2218), // Elevated warm gray
            // Warm copper/tan UI elements (match desert theme)
            uiPrimary = Color(0xFFCD7F32), // Bronze/copper
            uiSecondary = Color(0xFFE39A5D), // Light copper
            uiTertiary = Color(0xFFB87333), // Dark copper
            textPrimary = Color(0xFFFFF8F0), // Warm white
            textSecondary = Color(0xFFE0D5C7), // Warm light gray
            shadowColor = Color(0xFF000000),
            overlayColor = Color(0xFF000000),
        )

    /**
     * Royal Purple Theme
     * Rich purple with gold accents
     * Luxurious and majestic, regal appearance
     * Bold and distinctive for special occasions
     */
    val RoyalPurple =
        ColorTheme(
            id = "royal_purple",
            name = "Royal Purple",
            description = "Majestic purple with luxurious gold accents",
            // Bright gold accents for luxury
            primaryAccent = Color(0xFFFFD93D), // Bright gold (TV optimized)
            primaryAccentLight = Color(0xFFFFEA70), // Light gold
            primaryAccentDark = Color(0xFFF9A825), // Deep gold
            // Rich purple surfaces
            surfacePrimary = Color(0xFF2C1A40), // Deep purple
            surfaceSecondary = Color(0xFF3E2555), // Medium purple
            surfaceTertiary = Color(0xFF533574), // Light purple
            surfaceDark = Color(0xFF1A0D2E), // Darkest purple
            surfaceCenter = Color(0xFF2A1B3D), // Center purple
            secondaryAccent = Color(0xFFF0E6FF), // Very light lavender
            // Purple/magenta prayer indicators with high contrast (match royal theme)
            azanTime = Color(0xFFE040FB), // Bright magenta/pink (Material Purple A200)
            iqamahTime = Color(0xFF7C4DFF), // Deep vibrant purple (Material Deep Purple A200) - more distinct
            sunriseTime = Color(0xFFFF9100), // Bright amber (sunrise warm color)
            // Next prayer highlighting colors (even more vibrant for emphasis)
            nextAzanTime = Color(0xFFFF6BFF), // Ultra bright magenta/pink
            nextIqamahTime = Color(0xFFA070FF), // Brighter vibrant purple
            nextSunriseTime = Color(0xFFFFAB40), // Very bright amber
            backgroundMain = Color(0xFF000000), // Pure black
            surfaceCard = Color(0xFF1A1A1A), // Dark gray
            cardBackground = Color(0xFF252525), // Elevated dark gray
            // Purple UI elements (match prayer indicators)
            uiPrimary = Color(0xFF9575CD), // Light purple (Material Deep Purple 300)
            uiSecondary = Color(0xFFB39DDB), // Very light purple (Material Deep Purple 200)
            uiTertiary = Color(0xFF7E57C2), // Medium purple (Material Deep Purple 400)
            textPrimary = Color(0xFFFFFFFF), // Pure white
            textSecondary = Color(0xFFE0D0F0), // Lavender tinted gray
            shadowColor = Color(0xFF000000),
            overlayColor = Color(0xFF000000),
        )

    /**
     * Ocean Teal Theme
     * Calming teal with pearl white accents
     * Fresh and tranquil, ocean-inspired
     * Refreshing and modern for contemporary mosques
     */
    val OceanTeal =
        ColorTheme(
            id = "ocean_teal",
            name = "Ocean Teal",
            description = "Serene teal with pearl white accents",
            // Bright pearl white accents
            primaryAccent = Color(0xFFF5F5F5), // Very bright pearl
            primaryAccentLight = Color(0xFFFFFFFF), // Pure white
            primaryAccentDark = Color(0xFFE0E0E0), // Light gray
            // Vibrant teal surfaces
            surfacePrimary = Color(0xFF006064), // Deep teal (Material Cyan 900)
            surfaceSecondary = Color(0xFF00838F), // Medium teal (Material Cyan 700)
            surfaceTertiary = Color(0xFF00ACC1), // Light teal (Material Cyan 600)
            surfaceDark = Color(0xFF004D40), // Darkest teal (Material Teal 900)
            surfaceCenter = Color(0xFF00695C), // Center teal (Material Teal 800)
            secondaryAccent = Color(0xFFE0F7FA), // Very light cyan
            // Ocean teal/cyan prayer indicators (match ocean theme perfectly)
            azanTime = Color(0xFF26C6DA), // Bright teal (Material Cyan 400)
            iqamahTime = Color(0xFF4DD0E1), // Light cyan (Material Cyan 300)
            sunriseTime = Color(0xFFFFAB40), // Bright orange (sunrise warm color)
            // Next prayer highlighting colors (brighter ocean tones)
            nextAzanTime = Color(0xFF4DD8EC), // Very bright teal
            nextIqamahTime = Color(0xFF80DEEA), // Ultra light cyan
            nextSunriseTime = Color(0xFFFFCC66), // Very bright orange
            backgroundMain = Color(0xFF000000), // Pure black
            surfaceCard = Color(0xFF1A1A1A), // Dark gray
            cardBackground = Color(0xFF242424), // Elevated dark gray
            // Teal/cyan UI elements (match prayer indicators)
            uiPrimary = Color(0xFF26C6DA), // Bright teal (Material Cyan 400)
            uiSecondary = Color(0xFF4DD0E1), // Light cyan (Material Cyan 300)
            uiTertiary = Color(0xFF00ACC1), // Medium teal (Material Cyan 600)
            textPrimary = Color(0xFFFFFFFF), // Pure white
            textSecondary = Color(0xFFD0F0F0), // Cyan-tinted white
            shadowColor = Color(0xFF000000),
            overlayColor = Color(0xFF000000),
        )

    /**
     * Elegant Charcoal Theme
     * Modern dark gray with rose gold accents
     * Contemporary and sophisticated, minimalist design
     * Neutral and professional for modern spaces
     */
    val ElegantCharcoal =
        ColorTheme(
            id = "elegant_charcoal",
            name = "Elegant Charcoal",
            description = "Modern charcoal with rose gold accents",
            // Bright rose gold accents
            primaryAccent = Color(0xFFF5C4A6), // Bright rose gold (TV optimized)
            primaryAccentLight = Color(0xFFFFDCCC), // Very light rose gold
            primaryAccentDark = Color(0xFFE5A585), // Medium rose gold
            // Modern charcoal surfaces
            surfacePrimary = Color(0xFF2B2B2B), // Deep charcoal
            surfaceSecondary = Color(0xFF3A3A3A), // Medium charcoal
            surfaceTertiary = Color(0xFF4A4A4A), // Light charcoal
            surfaceDark = Color(0xFF1C1C1C), // Darkest charcoal
            surfaceCenter = Color(0xFF2A2A2A), // Center charcoal
            secondaryAccent = Color(0xFFFAFAFA), // Very light gray
            // Neutral rose gold/coral prayer indicators (match elegant theme)
            azanTime = Color(0xFFFF9E80), // Bright coral (warm neutral)
            iqamahTime = Color(0xFFFFB4A0), // Light coral/peach
            sunriseTime = Color(0xFFFF8A65), // Deep coral (sunrise warm)
            // Next prayer highlighting colors (brighter coral/peach)
            nextAzanTime = Color(0xFFFFB89D), // Very bright coral
            nextIqamahTime = Color(0xFFFFCBB3), // Ultra light coral/peach
            nextSunriseTime = Color(0xFFFFAA80), // Very bright coral/orange
            backgroundMain = Color(0xFF000000), // Pure black
            surfaceCard = Color(0xFF1A1A1A), // Dark gray
            cardBackground = Color(0xFF242424), // Elevated dark gray
            // Neutral warm gray/rose gold UI elements (match elegant theme)
            uiPrimary = Color(0xFFE6B8A2), // Rose gold (matches primary accent)
            uiSecondary = Color(0xFFF4D7C9), // Light rose gold
            uiTertiary = Color(0xFFD19B7E), // Dark rose gold
            textPrimary = Color(0xFFFFFFFF), // Pure white
            textSecondary = Color(0xFFE0E0E0), // Very bright gray
            shadowColor = Color(0xFF000000),
            overlayColor = Color(0xFF000000),
        )

    /**
     * Emerald Garden Theme
     * Rich emerald green with gold accents
     * Vibrant and fresh, inspired by lush gardens
     * Perfect for daytime mosque displays
     */
    val EmeraldGarden =
        ColorTheme(
            id = "emerald_garden",
            name = "Emerald Garden",
            description = "Vibrant emerald green with golden highlights",
            // Bright gold accents
            primaryAccent = Color(0xFFFFD700), // Pure gold
            primaryAccentLight = Color(0xFFFFE55C), // Light gold
            primaryAccentDark = Color(0xFFDAA520), // Dark gold
            // Rich emerald surfaces
            surfacePrimary = Color(0xFF0F5C3C), // Deep emerald
            surfaceSecondary = Color(0xFF1B7A52), // Medium emerald
            surfaceTertiary = Color(0xFF27976B), // Light emerald
            surfaceDark = Color(0xFF094029), // Darkest emerald
            surfaceCenter = Color(0xFF126744), // Center emerald
            secondaryAccent = Color(0xFFF0FFF4), // Very light mint
            // Bright green prayer indicators
            azanTime = Color(0xFF4ADE80), // Bright green
            iqamahTime = Color(0xFF22D3EE), // Bright cyan
            sunriseTime = Color(0xFFFBBF24), // Bright amber
            // Next prayer colors (extra bright)
            nextAzanTime = Color(0xFF6EE7A8), // Very bright green
            nextIqamahTime = Color(0xFF67E8F9), // Very bright cyan
            nextSunriseTime = Color(0xFFFCD34D), // Very bright amber
            backgroundMain = Color(0xFF000000), // Pure black
            surfaceCard = Color(0xFF1A1A1A), // Dark gray
            cardBackground = Color(0xFF242424), // Elevated dark gray
            // Golden-green UI elements
            uiPrimary = Color(0xFF34D399), // Emerald green
            uiSecondary = Color(0xFF6EE7B7), // Light emerald
            uiTertiary = Color(0xFF10B981), // Dark emerald
            textPrimary = Color(0xFFFFFFFF), // Pure white
            textSecondary = Color(0xFFD1FAE5), // Mint tinted white
            shadowColor = Color(0xFF000000),
            overlayColor = Color(0xFF000000),
        )

    /**
     * Burgundy Elegance Theme
     * Deep burgundy red with silver accents
     * Sophisticated and warm, traditional appearance
     * Perfect for formal mosque settings
     */
    val BurgundyElegance =
        ColorTheme(
            id = "burgundy_elegance",
            name = "Burgundy Elegance",
            description = "Deep burgundy red with elegant silver accents",
            // Bright silver accents
            primaryAccent = Color(0xFFE5E5E5), // Bright silver
            primaryAccentLight = Color(0xFFF5F5F5), // Very light silver
            primaryAccentDark = Color(0xFFC0C0C0), // Medium silver
            // Rich burgundy surfaces
            surfacePrimary = Color(0xFF5C1A1A), // Deep burgundy
            surfaceSecondary = Color(0xFF7A2626), // Medium burgundy
            surfaceTertiary = Color(0xFF993333), // Light burgundy
            surfaceDark = Color(0xFF3D0F0F), // Darkest burgundy
            surfaceCenter = Color(0xFF4A1616), // Center burgundy
            secondaryAccent = Color(0xFFFFF5F5), // Very light rose
            // Warm red/orange prayer indicators
            azanTime = Color(0xFFF87171), // Bright red
            iqamahTime = Color(0xFFFFB74D), // Bright orange
            sunriseTime = Color(0xFFFF9800), // Deep orange
            // Next prayer colors (extra bright)
            nextAzanTime = Color(0xFFFF8A8A), // Very bright red
            nextIqamahTime = Color(0xFFFFCC80), // Very bright orange
            nextSunriseTime = Color(0xFFFFB74D), // Very bright deep orange
            backgroundMain = Color(0xFF000000), // Pure black
            surfaceCard = Color(0xFF1A1A1A), // Dark gray
            cardBackground = Color(0xFF242424), // Elevated dark gray
            // Warm burgundy UI elements
            uiPrimary = Color(0xFFE57373), // Light burgundy/red
            uiSecondary = Color(0xFFEF9A9A), // Very light red
            uiTertiary = Color(0xFFD32F2F), // Medium red
            textPrimary = Color(0xFFFFFFFF), // Pure white
            textSecondary = Color(0xFFFFE6E6), // Rose-tinted white
            shadowColor = Color(0xFF000000),
            overlayColor = Color(0xFF000000),
        )

    /**
     * Sapphire Night Theme
     * Deep sapphire blue with pearl white accents
     * Cool and calming, evening-optimized
     * Perfect for night prayers
     */
    val SapphireNight =
        ColorTheme(
            id = "sapphire_night",
            name = "Sapphire Night",
            description = "Deep sapphire blue with pearl white elegance",
            // Bright pearl white accents
            primaryAccent = Color(0xFFF8F9FA), // Pearl white
            primaryAccentLight = Color(0xFFFFFFFF), // Pure white
            primaryAccentDark = Color(0xFFE9ECEF), // Light gray
            // Deep sapphire surfaces
            surfacePrimary = Color(0xFF0C1E42), // Deep sapphire
            surfaceSecondary = Color(0xFF162E5A), // Medium sapphire
            surfaceTertiary = Color(0xFF234073), // Light sapphire
            surfaceDark = Color(0xFF081129), // Darkest sapphire
            surfaceCenter = Color(0xFF0E1F3E), // Center sapphire
            secondaryAccent = Color(0xFFF0F4F8), // Very light blue-tint
            // Cool blue prayer indicators
            azanTime = Color(0xFF60A5FA), // Bright blue
            iqamahTime = Color(0xFF93C5FD), // Light blue
            sunriseTime = Color(0xFFFBBF24), // Bright amber
            // Next prayer colors (extra bright)
            nextAzanTime = Color(0xFF93C5FD), // Very bright blue
            nextIqamahTime = Color(0xFFBFDBFE), // Ultra light blue
            nextSunriseTime = Color(0xFFFCD34D), // Very bright amber
            backgroundMain = Color(0xFF000000), // Pure black
            surfaceCard = Color(0xFF0A0F1C), // Dark sapphire-tint
            cardBackground = Color(0xFF141B2E), // Elevated sapphire-tint
            // Cool blue UI elements
            uiPrimary = Color(0xFF3B82F6), // Blue
            uiSecondary = Color(0xFF60A5FA), // Light blue
            uiTertiary = Color(0xFF2563EB), // Dark blue
            textPrimary = Color(0xFFFFFFFF), // Pure white
            textSecondary = Color(0xFFDCE7F5), // Blue-tinted white
            shadowColor = Color(0xFF000000),
            overlayColor = Color(0xFF000000),
        )

    /**
     * Amber Sunset Theme
     * Warm amber and orange with cream accents
     * Warm and welcoming, sunset-inspired
     * Perfect for evening displays
     */
    val AmberSunset =
        ColorTheme(
            id = "amber_sunset",
            name = "Amber Sunset",
            description = "Warm amber sunset with cream highlights",
            // Cream accents
            primaryAccent = Color(0xFFFFF8E1), // Light cream
            primaryAccentLight = Color(0xFFFFFBF0), // Very light cream
            primaryAccentDark = Color(0xFFFFE082), // Medium cream
            // Warm amber surfaces
            surfacePrimary = Color(0xFF5C3D1F), // Deep amber-brown
            surfaceSecondary = Color(0xFF7A522B), // Medium amber-brown
            surfaceTertiary = Color(0xFF996A38), // Light amber-brown
            surfaceDark = Color(0xFF3D2614), // Darkest amber-brown
            surfaceCenter = Color(0xFF4A3118), // Center amber-brown
            secondaryAccent = Color(0xFFFFF9E6), // Very light amber
            // Warm sunset prayer indicators
            azanTime = Color(0xFFFFA726), // Bright orange
            iqamahTime = Color(0xFFFFB74D), // Light orange
            sunriseTime = Color(0xFFFF7043), // Coral orange
            // Next prayer colors (extra bright)
            nextAzanTime = Color(0xFFFFCC80), // Very bright orange
            nextIqamahTime = Color(0xFFFFD699), // Very light orange
            nextSunriseTime = Color(0xFFFF9575), // Very bright coral
            backgroundMain = Color(0xFF000000), // Pure black
            surfaceCard = Color(0xFF1C1410), // Dark warm gray
            cardBackground = Color(0xFF2A1F18), // Elevated warm gray
            // Warm amber UI elements
            uiPrimary = Color(0xFFFFB74D), // Amber
            uiSecondary = Color(0xFFFFCC80), // Light amber
            uiTertiary = Color(0xFFFFA726), // Dark amber
            textPrimary = Color(0xFFFFFFFF), // Pure white
            textSecondary = Color(0xFFFFE8CC), // Warm-tinted white
            shadowColor = Color(0xFF000000),
            overlayColor = Color(0xFF000000),
        )

    /** Themes authored for the Classic face: black background, identity carried by surface* slots. */
    private val classicEraThemes by lazy {
        listOf(
            ClassicMosque,
            MidnightBlue,
            DesertSand,
            RoyalPurple,
            OceanTeal,
            ElegantCharcoal,
            EmeraldGarden,
            BurgundyElegance,
            SapphireNight,
            AmberSunset,
        )
    }

    /**
     * The theme as the role-based faces (Ufuq, Safaa, Noor, Sahar, Kaash, Mihrab) should read it.
     * Classic-era themes use the same slots with different meanings (uiTertiary is not an alert,
     * the accent is often near-white, the background is always black), so they are re-expressed
     * through the portable roles; every other theme already follows the face contract.
     */
    fun forFaces(theme: ColorTheme): ColorTheme {
        if (theme !in classicEraThemes) return theme
        val a = theme.primaryAccent
        val isNeutral = maxOf(a.red, a.green, a.blue) - minOf(a.red, a.green, a.blue) < 0.15f
        return portableTheme(
            theme.id, theme.name, theme.description,
            background = lerp(theme.surfaceDark, Color.Black, 0.5f),
            panel = theme.surfaceDark,
            ink = theme.textPrimary,
            // A silver/pearl accent is indistinguishable from the ink, so use the theme's hue.
            accent = if (isNeutral) theme.nextAzanTime else a,
            alert = theme.sunriseTime,
        )
    }

    /**
     * Returns all available themes
     */
    fun getAllThemes(): List<ColorTheme> =
        classicEraThemes + listOf(
            DaylightIvory,
            MorningMist,
            ParchmentSepia,
            SandTerracotta,
            SlateSteel,
            ForestMoss,
            RoseCopper,
            InkSaffron,
            JewelAmethyst,
            MonoContrast,
            HorizonDusk,
            NoticePaper,
            AmberMatrix,
            AstralIndigo,
            CobaltTile,
        )

    /**
     * Gets a theme by its ID, returns ClassicMosque if not found
     */
    fun getThemeById(id: String): ColorTheme = getAllThemes().find { it.id == id } ?: ClassicMosque
}
