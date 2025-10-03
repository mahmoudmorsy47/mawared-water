package com.coredata.util

import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.MultipartBody.Part.Companion.createFormData
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File

object MultiPartUtil {
    fun convertStringToPart(stringToConvert: String): RequestBody {
        return stringToConvert
            .toRequestBody("text/plain".toMediaTypeOrNull())
    }

    fun preparePdfPart(
        partName: String,
        path: String
    ): MultipartBody.Part {
        val file = File(path)
        val requestFile = file.asRequestBody("application/pdf".toMediaTypeOrNull())
        return createFormData(partName, file.name, requestFile)
    }

    fun preparePdfPartList(
        partName: String,
        paths: MutableList<String>
    ): MutableList<MultipartBody.Part> {
        val list = mutableListOf<MultipartBody.Part>()
        paths.forEach { list.add(preparePdfPart(partName, it)) }
        return list
    }

    fun prepareImagePart(
        partName: String,
        path: String
    ): MultipartBody.Part {
        val file = File(path)
        val requestFile = file.asRequestBody("image/png".toMediaTypeOrNull())
        return createFormData(partName, file.name, requestFile)
    }

    fun prepareImagePartList(
        partName: String,
        paths: MutableList<String>
    ): MutableList<MultipartBody.Part> {
        val list = mutableListOf<MultipartBody.Part>()
        paths.forEach { list.add(prepareImagePart(partName, it)) }
        return list
    }

    fun prepareAudioPart(
        partName: String,
        path: String
    ): MultipartBody.Part {
        val file = File(path)
        val requestFile = file
            .asRequestBody("audio/x-m4a".toMediaTypeOrNull())
        return createFormData(partName, file.name, requestFile)
    }
}