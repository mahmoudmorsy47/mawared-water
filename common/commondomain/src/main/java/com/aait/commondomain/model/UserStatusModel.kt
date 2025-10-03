package com.aait.commondomain.model

data class UserStatusModel(
    var order_id: String? = "",
    var order_status: String = "",
    var saudi_emergency_number: String = "",
    var minimum_charge_wallet: String = "",
)