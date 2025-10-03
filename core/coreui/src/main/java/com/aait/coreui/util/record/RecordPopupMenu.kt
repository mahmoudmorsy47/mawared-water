package com.aait.coreui.util.record

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.media.MediaRecorder
import android.os.CountDownTimer
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.widget.PopupWindow
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.aait.coreui.R
import com.aait.coreui.databinding.PopupRecordBinding
import java.io.File
import java.io.IOException
import java.util.Locale

class RecordPopupMenu(
    private val fragment: Fragment,
    private val view: View,
    private val send: (String?, Long) -> Unit?
) : PopupWindow(fragment.requireContext()) {

    private var binding = PopupRecordBinding.inflate(LayoutInflater.from(fragment.requireContext()))

    private var mediaRecorder: MediaRecorder? = null
    private var audioFile: File? = null
    private var elapsedTime: Long = 0
    private var countdownTimer: CountDownTimer? = null

    init {
        setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        animationStyle = R.style.Popup_translate_Animation
        elevation = .5f
        contentView = binding.root
        isOutsideTouchable = true

        with(binding) {
            tvSend.setOnClickListener {
                dismiss()
                send(audioFile?.absolutePath, elapsedTime)
            }
            tvCancel.setOnClickListener { dismiss() }
        }

        setOnDismissListener {
            stopRecording()
            countdownTimer?.cancel()
            countdownTimer = null
        }
    }

    private val requestPermissionLauncher =
        fragment.registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { isGranted: Boolean ->
            if (isGranted) {
                startRecording()
                startCountUpTimer()
            } else {
                Toast.makeText(
                    fragment.requireContext(),
                    fragment.requireContext()
                        .getString(R.string.you_should_enable_record_permission), Toast.LENGTH_SHORT
                ).show()
                dismiss()
            }
        }

    private fun requestRecordPermission() {
        if (ContextCompat.checkSelfPermission(
                fragment.requireContext(),
                Manifest.permission.RECORD_AUDIO
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            requestPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
        } else {
            startRecording()
            startCountUpTimer()
        }
    }

    fun show() {
        requestRecordPermission()
        //
        showAtLocation(view, Gravity.TOP, 0, view.top - 100)
    }

    private fun startCountUpTimer() {
        elapsedTime = 0
        countdownTimer?.cancel()
        countdownTimer = null
        countdownTimer = object : CountDownTimer(Long.MAX_VALUE, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                elapsedTime += 1000
                val minutes = (elapsedTime / 60000) % 60
                val seconds = (elapsedTime / 1000) % 60
                binding.tvTimer.text = String.format(Locale.ENGLISH, "%02d:%02d", minutes, seconds)
            }

            override fun onFinish() {}
        }
        countdownTimer?.start()
    }

    private fun setupMediaRecorder() {
        try {
            audioFile = File.createTempFile("audio", ".m4a", fragment.requireContext().cacheDir)
            mediaRecorder = MediaRecorder().apply {
                setAudioSource(MediaRecorder.AudioSource.MIC)
                setOutputFormat(MediaRecorder.OutputFormat.THREE_GPP)
                setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
                setOutputFile(audioFile?.absolutePath)
            }
        } catch (e: IOException) {
            e.printStackTrace()
        }
    }

    private fun startRecording() {
        setupMediaRecorder()
        mediaRecorder?.apply {
            try {
                prepare()
                start()
            } catch (e: IllegalStateException) {
                e.printStackTrace()
            } catch (e: IOException) {
                e.printStackTrace()
            }
        }
    }

    private fun stopRecording() {
        mediaRecorder?.apply {
            try {
                stop()
                release()
            } catch (e: RuntimeException) {
                e.printStackTrace()
            }
        }
        mediaRecorder = null
    }
}