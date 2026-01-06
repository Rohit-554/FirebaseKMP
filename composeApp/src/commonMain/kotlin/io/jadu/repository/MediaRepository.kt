package io.jadu.repository

import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.storage.storage

class MediaRepository {
    private val storage = Firebase.storage

    suspend fun getMediaUrl(path: String): String? {//images/name.jpg
        return try {
            // "path" example: "users/123/profile.jpg" or "videos/demo.mp4"
            val reference = storage.reference(path)
            
            // This returns a publicly accessible (but signed/secure) URL string
            reference.getDownloadUrl()
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}