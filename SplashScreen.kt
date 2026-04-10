package com.example.travelapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SplashScreen() {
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
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "Logo",
            modifier = Modifier.size(140.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Travel Guide 🇮🇳", fontSize = 22.sp)
    }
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
