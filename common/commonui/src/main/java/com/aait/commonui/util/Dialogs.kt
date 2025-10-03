package com.aait.commonui.util

import android.content.Context
import androidx.fragment.app.Fragment
import com.aait.commonui.R
import com.google.android.material.dialog.MaterialAlertDialogBuilder

object Dialogs {


    fun Fragment.openSelectionDialog(
        items: List<String>, onSelectItem: (Int) -> Unit
    ) {
        MaterialAlertDialogBuilder(requireContext()).setTitle(getString(R.string.choose))
            .setItems(items.map { it }.toTypedArray()) { _, which ->
                onSelectItem(which)
            }.show()
    }

    fun <T> Fragment.openSelectionDialog(
        items: List<T>, displayText: (T) -> String?, onSelectItem: (Int) -> Unit
    ) {
        MaterialAlertDialogBuilder(requireContext()).setTitle(getString(R.string.choose))
            .setItems(items.map { displayText(it) }.toTypedArray()) { _, which ->
                onSelectItem(which)
            }.show()
    }

    fun <T> Context.openSelectionDialog(
        items: List<T>, displayText: (T) -> String,  // Lambda to extract display text for each item
        onSelectItem: (Int) -> Unit
    ) {
        MaterialAlertDialogBuilder(this).setTitle(getString(R.string.choose))
            .setItems(items.map { displayText(it) }.toTypedArray()) { _, which ->
                onSelectItem(which)
            }.show()
    }
}