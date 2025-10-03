package com.homedomain.model

import kotlinx.serialization.Serializable

@Serializable
data class AddressModel(
    var lat: Double? = null,
    var lng: Double? = null,
    var mapDesc: String? = null,
)