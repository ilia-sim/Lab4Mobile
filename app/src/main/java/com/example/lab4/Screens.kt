package com.example.lab4

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun PlaceDetailScreen(place: Place?, onBack: () -> Unit) {
    if (place == null) return

    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        IconButton(onClick = onBack) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.back_button))
        }

        Image(
            modifier = Modifier.fillMaxWidth().height(250.dp),
            painter = painterResource(place.imageRes),
            contentDescription = stringResource(place.nameRes)
        )

//        Box(modifier = Modifier.fillMaxWidth().height(250.dp).background(Color.LightGray)) {
//            Text("Фото: ${place.name}", modifier = Modifier.align(Alignment.Center))
//        }

        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = stringResource(place.nameRes), style = MaterialTheme.typography.headlineMedium)
            Text(text = stringResource(place.addressRes), style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))
            Text(text = stringResource(place.descriptionRes), style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Composable
fun AboutScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Default.Info,
            contentDescription = null,
            modifier = Modifier.size(80.dp),
            tint = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = stringResource(R.string.title_str),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = stringResource(R.string.app_ver),
            style = MaterialTheme.typography.bodySmall,
            color = Color.Gray
        )
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = stringResource(R.string.app_desc),
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun SettingsScreen() {
    var isDarkTheme by remember { mutableStateOf(false) }
    var notificationsEnabled by remember { mutableStateOf(true) }

    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            text = stringResource(R.string.settings_title),
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(16.dp)
        )

        ListItem(
            headlineContent = { Text(stringResource(R.string.theme_switcher_title)) },
            supportingContent = { Text(stringResource(R.string.theme_switcher_desc)) },
            leadingContent = { Icon(Icons.Default.Warning, contentDescription = null) },
            trailingContent = {
                Switch(checked = isDarkTheme, onCheckedChange = { isDarkTheme = it })
            }
        )

        ListItem(
            headlineContent = { Text(stringResource(R.string.notification_toggle_title)) },
            supportingContent = { Text(stringResource(R.string.notification_toggle_desc)) },
            leadingContent = { Icon(Icons.Default.Notifications, contentDescription = null) },
            trailingContent = {
                Switch(checked = notificationsEnabled, onCheckedChange = { notificationsEnabled = it })
            }
        )

        HorizontalDivider()
    }
}

@Composable
fun RecommendationScreen(
    categoryRoute: String,
    allPlaces: List<Place>,
    onPlaceClick: (Int) -> Unit
) {
    val filteredPlaces = allPlaces.filter { it.category == categoryRoute }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(filteredPlaces) { place ->
            PlaceCard(place = place, onClick = { onPlaceClick(place.id) })
        }
    }
}