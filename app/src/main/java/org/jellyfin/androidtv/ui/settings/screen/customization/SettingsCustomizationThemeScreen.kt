package org.jellyfin.androidtv.ui.settings.screen.customization

import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.fragment.app.FragmentActivity
import org.jellyfin.androidtv.R
import org.jellyfin.androidtv.preference.UserPreferences
import org.jellyfin.androidtv.preference.constant.AppTheme
import org.jellyfin.androidtv.ui.base.ActiveTheme
import org.jellyfin.androidtv.ui.base.Text
import org.jellyfin.androidtv.ui.base.colorScheme
import org.jellyfin.androidtv.ui.base.form.RadioButton
import org.jellyfin.androidtv.ui.base.list.ListButton
import org.jellyfin.androidtv.ui.base.list.ListSection
import org.jellyfin.androidtv.ui.base.shapes
import org.jellyfin.androidtv.ui.navigation.LocalRouter
import org.jellyfin.androidtv.ui.navigation.focus.focusKey
import org.jellyfin.androidtv.ui.settings.compat.rememberPreference
import org.jellyfin.androidtv.ui.settings.composable.SettingsColumn
import org.jellyfin.androidtv.util.applyTheme
import org.koin.compose.koinInject

@Composable
fun SettingsCustomizationThemeScreen() {
	val router = LocalRouter.current
	val activity = LocalActivity.current
	val userPreferences = koinInject<UserPreferences>()
	var appTheme by rememberPreference(userPreferences, UserPreferences.appTheme)

	DisposableEffect(Unit) {
		onDispose { ActiveTheme.theme = userPreferences[UserPreferences.appTheme] }
	}

	SettingsColumn {
		item {
			ListSection(
				overlineContent = { Text(stringResource(R.string.pref_customization).uppercase()) },
				headingContent = { Text(stringResource(R.string.pref_app_theme)) },
			)
		}

		items(AppTheme.entries) { entry ->
			val interactionSource = remember { MutableInteractionSource() }
			val focused by interactionSource.collectIsFocusedAsState()
			LaunchedEffect(focused) {
				if (focused) ActiveTheme.theme = entry
			}

			ListButton(
				headingContent = { Text(stringResource(entry.nameRes)) },
				leadingContent = { ThemeSwatch(entry) },
				trailingContent = { RadioButton(checked = appTheme == entry) },
				interactionSource = interactionSource,
				onClick = {
					appTheme = entry
					router.back()
					(activity as? FragmentActivity)?.applyTheme()
				},
				modifier = Modifier
					.focusKey("app_theme_${entry.name}", initialFocus = appTheme == entry)
			)
		}
	}
}

@Composable
private fun ThemeSwatch(theme: AppTheme) {
	val colorScheme = remember(theme) { theme.colorScheme() }
	val shape = remember(theme) { theme.shapes().extraSmall }
	val background = remember(colorScheme) {
		if (colorScheme.backgroundGradient.isNotEmpty()) Brush.linearGradient(colorScheme.backgroundGradient)
		else SolidColor(colorScheme.background)
	}

	Box(
		contentAlignment = Alignment.Center,
		modifier = Modifier
			.size(width = 32.dp, height = 20.dp)
			.clip(shape)
			.background(background),
	) {
		Box(
			modifier = Modifier
				.size(8.dp)
				.background(colorScheme.accent, CircleShape)
		)
	}
}
