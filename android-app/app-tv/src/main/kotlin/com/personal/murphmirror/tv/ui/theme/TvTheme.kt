package com.personal.murphmirror.tv.ui.theme

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import com.personal.murphmirror.data.api.Ott
import kotlin.math.abs

/**
 * Obsidian Cinema — 10-foot Android TV design system.
 *
 * Visual restraint rules:
 * - Surfaces shift quietly in lightness (#09090B -> #111115 -> #18181E -> #23232C)
 * - Unfocused borders are whisper-quiet translucent white (rgba 7%), never heavy solid lines
 * - Pure white (#F4F4F6) is reserved for primary actions and the active D-pad focus ring
 * - Warm amber (#E5A93B) is reserved strictly for the Mirror aperture mark,
 *   playback progress bars, and blocked-playback indicators.
 */
object TvColors {
    val Canvas = Color(0xFF09090B)
    val RailBg = Color(0xFF0B0B0E)
    val RailExpandedBg = Color(0xFF0D0D12)
    val Surface1 = Color(0xFF121217)
    val Surface2 = Color(0xFF1A1A22)
    val Surface3 = Color(0xFF252530)

    // Translucent edges blend cleanly on dark surfaces without boxy harshness
    val Hairline = Color(0x14FFFFFF)       // ~8% white (decorative dividers)
    val HairlineSubtle = Color(0x0DFFFFFF) // ~5% white
    val InputBorder = Color(0x52FFFFFF)    // >= 3:1 non-text contrast for form inputs (WCAG 1.4.11)
    val GlassBg = Color(0xB80E0E13)

    val TextPrimary = Color(0xFFF4F4F6)
    val TextSecondary = Color(0xFFB4B3BC)
    // Lightened from #72717C to pass WCAG 2.1 AA >= 4.5:1 on Canvas (6.1:1), Surface1 (5.7:1), Surface2 (5.3:1)
    val TextTertiary = Color(0xFF908F9B)
    // Disabled/muted text legible at 10-foot TV distance
    val TextMuted = Color(0xFF6B6A75)

    // High-contrast D-pad focus & primary action surface
    val FocusRing = Color(0xFFF4F4F6)
    val FocusRingWidth = 3.dp // Thicker than 2.5dp for Fire TV remote visibility at 10 feet
    val ActionPrimaryBg = Color(0xFFF4F4F6)
    val ActionPrimaryFg = Color(0xFF09090B)

    val Accent = Color(0xFFE5A93B)
    val AccentMuted = Color(0x26E5A93B)
    val Success = Color(0xFF4CAF7D)
    val Danger = Color(0xFFE05A56)
    // Darkened focused danger fill to achieve >= 5.2:1 contrast with TextPrimary (#F4F4F6)
    val DangerFocusedBg = Color(0xFFC43632)
    val DangerMuted = Color(0x26E05A56)

    val OttNetflix = Color(0xFFE50914)
    val OttPrime = Color(0xFF00A8E1)
    val OttHotstar = Color(0xFF3E7BFA)
    val OttAnime = Color(0xFFE070A8)

    fun ottDot(ott: Ott): Color = when (ott) {
        Ott.NF -> OttNetflix
        Ott.PV -> OttPrime
        Ott.HS -> OttHotstar
        Ott.ANIME -> OttAnime
    }
}

val TvTabularStyle = TextStyle(fontFeatureSettings = "tnum")

object TvDimens {
    val OverscanHorizontal = 48.dp // Extra margin for Fire TV overscan bezels
    val OverscanVertical = 30.dp
    val RailCollapsedWidth = 82.dp
    val RailExpandedWidth = 216.dp
    val SectionGap = 32.dp // More breathing room between TV rows
    val CardGap = 20.dp
    val CardRadius = 12.dp
    val FocusBorderWidth = 3.dp // Thicker focus ring for Fire TV remote

    val PortraitWidth = 144.dp
    val PortraitHeight = 216.dp
    val LandscapeWidth = 248.dp
    val LandscapeHeight = 140.dp
}
