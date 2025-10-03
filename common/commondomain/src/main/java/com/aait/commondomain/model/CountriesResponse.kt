package com.aait.commondomain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CountriesResponse(
    val countries: List<Countries>
)

@Serializable
data class Countries(
    val id: Int,
    val name: String,
    @SerialName("key") val key: String,
    @SerialName("calling_code") val callingCode: String?,
    val flag: String?,
)
