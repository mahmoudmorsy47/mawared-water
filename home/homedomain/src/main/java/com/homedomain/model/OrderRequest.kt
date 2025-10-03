package com.homedomain.model

import kotlinx.serialization.Serializable

@Serializable
data class OrderRequest(
    val username: String?,
    val delivery_date: String?,
    val delivery_start_time: String?,
    val delivery_end_time: String?,
    val payment_method: String?,
    val promo_code: String?,
    val products: List<Product>?,
    val cart_id: Int?,
    val repeat: String?,
    val pay_with_balance: Boolean = false,
    val address: Address?
)

@Serializable
data class Product(
    val id: Int?,
    val quantity: Int?
)

@Serializable
data class Address(
    val delivery_type: String?,
    val mobile: String?,
    val address: String?,
    val lat: String?,
    val lng: String?
)
