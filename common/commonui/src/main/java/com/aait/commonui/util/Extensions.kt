package com.aait.commonui.util

import android.app.Dialog
import android.content.Context
import android.content.pm.PackageManager
import android.view.LayoutInflater
import android.view.WindowManager
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.TextView
import androidx.activity.result.ActivityResultLauncher
import androidx.core.content.ContextCompat
import androidx.core.text.TextUtilsCompat
import androidx.core.view.ViewCompat
import androidx.fragment.app.Fragment
import com.aait.commonui.R
import com.aait.commonui.databinding.DialogPreviewImageBinding
import com.aait.coreui.util.loadImageFromUrl
import com.google.android.material.bottomsheet.BottomSheetDialog
import java.util.Locale

fun Context.getLayoutInflater() =
    getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater

fun ActivityResultLauncher<String>.checkAndRequestPermission(
    context: Context,
    permission: String,
    onGranted: () -> Unit
) {
    val isPermissionGranted =
        ContextCompat.checkSelfPermission(context, permission) == PackageManager.PERMISSION_GRANTED
    if (isPermissionGranted) onGranted()
    else this.launch(permission)
}

fun Context.showPreviewImageDialog(image: String) {
    val dialog = Dialog(this)
    val binding = DialogPreviewImageBinding.inflate(this.getLayoutInflater())
    dialog.setContentView(binding.root)

    val layoutParams = WindowManager.LayoutParams()
    layoutParams.copyFrom(dialog.window?.attributes)
    layoutParams.width = WindowManager.LayoutParams.MATCH_PARENT
    layoutParams.height = WindowManager.LayoutParams.MATCH_PARENT
    dialog.window?.attributes = layoutParams

    with(binding) {
        pv.loadImageFromUrl(image)
        ivClose.setOnClickListener { dialog.dismiss() }
    }
    dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
    dialog.show()
}

fun TextView.setPriceWithCurrencyIcon(price: Double) {
    val formattedPrice = String.format(Locale.ENGLISH, "%.2f", price)
    this.text = formattedPrice

    val drawable = ContextCompat.getDrawable(this.context, R.drawable.sar)

    // Resize the drawable
    val desiredSize = 28 // الحجم اللي يناسبك بـ px، ممكن تخليه 24 أو 32 مثلاً
    drawable?.setBounds(0, 0, desiredSize, desiredSize)

    // حط الصورة يمين أو شمال حسب اللغة
    if (TextUtilsCompat.getLayoutDirectionFromLocale(Locale.getDefault()) == ViewCompat.LAYOUT_DIRECTION_RTL) {
        this.setCompoundDrawables(drawable, null, null, null)
    } else {
        this.setCompoundDrawables(null, null, drawable, null)
    }

    this.compoundDrawablePadding = 8
}

fun <T> Fragment.openSelectionBottomSheet(
    items: List<T>, displayText: (T) -> String?, onSelectItem: (Int) -> Unit
) {
    val context: Context = requireContext()
    val bottomSheetDialog = BottomSheetDialog(context, R.style.BottomSheetDialogStyle)

    val view = LayoutInflater.from(context).inflate(R.layout.bottom_sheet_common, null)
    val listView: ListView = view.findViewById(R.id.listView)

    // Setup adapter
    val adapter =
        ArrayAdapter(context, android.R.layout.simple_list_item_1, items.map { displayText(it) })
    listView.adapter = adapter

    // Handle item clicks
    listView.setOnItemClickListener { _, _, position, _ ->
        onSelectItem(position)
        bottomSheetDialog.dismiss()
    }

    bottomSheetDialog.setContentView(view)
    bottomSheetDialog.show()
}
