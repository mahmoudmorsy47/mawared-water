package com.homedomain.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AddToCartModel(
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
        @SerialName("cart_id")
        val cartId: Int? = null,
        @SerialName("device_id")
        val deviceId: String? = null,
        @SerialName("img")
        val img: String? = null,
        @SerialName("isRegistered")
        val isRegistered: Boolean? = null,
        @SerialName("items_count")
        val itemsCount: Int? = null,
        @SerialName("items_sum_final_prices")
        val itemsSumFinalPrices: Double? = null,
        @SerialName("items_sum_prices")
        val itemsSumPrices: Double? = null,
        @SerialName("total_vat")
        val totalVat: Double? = null
    )
}