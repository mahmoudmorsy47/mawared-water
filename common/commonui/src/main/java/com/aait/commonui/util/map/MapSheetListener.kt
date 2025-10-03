package com.aait.commonui.util.map

import com.google.android.gms.maps.model.LatLng

interface MapSheetListener {
    fun onLocationPicked(latLng: LatLng, mapDesc: String?)
}