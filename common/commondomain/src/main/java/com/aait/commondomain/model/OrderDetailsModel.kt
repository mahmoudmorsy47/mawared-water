package com.aait.commondomain.model

import java.io.Serializable

data class ChosenLocation(
    var lat: String = "31.3", var lng: String = "31.2", var address: String = ""
)

data class OrderDetailsModel(
    val actual_time: Double? = 0.0,
    val id: Int? = 0,
    var status: String? = "",
    val start_location: String? = "",
    val arrive_location: String? = "",
    val current_create_location: String? = "",
    val trip_date: String? = "",
    val pay_type: String? = "",
    val price: Double? = 0.0,
    val distance: Double? = 0.0,
    val driver_amount: Double? = 0.0,
    val app_amount: Double? = 0.0,
    val wallet_amount: Double? = 0.0,
    val amount_added_in_client_wallet: Double? = 0.0,
    val cache: Double? = 0.0,
    val is_paid_by_wallet: Boolean? = false,
    val is_reported: Boolean? = false,
    val has_coupon: Boolean? = false,
    val coupon_data: CouponDetailsModel? = null,
    val car_package: CarPackageModel?,
    val car_data: CarData?,
    val client_data: ClientTinyModel?,
    val order_id: Int?,
    val rate: Float? = 0.0f,
    val expected_price: Double?,
    val expected_time: Double? = 0.0,
    val wait_time: Double?,
    val actual_cache: Double? = 0.0,
    var vat_percentage: String? = "",
    var price_per_minute: Double? = 0.0,
    var total_price_per_minute: Double? = 0.0,
    var vat_amount: Double? = 0.0,
    var administrative_fee: Double? = 0.0,
    var price_without_discount: Double? = 0.0,
    val expected_route: List<ExpectedRouteModel>?,
) : Serializable

data class ExpectedRouteModel(
    val lat: Double?,
    val lng: Double?,
) : Serializable

data class CouponDetailsModel(var id: Int, var code: String, var amount: Double)

data class CarPackageModel(
    var id: Int = 0,
    var name: String = "",
    var image: String = "",
    var fine_cancel_trip_after_time: Double = 0.0,
    var fine_cancel_trip: Double = 0.0,
    var minimum_trip_price: Double = 0.0,
    var price_kilometer_after_minimum: Double = 0.0,
    var expected_price: String = "",
    var minimum_mileage_price: Double = 0.0,
    var is_selected: Boolean? = null,
    var subscribed: Boolean? = false
) {
    var isSelected: Boolean = false
}


data class CarData(
    val brand: Brand,
    val color: String,
    val id: Int,
    val model: Model,
    val plate_number: String
) : Serializable


data class Brand(
    val id: Int,
    val name: String
) : Serializable


data class ClientTinyModel(
    val fullname: String,
    val id: Int,
    val mobile: String,
    val profile_image: String,
    val rate: Double? = 0.0
)

data class Model(
    val id: Int,
    val name: String
) : Serializable
