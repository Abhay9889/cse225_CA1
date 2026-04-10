package com.example.travelapp

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ListScreen() {

    val places = listOf(
        "Jaipur 🏰",
        "Delhi 🇮🇳",
        "Goa 🏖️",
        "Manali ⛰️",
        "Udaipur 🌊",
        "Agra 🕌",
        "Varanasi 🔥",
        "Rishikesh 🧘",
        "Kerala 🌴",
        "Ladakh ❄️"
    )

    Column(modifier = Modifier.fillMaxSize()) {

        Text(
            text = "Top Destinations",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(16.dp)
        )

        LazyColumn {
            items(places) { place ->
                PlaceItem(place)
            }
        }
    }
}
@Composable
fun PlaceItem(name: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Text(
            text = name,
            modifier = Modifier.padding(16.dp)
        )
    }
}
