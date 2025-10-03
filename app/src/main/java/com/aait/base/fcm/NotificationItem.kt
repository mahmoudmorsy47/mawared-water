package com.aait.base.fcm

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NotificationItem(
    @SerialName("body_ar") val messageAr: String? = "",
    @SerialName("body_en") val messageEn: String? = "",
    @SerialName("title") val title: String? = "",
    @SerialName("type") val type: String? = "",
)
