package id.antasari.p7_ui_modern_230104040222.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.antasari.p7_ui_modern_230104040222.ui.components.AppCard
import id.antasari.p7_ui_modern_230104040222.ui.components.AppTopBar

@Composable
fun ProfileScreen(
    onBack: () -> Unit
) {
    Surface {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            AppTopBar(title = "Profile", onBackClick = onBack)

            AppCard {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Judul
                    Text(
                        text = "Data Profile",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.height(4.dp)) // jarak kecil dari judul ke Nama

                    ProfileField(
                        label = "Nama Lengkap",
                        value = "Achmad Fauzil 'Adhim"
                    )

                    ProfileField(
                        label = "Role",
                        value = "Mobile Developer"
                    )
                }
            }
        }
    }
}

// Komponen kecil untuk 1 field profil
@Composable
private fun ProfileField(
    label: String,
    value: String
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge
        )
        Surface(
            shape = MaterialTheme.shapes.small,
            color = MaterialTheme.colorScheme.surfaceVariant
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp)
            )
        }
    }
}
