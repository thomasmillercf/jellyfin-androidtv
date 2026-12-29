package org.jellyfin.androidtv.ui.base

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.compositionLocalWithComputedDefaultOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import org.jellyfin.androidtv.preference.constant.AppTheme
import org.jellyfin.design.Tokens

private fun defaultColorScheme(): ColorScheme = ColorScheme(
	background = Tokens.Color.colorGrey975,
	onBackground = Tokens.Color.colorBluegrey25,
	button = Color(0xB3747474),
	onButton = Color(0xFFDDDDDD),
	buttonFocused = Color(0xE6CCCCCC),
	onButtonFocused = Color(0xFF444444),
	buttonDisabled = Color(0x33747474),
	onButtonDisabled = Color(0xFF686868),
	buttonActive = Color(0x4DCCCCCC),
	onButtonActive = Color(0xFFDDDDDD),
	input = Color(0xB3747474),
	onInput = Color(0xE6CCCCCC),
	inputFocused = Color(0xE6CCCCCC),
	onInputFocused = Color(0xFFDDDDDD),
	selectionControl = Color(0xB3747474),
	onSelectionControl = Tokens.Color.colorBluegrey25,
	selectionControlActive = Tokens.Color.colorCyan500,
	rangeControlBackground = Tokens.Color.colorBluegrey700,
	rangeControlFill = Tokens.Color.colorCyan500,
	rangeControlKnob = Tokens.Color.colorBluegrey100,
	seekbarBuffer = Tokens.Color.colorBluegrey300,
	recording = Tokens.Color.colorRed300,
	onRecording = Tokens.Color.colorRed25,
	badge = Tokens.Color.colorCyan500,
	onBadge = Tokens.Color.colorBluegrey100,
	listHeader = Tokens.Color.colorGrey50,
	listOverline = Tokens.Color.colorGrey500,
	listHeadline = Tokens.Color.colorGrey25,
	listCaption = Tokens.Color.colorGrey200,
	listButton = Color.Transparent,
	listButtonFocused = Tokens.Color.colorBluegrey800,
	surface = Tokens.Color.colorBluegrey900,
	scrim = Tokens.Color.colorBlack.copy(alpha = 0.67f),
)

@Immutable
data class ColorScheme(
	val background: Color,
	val onBackground: Color,

	val button: Color,
	val onButton: Color,
	val buttonFocused: Color,
	val onButtonFocused: Color,
	val buttonDisabled: Color,
	val onButtonDisabled: Color,
	val buttonActive: Color,
	val onButtonActive: Color,

	val input: Color,
	val onInput: Color,
	val inputFocused: Color,
	val onInputFocused: Color,

	val selectionControl: Color,
	val onSelectionControl: Color,
	val selectionControlActive: Color,

	val rangeControlBackground: Color,
	val rangeControlFill: Color,
	val rangeControlKnob: Color,
	val seekbarBuffer: Color,

	val recording: Color,
	val onRecording: Color,

	val badge: Color,
	val onBadge: Color,

	val listHeader: Color,
	val listOverline: Color,
	val listHeadline: Color,
	val listCaption: Color,
	val listButton: Color,
	val listButtonFocused: Color,

	val surface: Color,
	val scrim: Color,

	val accent: Color = Tokens.Color.colorCyan500,
	val focusRing: Color = Color.Transparent,
	val backgroundGradient: List<Color> = emptyList(),
	val backdropTint: Color = Color(0x94101010),
)

private fun themedColorScheme(
	gradient: List<Color>,
	surface: Color,
	accent: Color,
	onAccent: Color,
	text: Color,
	focusRing: Color = accent,
) = defaultColorScheme().copy(
	background = gradient.last(),
	onBackground = text,
	button = text.copy(alpha = 0.14f),
	onButton = text,
	buttonFocused = accent,
	onButtonFocused = onAccent,
	buttonDisabled = text.copy(alpha = 0.06f),
	onButtonDisabled = text.copy(alpha = 0.4f),
	buttonActive = accent.copy(alpha = 0.3f),
	onButtonActive = text,
	input = text.copy(alpha = 0.14f),
	onInput = text,
	inputFocused = accent,
	onInputFocused = onAccent,
	selectionControl = text.copy(alpha = 0.4f),
	onSelectionControl = onAccent,
	selectionControlActive = accent,
	rangeControlBackground = lerp(surface, text, 0.25f),
	rangeControlFill = accent,
	rangeControlKnob = text,
	seekbarBuffer = lerp(surface, text, 0.5f),
	badge = accent,
	onBadge = onAccent,
	listHeader = text,
	listOverline = lerp(surface, text, 0.55f),
	listHeadline = text,
	listCaption = lerp(surface, text, 0.75f),
	listButtonFocused = lerp(surface, accent, 0.3f),
	surface = surface,
	accent = accent,
	focusRing = focusRing,
	backgroundGradient = gradient,
	backdropTint = gradient.last().copy(alpha = 0.62f),
)

fun AppTheme.colorScheme(): ColorScheme = when (this) {
	AppTheme.DARK -> defaultColorScheme()
	AppTheme.EMERALD -> defaultColorScheme().copy(accent = Color(0xFF52B54B))
	AppTheme.MUTED_PURPLE -> defaultColorScheme().copy(accent = Color(0xFF627EC8))
	AppTheme.MIDNIGHT_CINEMA -> themedColorScheme(
		gradient = listOf(Color(0xFF0B1026), Color(0xFF05060F)),
		surface = Color(0xFF141A38),
		accent = Color(0xFFF2C14E),
		onAccent = Color(0xFF1A1300),
		text = Color(0xFFF4F1E6),
	)
	AppTheme.AURORA -> themedColorScheme(
		gradient = listOf(Color(0xFF06323A), Color(0xFF0D2B45), Color(0xFF22164D)),
		surface = Color(0xFF12283A),
		accent = Color(0xFF5EF2C2),
		onAccent = Color(0xFF00281C),
		text = Color(0xFFEAFBF6),
	)
	AppTheme.SUNSET -> themedColorScheme(
		gradient = listOf(Color(0xFF1F0B33), Color(0xFF5A1E3F), Color(0xFF9A3D25)),
		surface = Color(0xFF34143F),
		accent = Color(0xFFFF8A5B),
		onAccent = Color(0xFF2B0C00),
		text = Color(0xFFFFF1E8),
	)
	AppTheme.NEON_ARCADE -> themedColorScheme(
		gradient = listOf(Color(0xFF120824), Color(0xFF07060D)),
		surface = Color(0xFF150F26),
		accent = Color(0xFFFF2BD6),
		onAccent = Color(0xFF14001A),
		text = Color(0xFFF5EBFF),
		focusRing = Color(0xFF23E6FF),
	)
	AppTheme.DEEP_OCEAN -> themedColorScheme(
		gradient = listOf(Color(0xFF04284A), Color(0xFF010A17)),
		surface = Color(0xFF0A2A47),
		accent = Color(0xFF2FD4E0),
		onAccent = Color(0xFF00242A),
		text = Color(0xFFE6F6FA),
	)
	AppTheme.FOREST -> themedColorScheme(
		gradient = listOf(Color(0xFF14301F), Color(0xFF08130D)),
		surface = Color(0xFF1A3324),
		accent = Color(0xFFE8A33D),
		onAccent = Color(0xFF241500),
		text = Color(0xFFF1EDDD),
	)
	AppTheme.CANDY_POP -> themedColorScheme(
		gradient = listOf(Color(0xFF5B2A9D), Color(0xFFC13C8E)),
		surface = Color(0xFF47207F),
		accent = Color(0xFFFFD93D),
		onAccent = Color(0xFF3A2600),
		text = Color(0xFFFFFFFF),
	)
	AppTheme.EMBER -> themedColorScheme(
		gradient = listOf(Color(0xFF241613), Color(0xFF0D0908)),
		surface = Color(0xFF2A1B17),
		accent = Color(0xFFFF5A36),
		onAccent = Color(0xFF260700),
		text = Color(0xFFFBEDE8),
	)
	AppTheme.PURE_BLACK -> themedColorScheme(
		gradient = listOf(Color(0xFF000000), Color(0xFF000000)),
		surface = Color(0xFF151515),
		accent = Color(0xFFFFFFFF),
		onAccent = Color(0xFF000000),
		text = Color(0xFFFFFFFF),
	)
	AppTheme.ROSE_QUARTZ -> themedColorScheme(
		gradient = listOf(Color(0xFF35202F), Color(0xFF1A1018)),
		surface = Color(0xFF3A2433),
		accent = Color(0xFFF2A6B8),
		onAccent = Color(0xFF33101B),
		text = Color(0xFFFBEFF2),
	)
}

val LocalColorScheme = compositionLocalWithComputedDefaultOf { ActiveTheme.colorScheme }
