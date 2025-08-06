package com.monakaken.clonetubevideoservice.model

import java.time.Instant

data class VideoMetadata(
    val originalFilename: String,
    val fileSize: Long,
    val mimeType: String,
    val resolutionH: Int,
    val resolutionW: Int,
    val aspectRatio: String,
    val frameRate: Double,
    val bitrate: Long,
    val codec: String,
    val originalVideoUrl: String,
    val createdAt: Instant = Instant.now(),
    val updatedAt: Instant = Instant.now()
)