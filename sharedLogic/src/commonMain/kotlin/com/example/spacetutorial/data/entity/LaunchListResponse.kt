package com.example.spacetutorial.data.entity

import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.time.Instant

/**
 * 打ち上げ情報の一覧
 */
@Serializable
data class LaunchListResponse(
    @SerialName("results")
    val results: List<RocketLaunch>,
)

/**
 * ロケット打ち上げ情報
 */
@Serializable
data class RocketLaunch(
    @SerialName("id")
    val id: String,
    @SerialName("name")
    val missionName: String,
    @SerialName("net")
    val launchDateUTC: String,
    @SerialName(value = "image")
    val image: Image,
    @SerialName(value = "status")
    val status: LaunchStatus,
) {
    var launchYear = Instant.parse(launchDateUTC).toLocalDateTime(TimeZone.UTC).year
}

/**
 * 打ち上げに関連する画像
 */
@Serializable
data class Image(
    @SerialName("thumbnail_url")
    val small: String,
    @SerialName("image_url")
    val large: String,
)

/**
 * 打ち上げの結果
 */
@Serializable
data class LaunchStatus(
    @SerialName("id")
    val id: Int,
    @SerialName("name")
    val name: String,
    @SerialName(value = "description")
    val description: String
)