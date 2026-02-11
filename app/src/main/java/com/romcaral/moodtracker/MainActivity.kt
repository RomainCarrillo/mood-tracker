package com.romcaral.moodtracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp
import com.romcaral.moodtracker.ui.theme.MoodTrackerTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MoodTrackerTheme {
                MoodTrackerApp()
            }
        }
    }
}

@Composable
fun MoodTrackerApp() {
    // State pour Snackbar
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                scope.launch {
                    snackbarHostState.showSnackbar("FAB clicked!")
                }
            }) {
                Text("+")
            }
        }
    ) { paddingValues ->
        // Contenu principal
        Surface(
            modifier = androidx.compose.ui.Modifier.padding(paddingValues),
            color = MaterialTheme.colorScheme.background
        ) {
            Greeting("Welcome to Mood Tracker!")
        }
    }
}

@Composable
fun Greeting(name: String) {
    Text(text = name, style = MaterialTheme.typography.bodyLarge, modifier = androidx.compose.ui.Modifier.padding(16.dp))
}
