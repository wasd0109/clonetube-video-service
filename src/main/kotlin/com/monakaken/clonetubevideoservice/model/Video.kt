package com.monakaken.clonetubevideoservice.model

import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbPartitionKey
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbSortKey
import java.time.Instant

@DynamoDbBean
data class Video(
    @get:DynamoDbPartitionKey
    var pk: String = "",

    @get:DynamoDbSortKey
    var sk: String = "",

    val videoId: String = "",
    val userId: String = "",
    val title: String = "",
    val description: String = "",
    val thumbnailUrl: String = "",
    val duration: Long = 0,
    val viewCount: Long = 0,
    val likeCount: Long = 0,
    val dislikeCount: Long = 0,
    val commentCount: Long = 0,
    val uploadedAt: Instant = Instant.now(),
    val videoUrl: String = "",
)   {
    companion object {
        fun create(videoId: String) = Video().apply {
            pk = "VIDEO#$videoId"
            sk = "METADATA"
        }
    }
}