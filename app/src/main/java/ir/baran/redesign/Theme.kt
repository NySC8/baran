package ir.baran.redesign

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

class Palette(
    val id: String, val name: String, val dark: Boolean,
    val primary: Color, val onPrimary: Color, val accent: Color,
    val bg: Color, val surface: Color, val text: Color, val sub: Color,
)

val Palettes = listOf(
    Palette("green", "سبز کشاورزی", false, Color(0xFF1B6B4F), Color.White, Color(0xFFE0A526), Color(0xFFF4F7F3), Color.White, Color(0xFF14201B), Color(0xFF4A5A52)),
    Palette("navy", "آبی سازمانی", false, Color(0xFF1F3A5F), Color.White, Color(0xFF2E8B8B), Color(0xFFF3F5F9), Color.White, Color(0xFF111827), Color(0xFF4B5563)),
    Palette("sand", "خاکی گرم", false, Color(0xFF7A4B1E), Color.White, Color(0xFF2F7D5B), Color(0xFFFAF6EF), Color.White, Color(0xFF2A2018), Color(0xFF5C4D40)),
    Palette("night", "شب", true, Color(0xFF4FC3A1), Color(0xFF06241B), Color(0xFFFFC857), Color(0xFF121A17), Color(0xFF1B2622), Color(0xFFF1F5F3), Color(0xFFB5C4BD)),
)

val Vazir = FontFamily(
    Font(R.font.vazirmatn_regular, FontWeight.Normal),
    Font(R.font.vazirmatn_medium, FontWeight.Medium),
    Font(R.font.vazirmatn_bold, FontWeight.Bold),
)

private fun t(w: FontWeight, size: Int, line: Int) =
    TextStyle(fontFamily = Vazir, fontWeight = w, fontSize = size.sp, lineHeight = line.sp)

private val BaranType = Typography(
    headlineMedium = t(FontWeight.Bold, 28, 40),
    titleLarge = t(FontWeight.Bold, 22, 32),
    titleMedium = t(FontWeight.Medium, 18, 28),
    titleSmall = t(FontWeight.Medium, 16, 24),
    bodyLarge = t(FontWeight.Normal, 17, 28),
    bodyMedium = t(FontWeight.Normal, 16, 26),
    bodySmall = t(FontWeight.Normal, 14, 22),
    labelLarge = t(FontWeight.Medium, 16, 24),
    labelMedium = t(FontWeight.Medium, 14, 20),
    labelSmall = t(FontWeight.Medium, 13, 18),
)

@Composable
fun BaranTheme(p: Palette, content: @Composable () -> Unit) {
    val base = if (p.dark) darkColorScheme() else lightColorScheme()
    val scheme = base.copy(
        primary = p.primary, onPrimary = p.onPrimary,
        secondary = p.accent, background = p.bg, onBackground = p.text,
        surface = p.surface, onSurface = p.text, onSurfaceVariant = p.sub,
        outline = p.sub, outlineVariant = p.sub.copy(alpha = 0.25f),
        secondaryContainer = p.primary.copy(alpha = 0.18f), onSecondaryContainer = p.text,
    )
    MaterialTheme(colorScheme = scheme, typography = BaranType, content = content)
}
