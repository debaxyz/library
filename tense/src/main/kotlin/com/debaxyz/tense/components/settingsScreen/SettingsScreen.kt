package com.debaxyz.tense.components.settingsScreen

import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.Composable


import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.height

import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.Switch
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.ExperimentalMaterial3Api

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    onNavigateBack: () -> Unit
) {
    Scaffold(modifier = Modifier.fillMaxWidth().padding(16.dp) .height(80.dp),
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
                navigationIcon = {
                    FilledTonalIconButton(onClick = onNavigateBack,modifier = Modifier.size(35.dp)) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Navigate back",
                            modifier = Modifier.size(17.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(50.dp))  
                }
            )
        }
    ) { innerPadding ->
        SettingsContent(
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Composable
private fun SettingsContent(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        SettingsSection(title = "Account") {
            SettingsItem(title = "Profile", subtitle = "Deba Code")
            SettingsItem(title = "Email", subtitle = "example@gmail.com")
            SettingsItem(title = "Password", subtitle = "Change your password")
        }

        HorizontalDivider()

        SettingsSection(title = "Notifications") {
            var pushEnabled by remember { mutableStateOf(true) }
            var emailEnabled by remember { mutableStateOf(false) }

            SettingsToggleItem(
                title = "Push notifications",
                checked = pushEnabled,
                onCheckedChange = { pushEnabled = it }
            )
            SettingsToggleItem(
                title = "Email notifications",
                checked = emailEnabled,
                onCheckedChange = { emailEnabled = it }
            )
        }

        HorizontalDivider()

        SettingsSection(title = "Appearance") {
            var darkMode by remember { mutableStateOf(false) }

            SettingsToggleItem(
                title = "Dark mode",
                checked = darkMode,
                onCheckedChange = { darkMode = it }
            )
            SettingsItem(title = "Language", subtitle = "English")
        }

        HorizontalDivider()

        SettingsSection(title = "About") {
            SettingsItem(title = "Version", subtitle = "1.0.0")
            SettingsItem(title = "Privacy Policy")
            SettingsItem(title = "Terms of Service")
        }
    }
}

@Composable
private fun SettingsSection(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
        )
        content()
    }
}

@Composable
private fun SettingsItem(
    title: String,
    subtitle: String? = null
) {
    ListItem(
        headlineContent = { Text(title) },
        supportingContent = subtitle?.let { { Text(it) } }
    )
}

@Composable
private fun SettingsToggleItem(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    ListItem(
        headlineContent = { Text(title) },
        trailingContent = {
            Switch(
                checked = checked,
                onCheckedChange = onCheckedChange
            )
        }
    )
}