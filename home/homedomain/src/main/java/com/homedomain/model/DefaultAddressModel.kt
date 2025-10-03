package com.homedomain.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DefaultAddressModel(
    @SerialName("code")
    val code: Int? = null,
    @SerialName("data")
    val `data`: Data? = null,
    @SerialName("message")
    val message: String? = null,
    @SerialName("success")
    val success: Boolean? = null
) {
    @Serializable
    data class Data(
        @SerialName("address")
        val address: String? = null,
        @SerialName("city_id")
        val cityId: Int? = null,
        @SerialName("id")
        val id: Int? = null,
        @SerialName("lat")
        val lat: String? = null,
        @SerialName("lng")
        val lng: String? = null,
        @SerialName("mobile")
        val mobile: String? = null,
        @SerialName("neighborhood")
        val neighborhood: String? = null,
        @SerialName("set_default")
        val setDefault: Int? = null,
        @SerialName("title")
        val title: String? = null,
        @SerialName("type")
        val type: String? = null,
        @SerialName("username")
        val username: String? = null
    )
}