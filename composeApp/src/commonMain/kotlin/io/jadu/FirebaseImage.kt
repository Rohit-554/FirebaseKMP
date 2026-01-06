package io.jadu

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import coil3.compose.LocalPlatformContext
import coil3.request.ImageRequest
import coil3.request.crossfade
import io.jadu.repository.MediaRepository

@Composable
fun MediaGalleryScreen(
    onBack: () -> Unit = {}
) {
    var showImage by remember { mutableStateOf(false) }
    var showVideo by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF1a1a2e),
                        Color(0xFF16213e),
                        Color(0xFF0f3460)
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Title Section
            Text(
                text = "Media Gallery",
                style = MaterialTheme.typography.headlineLarge,
                color = Color.White,
                modifier = Modifier.padding(top = 32.dp, bottom = 24.dp)
            )

            // Media Display Area
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                contentAlignment = Alignment.Center
            ) {
                when {
                    showImage -> FirebaseImage("images/1691904211747.jpg")
                    showVideo -> FirebaseVideo("images/test.mp4")
                    else -> {
                        Text(
                            text = "Select an option below",
                            style = MaterialTheme.typography.bodyLarge,
                            color = Color.White.copy(alpha = 0.6f)
                        )
                    }
                }
            }

            // Glass Effect Buttons Section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Show Image Button
                GlassButton(
                    text = "Show Image",
                    icon = Icons.Filled.Image,
                    onClick = {
                        showImage = true
                        showVideo = false
                    },
                    isSelected = showImage
                )

                // Show Video Button
                GlassButton(
                    text = "Show Video",
                    icon = Icons.Filled.VideoLibrary,
                    onClick = {
                        showVideo = true
                        showImage = false
                    },
                    isSelected = showVideo
                )
            }

            // Back Button
            GlassButton(
                text = "Go Back",
                icon = Icons.AutoMirrored.Filled.ArrowBack,
                onClick = onBack,
                isPrimary = false,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }
    }
}

@Composable
fun GlassButton(
    text: String,
    icon: ImageVector,
    onClick: () -> Unit,
    isSelected: Boolean = false,
    isPrimary: Boolean = true,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(64.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = when {
                isSelected -> Color(0xFF00d4ff).copy(alpha = 0.3f)
                isPrimary -> Color.White.copy(alpha = 0.15f)
                else -> Color.White.copy(alpha = 0.1f)
            }
        ),
        shape = RoundedCornerShape(16.dp),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 0.dp,
            pressedElevation = 0.dp
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.1f),
                            Color.White.copy(alpha = 0.05f)
                        )
                    ),
                    shape = RoundedCornerShape(16.dp)
                )
                .padding(horizontal = 16.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = text,
                    tint = if (isSelected) Color(0xFF00d4ff) else Color.White,
                    modifier = Modifier.size(28.dp)
                )
                Text(
                    text = text,
                    color = if (isSelected) Color(0xFF00d4ff) else Color.White,
                    fontSize = 18.sp,
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}

@Composable
fun FirebaseImage(storagePath: String) {
    var imageUrl by remember { mutableStateOf<String?>(null) }
    var isLoading by remember { mutableStateOf(true) }

    // Fetch the URL when the component loads
    LaunchedEffect(storagePath) {
        isLoading = true
        imageUrl = MediaRepository().getMediaUrl(storagePath)
        isLoading = false
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(max = 400.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(
                Color.White.copy(alpha = 0.1f)
            ),
        contentAlignment = Alignment.Center
    ) {
        when {
            isLoading -> {
                CircularProgressIndicator(
                    color = Color(0xFF00d4ff),
                    modifier = Modifier.size(48.dp)
                )
            }
            imageUrl != null -> {
                AsyncImage(
                    model = ImageRequest.Builder(LocalPlatformContext.current)
                        .data(imageUrl)
                        .crossfade(true)
                        .build(),
                    contentDescription = "Firebase Image",
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                )
            }
            else -> {
                Text(
                    "Failed to load image",
                    color = Color.White.copy(alpha = 0.6f),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}
