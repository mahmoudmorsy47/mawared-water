package com.coredomain.entity


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserData(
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
        @SerialName("access_token")
        val accessToken: String? = null,
        @SerialName("new_user")
        val newUser: Boolean? = null,
        @SerialName("user")
        val user: User? = null
    ) {
        @Serializable
        data class User(
            @SerialName("balance")
            val balance: String? = null,
            @SerialName("city_name")
            val cityName: String? = null,
            @SerialName("country_code")
            val countryCode: String? = null,
            @SerialName("email")
            val email: String? = null,
            @SerialName("id")
            val id: Int? = null,
            @SerialName("mobile")
            val mobile: String? = null,
            @SerialName("name")
            val name: String? = null
        )
    }
}