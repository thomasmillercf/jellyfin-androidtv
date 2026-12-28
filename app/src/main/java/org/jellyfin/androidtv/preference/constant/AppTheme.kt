package org.jellyfin.androidtv.preference.constant

import org.jellyfin.androidtv.R
import org.jellyfin.preference.PreferenceEnum

enum class AppTheme(
	override val nameRes: Int,
) : PreferenceEnum {
	/**
	 * The default dark theme
	 */
	DARK(R.string.pref_theme_dark),

	/**
	 * The "classic" emerald theme
	 */
	EMERALD(R.string.pref_theme_emerald),

	/**
	 * A theme with a more muted accent color, inspired by CTalvio's Monochromic CSS theme for Jellyfin Web
	 */
	MUTED_PURPLE(R.string.pref_theme_muted_purple),

	MIDNIGHT_CINEMA(R.string.pref_theme_midnight_cinema),
	AURORA(R.string.pref_theme_aurora),
	SUNSET(R.string.pref_theme_sunset),
	NEON_ARCADE(R.string.pref_theme_neon_arcade),
	DEEP_OCEAN(R.string.pref_theme_deep_ocean),
	FOREST(R.string.pref_theme_forest),
	CANDY_POP(R.string.pref_theme_candy_pop),
	EMBER(R.string.pref_theme_ember),
	PURE_BLACK(R.string.pref_theme_pure_black),
	ROSE_QUARTZ(R.string.pref_theme_rose_quartz),
}
