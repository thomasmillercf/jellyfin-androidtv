package org.jellyfin.androidtv.ui.pin

import android.view.KeyEvent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.nativeKeyCode
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jellyfin.androidtv.R
import org.jellyfin.androidtv.auth.repository.ProfileLockRepository
import org.jellyfin.androidtv.ui.base.Icon
import org.jellyfin.androidtv.ui.base.JellyfinTheme
import org.jellyfin.androidtv.ui.base.Text
import org.jellyfin.androidtv.ui.base.button.Button

private val KeyWidth = 72.dp
private val KeyHeight = 48.dp
private val KeySpacing = 8.dp

/**
 * Number pad for a remote control.
 *
 * @param length Submits as soon as this many digits are entered, or shows a confirm key when null.
 */
@Composable
fun PinEntry(
	length: Int?,
	onSubmit: (pin: String) -> Unit,
	modifier: Modifier = Modifier,
	enabled: Boolean = true,
) {
	val focusRequester = remember { FocusRequester() }
	var pin by remember { mutableStateOf("") }

	fun submit() {
		val entered = pin
		pin = ""
		onSubmit(entered)
	}

	fun addDigit(digit: Int) {
		if (!enabled || pin.length >= (length ?: ProfileLockRepository.PIN_LENGTH.last)) return
		pin += digit
		if (pin.length == length) submit()
	}

	fun removeDigit() {
		pin = pin.dropLast(1)
	}

	Column(
		modifier = modifier.onKeyEvent { event ->
			val digit = event.key.nativeKeyCode.toDigit()
			when {
				event.type != KeyEventType.KeyDown -> false
				digit != null -> true.also { addDigit(digit) }
				event.key.nativeKeyCode == KeyEvent.KEYCODE_DEL -> true.also { removeDigit() }
				else -> false
			}
		},
		horizontalAlignment = Alignment.CenterHorizontally,
		verticalArrangement = Arrangement.spacedBy(KeySpacing),
	) {
		PinDots(filled = pin.length, total = length ?: ProfileLockRepository.PIN_LENGTH.last)
		Spacer(Modifier.height(KeySpacing))

		for (row in listOf(1..3, 4..6, 7..9)) {
			Row(horizontalArrangement = Arrangement.spacedBy(KeySpacing)) {
				for (digit in row) DigitKey(
					digit = digit,
					onClick = { addDigit(digit) },
					modifier = if (digit == 5) Modifier.focusRequester(focusRequester) else Modifier,
				)
			}
		}

		Row(horizontalArrangement = Arrangement.spacedBy(KeySpacing)) {
			PinKey(onClick = ::removeDigit) {
				Icon(
					imageVector = ImageVector.vectorResource(R.drawable.ic_backspace),
					contentDescription = stringResource(R.string.pin_delete_digit),
				)
			}
			DigitKey(digit = 0, onClick = { addDigit(0) })
			if (length == null) PinKey(
				onClick = { if (enabled && pin.length in ProfileLockRepository.PIN_LENGTH) submit() },
			) {
				Icon(
					imageVector = ImageVector.vectorResource(R.drawable.ic_check),
					contentDescription = stringResource(R.string.lbl_ok),
				)
			} else Spacer(Modifier.width(KeyWidth))
		}
	}

	LaunchedEffect(focusRequester) { focusRequester.requestFocus() }
}

@Composable
private fun PinDots(filled: Int, total: Int) = Row(
	horizontalArrangement = Arrangement.spacedBy(12.dp),
) {
	repeat(total) { index ->
		val color = JellyfinTheme.colorScheme.onBackground
		Box(
			modifier = Modifier
				.size(14.dp)
				.border(2.dp, color, CircleShape)
				.then(if (index < filled) Modifier.background(color, CircleShape) else Modifier)
		)
	}
}

@Composable
private fun DigitKey(
	digit: Int,
	onClick: () -> Unit,
	modifier: Modifier = Modifier,
) = PinKey(onClick, modifier) {
	Text(digit.toString(), fontSize = 20.sp)
}

@Composable
private fun PinKey(
	onClick: () -> Unit,
	modifier: Modifier = Modifier,
	content: @Composable () -> Unit,
) = Button(
	onClick = onClick,
	modifier = modifier.size(KeyWidth, KeyHeight),
	contentPadding = PaddingValues(),
) {
	Box(Modifier.size(KeyWidth, KeyHeight), contentAlignment = Alignment.Center) { content() }
}

private fun Int.toDigit() = when (this) {
	in KeyEvent.KEYCODE_0..KeyEvent.KEYCODE_9 -> this - KeyEvent.KEYCODE_0
	in KeyEvent.KEYCODE_NUMPAD_0..KeyEvent.KEYCODE_NUMPAD_9 -> this - KeyEvent.KEYCODE_NUMPAD_0
	else -> null
}
