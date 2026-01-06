package io.jadu

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    MaterialTheme {
        MediaGalleryScreen(
            onBack = {
                // Handle back navigation
                // You can add navigation logic here if needed
                println("Back button clicked")
            }
        )
    }
}