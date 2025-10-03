package com.coredomain.entity

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class BaseResponse<T>(
    @SerialName("key") val key: String = "",
    @SerialName("msg") val msg: String = "",
    @SerialName("message") val message: String = "",
    @SerialName("code") val code: String = "",
    @SerialName("success") val success: Boolean = true,
    @SerialName("data") val data: T? = null,
    @SerialName("count_notifications") val countNotifications: String? = "",
    val pagination: Pagination? = null
)

@Serializable
data class ErrorResponse(
    val success: Boolean? = null,
    val code: Int? = null,
    val message: String? = null,
    val data: String? = null
)