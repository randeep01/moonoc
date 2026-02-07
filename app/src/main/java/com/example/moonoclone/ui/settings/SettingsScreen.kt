package com.example.moonoclone.ui.settings

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Download
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun SettingsScreen(
    onManageCategoriesClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {
         Text("Settings", style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Bold)
         Spacer(modifier = Modifier.height(24.dp))

         androidx.compose.material3.ListItem(
             headlineContent = { Text("Manage Categories") },
             leadingContent = { Icon(Icons.Default.Category, contentDescription = null) },
             modifier = Modifier.clickable { onManageCategoriesClick() }
         )
         androidx.compose.material3.HorizontalDivider()
         
         androidx.compose.material3.ListItem(
             headlineContent = { Text("Export Data (CSV)") },
             leadingContent = { Icon(Icons.Default.Download, contentDescription = null) },
             modifier = Modifier.clickable { /* TODO: Implement Export */ }
         )
         androidx.compose.material3.HorizontalDivider()
    }
}
