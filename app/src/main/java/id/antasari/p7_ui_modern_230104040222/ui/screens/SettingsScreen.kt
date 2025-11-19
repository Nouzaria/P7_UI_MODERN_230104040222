package id.antasari.p7_ui_modern_230104040222.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material.icons.outlined.Palette
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.antasari.p7_ui_modern_230104040222.ui.components.AppTopBar

@Composable
fun SettingsScreen(
    darkTheme: Boolean,
    dynamicColor: Boolean,
    onBack: () -> Unit,
    onToggleDarkTheme: () -> Unit,
    onToggleDynamicColor: () -> Unit
) {
    Surface {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            AppTopBar(title = "Settings", onBackClick = onBack)

            // Light / Dark Mode
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = if (darkTheme) Icons.Outlined.DarkMode else Icons.Outlined.LightMode,
                        contentDescription = null
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = if (darkTheme) "Dark mode" else "Light mode",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
                Switch(
                    checked = darkTheme,
                    onCheckedChange = { onToggleDarkTheme() }
                )
            }

            // Dynamic Color (opsional)
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Outlined.Palette,
                        contentDescription = null
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "Dynamic color (Android 12+)",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
                Switch(
                    checked = dynamicColor,
                    onCheckedChange = { onToggleDynamicColor() }
                )
            }
        }
    }
}
