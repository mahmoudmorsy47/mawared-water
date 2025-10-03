package com.aait.commonui.util.pickers

import android.content.Context
import android.net.Uri
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.aait.commonui.R
import com.aait.commonui.util.FileUtils
import com.aait.coreui.util.ProgressUtil
import gun0912.tedimagepicker.builder.TedImagePicker
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import me.shouheng.compress.Compress
import me.shouheng.compress.concrete
import java.io.File

suspend fun compressImage(context: Context, file: File): String {
    val newResult = Compress.with(context, file)
        .setQuality(95)
        .concrete {
            withMaxWidth(1536f)
            withMaxHeight(1536f)
            withIgnoreIfSmaller(false)
        }.get(Dispatchers.Main)
    return newResult.path
}

fun Fragment.pickCompressedImage(
    progressUtil: ProgressUtil,
    onSaveFile: suspend (String, Uri) -> (Unit)
) {
    TedImagePicker.with(this.requireContext()).image()
        .start { uri ->
            this.lifecycleScope.launch {
                val file =
                    FileUtils(this@pickCompressedImage.requireContext()).createTmpFileFromUri(uri)
                if (file != null) {
                    progressUtil.showProgress()
                    val compressedFile =
                        compressImage(this@pickCompressedImage.requireContext(), file)
                    progressUtil.hideProgress()
                    onSaveFile(compressedFile, uri)
                }
            }
        }
}

fun Fragment.pickMultiCompressedImages(
    listUris: MutableList<Uri>,
    progressUtil: ProgressUtil,
    onSaveFiles: suspend (MutableList<String>, List<Uri>) -> (Unit)
) {
    TedImagePicker.with(this.requireContext()).image()
        .max(15, this.requireContext().getString(R.string.max_images)).selectedUri(listUris)
        .startMultiImage { list ->
            this.lifecycleScope.launch {
                val listImages = mutableListOf<String>()
                list.forEach {
                    val file =
                        FileUtils(this@pickMultiCompressedImages.requireContext()).createTmpFileFromUri(
                            it
                        )
                    if (file != null) {
                        progressUtil.showProgress()
                        val compressedFile =
                            compressImage(this@pickMultiCompressedImages.requireContext(), file)
                        progressUtil.hideProgress()
                        listImages.add(compressedFile)
                    }
                }
                onSaveFiles(listImages, list)
            }
        }
}