package org.jellyfin.androidtv.util

import androidx.activity.viewModels
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.ViewModel
import org.jellyfin.androidtv.R
import org.jellyfin.androidtv.preference.UserPreferences
import org.jellyfin.androidtv.preference.constant.AppTheme
import org.jellyfin.androidtv.ui.base.ActiveTheme
import org.koin.android.ext.android.inject
import timber.log.Timber

/**
 * Getter to get the style resource for a given theme.
 */
private val AppTheme.style
	get() = when (this) {
		AppTheme.DARK -> R.style.Theme_Jellyfin
		AppTheme.EMERALD -> R.style.Theme_Jellyfin_Emerald
		AppTheme.MUTED_PURPLE -> R.style.Theme_Jellyfin_MutedPurple
		AppTheme.MIDNIGHT_CINEMA -> R.style.Theme_Jellyfin_MidnightCinema
		AppTheme.AURORA -> R.style.Theme_Jellyfin_Aurora
		AppTheme.SUNSET -> R.style.Theme_Jellyfin_Sunset
		AppTheme.NEON_ARCADE -> R.style.Theme_Jellyfin_NeonArcade
		AppTheme.DEEP_OCEAN -> R.style.Theme_Jellyfin_DeepOcean
		AppTheme.FOREST -> R.style.Theme_Jellyfin_Forest
		AppTheme.CANDY_POP -> R.style.Theme_Jellyfin_CandyPop
		AppTheme.EMBER -> R.style.Theme_Jellyfin_Ember
		AppTheme.PURE_BLACK -> R.style.Theme_Jellyfin_PureBlack
		AppTheme.ROSE_QUARTZ -> R.style.Theme_Jellyfin_RoseQuartz
	}

/**
 * Private view model for the [applyTheme] extension to store the currently set theme.
 */
class ThemeViewModel : ViewModel() {
	var theme: AppTheme? = null
}

/**
 * Extension function to set the theme. Should be called in [FragmentActivity.onCreate] and
 * [FragmentActivity.onResume]. It recreates the activity when the theme changed after it was set.
 * Do not call during resume if the activity may not be recreated (like in the video player).
 */
fun FragmentActivity.applyTheme() {
	val viewModel by viewModels<ThemeViewModel>()
	val userPreferences by inject<UserPreferences>()
	val theme = userPreferences[UserPreferences.appTheme]
	ActiveTheme.cards3d = userPreferences[UserPreferences.cards3dEnabled]

	if (viewModel.theme != theme) {
		if (viewModel.theme != null) {
			Timber.i("Recreating activity to apply theme")
			viewModel.theme = null
			recreate()
		} else {
			Timber.i("Applying theme $theme")
			viewModel.theme = theme
			ActiveTheme.theme = theme
			setTheme(theme.style)
		}
	}
}
