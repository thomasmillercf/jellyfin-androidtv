package org.jellyfin.androidtv.ui.base

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe
import org.jellyfin.androidtv.preference.constant.AppTheme

class ActiveThemeTests : FunSpec({
	test("Every theme has a color scheme and shapes") {
		AppTheme.entries.forEach { theme ->
			ActiveTheme.theme = theme
			ActiveTheme.colorScheme shouldBe theme.colorScheme()
			ActiveTheme.shapes shouldBe theme.shapes()
		}
	}
})
