package com.aait.coreui.util

import android.view.View
import androidx.core.view.isVisible


fun View.toVisible() {
    if (!isVisible) {
        visibility = View.VISIBLE
        scaleX = 0f
        scaleY = 0f
        animate().scaleX(1f).scaleY(1f).setDuration(500).start()
    }
}

fun View.toGone() {
    if (isVisible) {
        scaleX = 1f
        scaleY = 1f
        animate().scaleX(0f).scaleY(0f).setDuration(500)
            .withEndAction { visibility = View.GONE }.start()
    }

}

fun View.toInVisible() {
    if (isVisible) {
        scaleX = 1f
        scaleY = 1f
        animate().scaleX(0f).scaleY(0f).setDuration(500)
            .withEndAction { visibility = View.INVISIBLE }.start()
    }
}

fun View.setVisibility(b: Boolean?) {
    isVisible = b ?: false
}