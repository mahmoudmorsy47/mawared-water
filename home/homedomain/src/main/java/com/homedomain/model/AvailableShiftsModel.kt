package com.homedomain.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AvailableShiftsModel(
    @SerialName("code")
    val code: Int? = null,
    @SerialName("data")
    val `data`: List<TimesModel>? = null,
    @SerialName("message")
    val message: String? = null,
    @SerialName("success")
    val success: Boolean? = null
) {
    @Serializable
    data class TimesModel(
        @SerialName("id")
        val id: Int? = null,
        @SerialName("is_available")
        val isAvailable: String? = null,
        @SerialName("name")
        val name: String? = null,
        var isSelected: Boolean = false
    )
}