package com.aait.coreui.ui

import android.Manifest
import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.core.net.toUri
import com.aait.coreui.R
import com.aait.coreui.base.BaseActivity
import com.google.firebase.ktx.Firebase
import com.google.firebase.remoteconfig.ktx.remoteConfig
import com.google.firebase.remoteconfig.ktx.remoteConfigSettings
import dagger.hilt.android.AndroidEntryPoint
import kotlin.system.exitProcess

@AndroidEntryPoint
class MainActivity : BaseActivity() {

    private val remoteConfig = Firebase.remoteConfig

    private val configSettings = remoteConfigSettings {
        minimumFetchIntervalInSeconds = 5
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)



        checkAndRequestPermission()
    }

    override fun onResume() {
        super.onResume()
        remoteConfig.setConfigSettingsAsync(configSettings)
        remoteConfig.setDefaultsAsync(
            mapOf(
                "force_close" to false,
                "force_close_message" to getString(R.string.please_update_the_app_to_continue),
                "new_version" to "1"
            )
        )

        remoteConfig.fetchAndActivate()
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val shouldClose = remoteConfig.getBoolean("force_close")
                    val message = remoteConfig.getString("force_close_message")
                    val currentVersion = "1"
                    val newVersion = remoteConfig.getString("new_version")

                    if (shouldClose) {
                        showForceCloseDialog(context = this, message = message)
                    }

                    if (currentVersion.toInt() < newVersion.toInt()) {
                        showForceCloseDialog(context = this, message = message)
                    }
                }
            }
    }

    private fun showForceCloseDialog(context: Context, message: String) {
        AlertDialog.Builder(context)
            .setTitle(getString(R.string.warning))
            .setMessage(message)
            .setCancelable(false)
            .setPositiveButton(getString(R.string.update)) { _, _ ->
                openAppInGooglePlay()
            }
            .show()
    }

    private val requestMultiplePermissions =
        registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { permissions ->
            if (!permissions.all { it.value }) checkAndRequestPermission()
        }

    private fun checkAndRequestPermission() {
        val permissionsToRequest = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            arrayOf(Manifest.permission.POST_NOTIFICATIONS)
        } else {
            arrayOf()
        }

        val isAllPermissionsGranted = permissionsToRequest.all { permissions ->
            ContextCompat.checkSelfPermission(
                applicationContext,
                permissions
            ) == PackageManager.PERMISSION_GRANTED
        }
        if (!isAllPermissionsGranted) requestMultiplePermissions.launch(permissionsToRequest)
    }

    fun openAppInGooglePlay() {
        try {
            startActivity(
                Intent(Intent.ACTION_VIEW, "market://details?id=app.mawared.alhayat".toUri())
            )
        } catch (e: android.content.ActivityNotFoundException) {
            startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    "https://play.google.com/store/apps/details?id=app.mawared.alhayat".toUri()
                )
            )
        }
    }

}
