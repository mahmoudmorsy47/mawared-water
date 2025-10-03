package com.aait.splashdomain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class IntroResponse(
    @SerialName("intros") val intros: List<IntroItem>? = null
)