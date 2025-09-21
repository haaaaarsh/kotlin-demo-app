package com.harshvardhan.kotlindemoapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DetailScreen(id: String) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Detail", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(8.dp))
        Text("Item id: $id")
    }
}
