package com.homedomain.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PaymentMethodsModel(
    @SerialName("code")
    val code: Int? = null,
    @SerialName("data")
    val `data`: List<Payments>? = null,
    @SerialName("message")
    val message: String? = null,
    @SerialName("success")
    val success: Boolean? = null
) {
    @Serializable
    data class Payments(
        @SerialName("gateway")
        val gateway: String? = null,
        @SerialName("icon")
        val icon: String? = null,
        @SerialName("id")
        val id: Int? = null,
        @SerialName("is_online")
        val isOnline: Boolean? = null,
        @SerialName("name")
        val name: String? = null,
        var isSelected: Boolean = false
    )
}