package com.monakaken.clonetubevideoservice.controller

import com.monakaken.clonetubevideoservice.service.VideoService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping

@Controller
@RequestMapping("/api/v1/videos")
class VideoController(private val videoService: VideoService) {
    @GetMapping
    suspend fun getVideo(): ResponseEntity<String>{
        val videos = videoService.getAllVideo();
        return ResponseEntity<String>(videos, HttpStatus.OK);
    }
}