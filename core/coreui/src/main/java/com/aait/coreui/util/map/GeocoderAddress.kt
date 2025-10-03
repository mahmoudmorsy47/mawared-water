package com.aait.coreui.util.map

import android.app.Activity
import android.content.Context
import android.location.Address
import android.location.Geocoder
import android.os.Build
import com.google.android.gms.maps.model.LatLng
import java.io.IOException
import java.util.Locale

object GeocoderAddress {

    fun converterToLatLng(lat: Double, lng: Double): LatLng {
        return LatLng(lat, lng)
    }

    private fun Context.getInstance(): Geocoder {
        return Geocoder(this, Locale.forLanguageTag("en"))
    }

    fun Activity.getFullAddress(
        location: LatLng, listener: (MutableList<Address>) -> Unit
    ): MutableList<Address> {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            getInstance().getFromLocation(
                location.latitude, location.longitude, 1
            ) {
                this.runOnUiThread {
                    listener(it)
                }
            }
            ArrayList()
        } else {
            getInstance().getFromLocation(
                location.latitude, location.longitude, 1
            ) ?: ArrayList()
        }
    }

    fun MutableList<Address>.getLocality(): String {
        return if (this.isNotEmpty()) {
            val address = this[0]
            address.countryName ?: ""
        } else {
            ""
        }
    }

    fun MutableList<Address>.getAddressLine(): String? {
        return if (this.isNotEmpty()) {
            val address = this[0]
            address.getAddressLine(0)
        } else {
            ""
        }
    }

    private fun getGeoCoderAddress(context: Context?, location: LatLng?): List<Address>? {
        if (location != null) {
            val geocoder = context?.let { Geocoder(it, Locale.forLanguageTag("ar")) }
            try {
                return geocoder?.getFromLocation(
                    location.latitude,
                    location.longitude,
                    1
                )
            } catch (_: IOException) {
            }
        }
        return null
    }

    fun LatLng.getAddressFromLatLng(context: Context): String {
        val addresses = getGeoCoderAddress(context, this)
        return if (!addresses.isNullOrEmpty()) {
            val address = addresses[0]
            "${address.locality ?: ""}, ${address.subAdminArea ?: ""}, ${address.adminArea ?: ""}"
        } else {
            ""
        }
    }

    fun MutableList<Address>.getCustomAddress(): String {
        return if (this.isNotEmpty()) {
            val address = this[0]
            val countryName = address.adminArea
            val adminArea = address.locality
            val thoroughfare = getThoroughfare()
            "$countryName - $adminArea - $thoroughfare"
        } else {
            ""
        }
    }

    fun MutableList<Address>.getFeatureName(
    ): String? {
        return try {
            if (this.isNotEmpty()) {
                val address = this[0]
                if (address.locality.isNullOrEmpty()) {
                    address.locality
                } else {
                    address.subAdminArea
                }
            } else {
                ""
            }
        } catch (e: Exception) {
            ""
        }
    }

    fun MutableList<Address>.getThoroughfare(
    ): String? {
        return if (this.isNotEmpty()) {
            val address = this[0]
            if (address.thoroughfare.isNullOrEmpty()) {
                getFeatureName()
            } else {
                address.thoroughfare
            }
        } else {
            ""
        }
    }

    fun MutableList<Address>.getAddress(): Address? {
        return if (this.isNotEmpty()) {
            val address = this[0]
            address
        } else {
            null
        }
    }
}