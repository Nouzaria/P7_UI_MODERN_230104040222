package id.antasari.p7_ui_modern_230104040222

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import id.antasari.p7_ui_modern_230104040222.ui.navigation.AppNavHost
import id.antasari.p7_ui_modern_230104040222.ui.theme.MyAppTheme

class MainActivity : ComponentActivity() {

    companion object {
        private const val PREFS_NAME = "ui_settings"
        private const val KEY_DARK_THEME = "dark_theme"
        private const val KEY_DYNAMIC_COLOR = "dynamic_color"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Baca nilai awal dari SharedPreferences
        val prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
        val initialDarkTheme = prefs.getBoolean(KEY_DARK_THEME, false)
        val initialDynamicColor = prefs.getBoolean(KEY_DYNAMIC_COLOR, true)

        setContent {
            var darkTheme by rememberSaveable { mutableStateOf(initialDarkTheme) }
            var dynamicColor by rememberSaveable { mutableStateOf(initialDynamicColor) }

            fun savePreferences() {
                prefs.edit()
                    .putBoolean(KEY_DARK_THEME, darkTheme)
                    .putBoolean(KEY_DYNAMIC_COLOR, dynamicColor)
                    .apply()
            }

            MyAppTheme(
                darkTheme = darkTheme,
                dynamicColor = dynamicColor
            ) {
                AppNavHost(
                    darkTheme = darkTheme,
                    dynamicColor = dynamicColor,
                    onToggleDarkTheme = {
                        darkTheme = !darkTheme
                        savePreferences()
                    },
                    onToggleDynamicColor = {
                        dynamicColor = !dynamicColor
                        savePreferences()
                    }
                )
            }
        }
    }
}
