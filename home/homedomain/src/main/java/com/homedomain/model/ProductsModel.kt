package com.homedomain.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ProductsModel(
    @SerialName("message")
    val message: String? = null,
    @SerialName("products")
    val products: List<Product>? = null,
    @SerialName("status")
    val status: Int? = null,
    @SerialName("success")
    val success: Boolean? = null
) {
    @Serializable
    data class Product(
        @SerialName("available")
        val available: Boolean? = null,
        @SerialName("city_id")
        val cityId: Int? = null,
        @SerialName("description")
        val description: String? = null,
        @SerialName("description_en")
        val descriptionEn: String? = null,
        @SerialName("final_price")
        val finalPrice: Double? = null,
        @SerialName("has_offer")
        val hasOffer: Boolean? = null,
        @SerialName("has_offer_product")
        val hasOfferProduct: Boolean? = null,
        @SerialName("id")
        val id: Int? = null,
        @SerialName("img")
        val img: String? = null,
        @SerialName("in_cart_quantity")
        val inCartQuantity: Int? = null,
        @SerialName("offer_discount_percent")
        val offerDiscountPercent: Double? = null,
        @SerialName("offer_discount_value")
        val offerDiscountValue: Double? = null,
        @SerialName("offer_expiry_date")
        val offerExpiryDate: String? = null,
        @SerialName("offer_get")
        val offerGet: Int? = null,
        @SerialName("offer_product")
        val offerProduct: OfferProduct? = null,
        @SerialName("offer_take")
        val offerTake: Int? = null,
        @SerialName("offer_type")
        val offerType: Boolean? = null,
        @SerialName("old_price")
        val oldPrice: Int? = null,
        @SerialName("price")
        val price: Double? = null,
        @SerialName("quantity")
        val quantity: Long? = null,
        @SerialName("sku")
        val sku: String? = null,
        @SerialName("sub_products")
        val subProducts: List<String>? = null,
        @SerialName("title")
        val title: String? = null,
        @SerialName("title_en")
        val titleEn: String? = null,
        @SerialName("type")
        val type: String? = null,
        @SerialName("vat")
        val vat: Int? = null,
        @SerialName("vat_value")
        val vatValue: Double? = null
    ) {
        @Serializable
        class OfferProduct
    }
}