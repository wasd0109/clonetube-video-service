package com.monakaken.clonetubevideoservice.repository

import aws.sdk.kotlin.services.dynamodb.DynamoDbClient
import aws.sdk.kotlin.services.dynamodb.model.AttributeValue
import aws.sdk.kotlin.services.dynamodb.model.QueryRequest
import com.monakaken.clonetubevideoservice.model.Video
import org.springframework.stereotype.Repository


@Repository
class VideoRepository {

    // Get by partition key and sort key
    suspend fun getAllVideos(): String {
        val partitionAlias = "#a"
        val partitionKeyName = "VideoId"
        val attrNameAlias = mutableMapOf<String, String>()
        attrNameAlias[partitionAlias] = partitionKeyName

        // Set up mapping of the partition name with the value.
        val attrValues = mutableMapOf<String, AttributeValue>()
        attrValues[":$partitionKeyName"] = AttributeValue.S("abc")

        val request = QueryRequest {
            tableName = "VideoData"
            keyConditionExpression = "$partitionAlias = :$partitionKeyName"
            expressionAttributeNames = attrNameAlias
            expressionAttributeValues = attrValues
        }


        DynamoDbClient { region = "ap-southeast-2" }.use { ddb ->
            val response = ddb.query(request)
            return response.items?.get(0).toString()
        }
    }

}