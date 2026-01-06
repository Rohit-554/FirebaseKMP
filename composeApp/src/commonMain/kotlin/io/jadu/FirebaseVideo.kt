package io.jadu

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import chaintech.videoplayer.host.MediaPlayerHost
import chaintech.videoplayer.model.PlayerSpeed
import chaintech.videoplayer.model.ScreenResize
import chaintech.videoplayer.ui.video.VideoPlayerComposable
import io.jadu.repository.MediaRepository

@Composable
fun FirebaseVideo(storagePath: String) {
    var videoUrl by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(storagePath) {
        videoUrl = MediaRepository().getMediaUrl(storagePath)
    }

    val videoPlayerHost = MediaPlayerHost(
        mediaUrl = videoUrl?:"",
        autoPlay = true,
        isMuted = false,
        initialSpeed = PlayerSpeed.X1,
        initialVideoFitMode = ScreenResize.FILL,
        isLooping = false,
        startTimeInSeconds = 10f,
        isFullScreen = false
    )

    if (videoUrl != null) {
        VideoPlayerComposable(
            modifier = Modifier.fillMaxSize(),
            playerHost = videoPlayerHost
        )
    }
}