package org.jellyfin.androidtv.ui.composable.modifier

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp

private const val REST_ANGLE = 24f
private const val SWAY_ANGLE = 9f
private const val CAMERA_DISTANCE = 7f

// Leaves room for the near edge, which perspective enlarges past the bounds of the view
private const val REST_SCALE = 0.83f
private const val FOCUS_SCALE = 0.93f

private val noSway = mutableFloatStateOf(0f)

/**
 * Leans a card back like a case on a shelf and swings it round to face the viewer when focused.
 */
@Composable
fun Modifier.card3d(focused: Boolean, shape: Shape): Modifier {
	val focus by animateFloatAsState(
		targetValue = if (focused) 1f else 0f,
		animationSpec = spring(dampingRatio = 0.5f, stiffness = Spring.StiffnessLow),
		label = "Card focus",
	)
	val sway by if (focused) {
		rememberInfiniteTransition(label = "Card sway").animateFloat(
			initialValue = -1f,
			targetValue = 1f,
			animationSpec = infiniteRepeatable(tween(2400, easing = FastOutSlowInEasing), RepeatMode.Reverse),
			label = "Card sway",
		)
	} else {
		noSway
	}

	return this
		.graphicsLayer {
			rotationY = REST_ANGLE * (1f - focus) + SWAY_ANGLE * sway * focus
			rotationX = -SWAY_ANGLE / 3f * sway * focus
			cameraDistance = CAMERA_DISTANCE
			val scale = REST_SCALE + (FOCUS_SCALE - REST_SCALE) * focus.coerceIn(0f, 1f)
			scaleX = scale
			scaleY = scale
			shadowElevation = (6.dp * focus.coerceIn(0f, 1f)).toPx()
			this.shape = shape
			clip = true
		}
		.drawWithContent {
			drawContent()

			val lit = focus.coerceIn(0f, 1f)
			val center = size.width * (0.5f + 0.6f * sway)
			drawRect(
				Brush.linearGradient(
					colors = listOf(Color.Transparent, Color.White.copy(alpha = 0.22f * lit), Color.Transparent),
					start = Offset(center - size.width * 0.35f, 0f),
					end = Offset(center + size.width * 0.35f, size.height * 0.4f),
				)
			)
			drawRect(
				Brush.horizontalGradient(
					listOf(Color.Transparent, Color.Black.copy(alpha = 0.45f * (1f - lit)))
				)
			)
		}
}
