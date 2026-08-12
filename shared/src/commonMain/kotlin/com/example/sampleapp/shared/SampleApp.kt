package com.example.sampleapp.shared

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SampleApp() {
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            Scaffold { contentPadding ->
                SampleContent(contentPadding)
            }
        }
    }
}

@Composable
private fun SampleContent(contentPadding: PaddingValues) {
    var tapCount by remember { mutableIntStateOf(0) }
    val tapGoal = 5

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(contentPadding),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Hello ${platformName()}!")
        Text(text = "Taps: $tapCount")
        Text(text = "Goal: ${minOf(tapCount, tapGoal)}/$tapGoal")
        Row(
            modifier = Modifier.padding(horizontal = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                modifier = Modifier.weight(1f),
                onClick = { tapCount++ }
            ) {
                Text(text = "Tap me")
            }
            OutlinedButton(
                modifier = Modifier.weight(1f),
                enabled = tapCount > 0,
                onClick = { tapCount = 0 }
            ) {
                Text(text = "Reset")
            }
        }
        Button(
            modifier = Modifier.padding(top = 8.dp),
            onClick = { tapCount += tapGoal }
        ) {
            Text(text = "Add $tapGoal")
        }
    }
}

expect fun platformName(): String
