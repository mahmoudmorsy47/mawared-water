package com.aait.coreui.util.map

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.util.DisplayMetrics
import android.view.View
import android.view.ViewGroup
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.model.BitmapDescriptor
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.LatLngBounds
import com.google.android.gms.maps.model.MarkerOptions

object MapMarker {

    private const val ZOOM = 13f

    fun GoogleMap.addBaseMarker(
        activity: Activity,
        location: LatLng,
        zoomIn: Boolean = true,
        zoom: Float = ZOOM,
        clear: Boolean = false,
        icon: Int = 0,
        height: Int = activity.resources.getDimension(com.intuit.sdp.R.dimen._35sdp).toInt(),
        width: Int = activity.resources.getDimension(com.intuit.sdp.R.dimen._20sdp).toInt(),
    ): MarkerOptions {
        val markerOptions = MarkerOptions()
        markerOptions.position(location)

        // Animating to the touched position
        if (zoomIn) {
            val cameraPosition = CameraPosition.Builder().target(location).zoom(zoom).build()
            val cameraUpdate = CameraUpdateFactory.newCameraPosition(cameraPosition)
            this.animateCamera(cameraUpdate, 1000, null)
        }

        // Pin icon
        if (icon != 0) markerOptions.icon(activity.getBitmapDescriptor(icon, height, width))

        // Clears the previously touched position
        if (clear) this.clear()

        // Placing a marker on the touched position
        this.addMarker(markerOptions)
        return markerOptions
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    fun Context.getBitmapDescriptor(
        id: Int, height: Int, width: Int
    ): BitmapDescriptor? {
        val vectorDrawable = this.getDrawable(id)
        vectorDrawable?.setBounds(0, 0, width, height)
        val bm = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bm)
        vectorDrawable?.draw(canvas)
        return BitmapDescriptorFactory.fromBitmap(bm)
    }

    /**
     *
     * Opthin for createView
     * {
     * val marker: View =(context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater).inflate(R.layout.layout_pin_marker, null)
     * val txtName = marker.findViewById(R.id.period_txt_) as TextView
     * txtName.text = name
     * }
     *
     **/
    fun GoogleMap.addCustomMarker(
        activity: Activity, lastLocation: LatLng, createView: () -> View
    ) {
        this.addMarker(
            MarkerOptions().position(LatLng(lastLocation.latitude, lastLocation.longitude)).icon(
                BitmapDescriptorFactory.fromBitmap(
                    createCustomMarker(activity, createView)
                )
            )
        )
    }

    private fun createCustomMarker(activity: Activity, createView: () -> View): Bitmap {
        val marker: View = createView()
        val displayMetrics = DisplayMetrics()

        activity.windowManager.defaultDisplay.getMetrics(displayMetrics)
        marker.layoutParams = ViewGroup.LayoutParams(52, ViewGroup.LayoutParams.WRAP_CONTENT)
        marker.measure(displayMetrics.widthPixels, displayMetrics.heightPixels)
        marker.layout(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels)
        marker.buildDrawingCache()
        val bitmap = Bitmap.createBitmap(
            marker.measuredWidth, marker.measuredHeight, Bitmap.Config.ARGB_8888
        )
        val canvas = Canvas(bitmap)
        marker.draw(canvas)
        return bitmap
    }

    fun GoogleMap.moveToLocation(
        location: LatLng,
    ) {
        val cameraPosition = CameraPosition.Builder().target(location).zoom(ZOOM).build()
        this.animateCamera(CameraUpdateFactory.newCameraPosition(cameraPosition))
    }

    fun GoogleMap.mapBoundsZoom(locations: MutableList<LatLng>) {
        val builder = LatLngBounds.Builder()
        for (marker in locations) {
            builder.include(marker)
        }
        val bounds = builder.build()
        val padding = 150 // offset from edges of the map in pixels

        val boundsZoom = CameraUpdateFactory.newLatLngBounds(bounds, padding)
        this.animateCamera(boundsZoom)
    }
}