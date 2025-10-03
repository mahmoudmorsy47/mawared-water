package com.aait.splashdomain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class IntroItem(
    @SerialName("id") val id: Int? = null,
    @SerialName("image") val image: String? = null,
    @SerialName("title") val title: String? = null,
    @SerialName("desc") val desc: String? = null
)
