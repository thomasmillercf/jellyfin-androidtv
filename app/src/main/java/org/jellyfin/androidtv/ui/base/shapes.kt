package org.jellyfin.androidtv.ui.base

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.compositionLocalWithComputedDefaultOf
import androidx.compose.ui.unit.dp
import org.jellyfin.androidtv.preference.constant.AppTheme

object ShapeDefaults {
	val ExtraSmall: CornerBasedShape = RoundedCornerShape(4.0.dp)
	val Small: CornerBasedShape = RoundedCornerShape(8.0.dp)
	val Medium: CornerBasedShape = RoundedCornerShape(12.0.dp)
	val Large: CornerBasedShape = RoundedCornerShape(16.0.dp)
	val ExtraLarge: CornerBasedShape = RoundedCornerShape(28.0.dp)
}

@Immutable
data class Shapes(
	val extraSmall: CornerBasedShape = ShapeDefaults.ExtraSmall,
	val small: CornerBasedShape = ShapeDefaults.Small,
	val medium: CornerBasedShape = ShapeDefaults.Medium,
	val large: CornerBasedShape = ShapeDefaults.Large,
	val extraLarge: CornerBasedShape = ShapeDefaults.ExtraLarge,
	val button: CornerBasedShape = CircleShape,
)

private fun scaledShapes(scale: Float, button: CornerBasedShape = CircleShape) = Shapes(
	extraSmall = RoundedCornerShape((4 * scale).dp),
	small = RoundedCornerShape((8 * scale).dp),
	medium = RoundedCornerShape((12 * scale).dp),
	large = RoundedCornerShape((16 * scale).dp),
	extraLarge = RoundedCornerShape((28 * scale).dp),
	button = button,
)

fun AppTheme.shapes(): Shapes = when (this) {
	AppTheme.DARK, AppTheme.EMERALD, AppTheme.MUTED_PURPLE,
	AppTheme.AURORA, AppTheme.SUNSET -> Shapes()
	AppTheme.MIDNIGHT_CINEMA, AppTheme.FOREST -> scaledShapes(0.6f)
	AppTheme.EMBER -> scaledShapes(0.35f, button = RoundedCornerShape(4.dp))
	AppTheme.NEON_ARCADE, AppTheme.PURE_BLACK -> scaledShapes(0f, button = RoundedCornerShape(0.dp))
	AppTheme.DEEP_OCEAN, AppTheme.ROSE_QUARTZ -> scaledShapes(1.4f)
	AppTheme.CANDY_POP -> scaledShapes(1.8f)
}

val LocalShapes = compositionLocalWithComputedDefaultOf { ActiveTheme.shapes }
