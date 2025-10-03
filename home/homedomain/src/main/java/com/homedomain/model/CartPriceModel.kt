package com.homedomain.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CartPriceModel(
    @SerialName("code")
    val code: Int? = null,
    @SerialName("data")
    val `data`: PricesDetails? = null,
    @SerialName("message")
    val message: String? = null,
    @SerialName("error_type")
    val errorType: String? = null,
    @SerialName("success")
    val success: Boolean? = null
) {
    @Serializable
    data class PricesDetails(
        @SerialName("deliveryFees")
        val deliveryFees: Double? = null,
        @SerialName("finalPrice")
        val finalPrice: Double? = null,
        @SerialName("offerDiscountValue")
        val offerDiscountValue: Double? = null,
        @SerialName("paid_with_balance")
        val paidWithBalance: Double? = null,
        @SerialName("productsPrice")
        val productsPrice: Double? = null,
        @SerialName("promoCodeDiscount")
        val promoCodeDiscount: Double? = null,
        @SerialName("taxValue")
        val taxValue: Double? = null
    )
}