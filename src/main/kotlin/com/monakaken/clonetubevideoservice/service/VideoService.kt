package com.monakaken.clonetubevideoservice.service

import com.monakaken.clonetubevideoservice.model.Video
import com.monakaken.clonetubevideoservice.repository.VideoRepository
import org.springframework.stereotype.Service

@Service
class VideoService(private val videoRepository: VideoRepository) {
    suspend fun getAllVideo(): String{
        return videoRepository.getAllVideos();
    }
}