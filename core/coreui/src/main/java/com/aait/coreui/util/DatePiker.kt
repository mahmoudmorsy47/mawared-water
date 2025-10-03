package com.aait.coreui.util

import android.util.Log
import androidx.fragment.app.Fragment
import com.aait.coreui.R
import com.google.android.material.datepicker.CalendarConstraints
import com.google.android.material.datepicker.DateValidatorPointBackward
import com.google.android.material.datepicker.DateValidatorPointForward
import com.google.android.material.datepicker.MaterialDatePicker
import com.google.android.material.datepicker.MaterialDatePicker.INPUT_MODE_CALENDAR
import com.google.android.material.timepicker.MaterialTimePicker
import com.google.android.material.timepicker.MaterialTimePicker.INPUT_MODE_CLOCK
import com.google.android.material.timepicker.TimeFormat


fun Fragment.pickTime(onItemClick: ((String, String) -> Unit)) {
    val picker = MaterialTimePicker.Builder()
        .setTimeFormat(TimeFormat.CLOCK_24H)
        .setInputMode(INPUT_MODE_CLOCK)
        .build()
    picker.addOnPositiveButtonClickListener {
        val newHour = picker.hour
        val newMinute = picker.minute

        onItemClick.invoke(newHour.toString(), newMinute.toString())
    }




    picker.show(parentFragmentManager, "startTime")
}


fun Fragment.pickDate(onItemClick: ((String) -> Unit)) {
    val constraintsBuilderRange = CalendarConstraints.Builder()
        .setValidator(DateValidatorPointForward.now())

    val picker =
        MaterialDatePicker.Builder.datePicker()
            .setCalendarConstraints(constraintsBuilderRange.build()).build()

    picker.addOnPositiveButtonClickListener {
        val dateItemsList = picker.headerText.split(" ")
        Log.i("sdmsdlsmdlmsd", "pickDate: " + dateItemsList[1].lowercase())
        val month =
            convertStringMonthToNo(
                dateItemsList[1].lowercase()
                    .replace("،", "")
                    .replace(",", "")
            )
        val day = dateItemsList[1].replace(",", "")
        onItemClick.invoke(
            "${convertToEn(dateItemsList[2])}-${convertToEn(month)}-${convertToEn(dateItemsList[0])}"
        )
    }

    picker.show(parentFragmentManager, "startTime")
}

fun convertStringMonthToNo(month: String): String {
    when (month) {
        "يناير", "january", "jan" -> {
            return "01"
        }

        "فبراير", "february", "feb" -> {
            return "02"

        }

        "مارس", "march", "mar" -> {
            return "03"

        }

        "أبريل", "april", "apr" -> {
            return "04"

        }

        "مايو", "may" -> {
            return "05"

        }

        "يونيو", "june", "jun" -> {
            return "06"

        }

        "يوليو", "july", "jul" -> {
            return "07"

        }

        "أغسطس", "august", "aug" -> {
            return "08"

        }

        "سبتمبر", "september", "sep" -> {
            return "09"

        }

        "أكتوبر", "october", "oct" -> {
            return "10"

        }

        "نوفمبر", "november", "nov" -> {
            return "11"

        }

        "ديسمبر", "december", "dec" -> {
            return "12"
        }
    }
    return "00"
}


fun convertToEn(value: String): String {
    return (value + "")
        .replace("١".toRegex(), "1").replace("٢".toRegex(), "2")
        .replace("٣".toRegex(), "3").replace("٤".toRegex(), "4")
        .replace("٥".toRegex(), "5").replace("٦".toRegex(), "6")
        .replace("٧".toRegex(), "7").replace("٨".toRegex(), "8")
        .replace("٩".toRegex(), "9").replace("٠".toRegex(), "0")
}