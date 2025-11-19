package id.antasari.p7_ui_modern_230104040222.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.antasari.p7_ui_modern_230104040222.ui.components.AppButton
import id.antasari.p7_ui_modern_230104040222.ui.components.AppCard
import id.antasari.p7_ui_modern_230104040222.ui.components.AppTopBar

@Composable
fun HomeScreen(
    onNavigateProfile: () -> Unit,
    onNavigateSettings: () -> Unit
) {
    Surface {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            AppTopBar(title = "Home")
            AppCard {
                Column(
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "Halo!",
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Text(
                        text = "Ini contoh HomeScreen dengan Material 3 dan custom theme.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            AppButton(
                text = "Profile",
                onClick = onNavigateProfile,
                modifier = Modifier.fillMaxWidth()
            )
            AppButton(
                text = "Settings",
                onClick = onNavigateSettings,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
