package com.aait.commonui.util.map

import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.aait.commonui.databinding.SheetShowMapBinding
import com.aait.coreui.base.BaseBottomSheetFragment
import com.aait.coreui.util.fetchText
import com.aait.coreui.util.map.GeocoderAddress.getAddressFromLatLng
import com.birjuvachhani.locus.Locus
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.MapsInitializer
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.model.LatLng
import com.google.android.material.bottomsheet.BottomSheetBehavior
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MapSheet(private val listener: MapSheetListener) :
    BaseBottomSheetFragment<SheetShowMapBinding>(SheetShowMapBinding::inflate) {

    private var currentLatLng: LatLng? = null
    private var map: GoogleMap? = null

    override fun onViewCreated() {}

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val callback = OnMapReadyCallback { googleMap ->
            map = googleMap
            googleMap.setOnCameraIdleListener { getAddress(googleMap.cameraPosition.target, false) }
            Locus.getCurrentLocation(requireContext()) {
                currentLatLng = LatLng(it.location?.latitude ?: 0.0, it.location?.longitude ?: 0.0)
                getAddress(currentLatLng)
            }
        }
        initialize(callback, savedInstanceState)
    }

    private fun initialize(callback: OnMapReadyCallback, savedInstanceState: Bundle?) {
        with(binding) {
            mapV.onCreate(savedInstanceState)
            mapV.onResume()
            MapsInitializer.initialize(requireActivity())
            mapV.getMapAsync(callback)
            tvTitle.setOnClickListener { dismiss() }
            ivCurrent.setOnClickListener { currentLatLng?.let { getAddress(it) } }
            btnConfirm.setOnClickListener {
                dismiss()
                map?.cameraPosition?.target?.let {
                    listener.onLocationPicked(
                        latLng = it,
                        mapDesc = tvAddress.fetchText()
                    )
                }
            }
        }

        dialog?.setOnShowListener {
            val bottomSheet =
                dialog?.findViewById<View>(com.google.android.material.R.id.design_bottom_sheet)
            bottomSheet?.layoutParams?.height = ViewGroup.LayoutParams.MATCH_PARENT
            val behavior = bottomSheet?.let { BottomSheetBehavior.from(it) }
            behavior?.state = BottomSheetBehavior.STATE_EXPANDED
            behavior?.isDraggable = false
        }

        dialog?.window?.setBackgroundDrawableResource(android.R.color.transparent)
    }

    private fun getAddress(latLng: LatLng?, moveTo: Boolean = true) {
        if (latLng == null) return
        val ctx = context ?: return
        viewLifecycleOwner.lifecycleScope.launch(Dispatchers.IO) {
            try {
                val address = latLng.getAddressFromLatLng(ctx)
                withContext(Dispatchers.Main) {
                    binding.tvAddress.text = address
                    if (moveTo) map?.moveCamera(CameraUpdateFactory.newLatLngZoom(latLng, 16f))
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    "Unable to fetch address".also { binding.tvAddress.text = it }
                    e.printStackTrace()
                }
            }
        }
    }

    companion object {
        fun Fragment.showMapSheet(listener: MapSheetListener) {
            if (childFragmentManager.findFragmentByTag("map") == null) {
                MapSheet(listener).show(childFragmentManager, "map")
            }
        }
    }
}