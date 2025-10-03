package com.aait.commondomain.util

import java.util.regex.Pattern

object CommonValidation {

    fun String?.isValidPhone(): Boolean {
        return this?.isNotEmpty() == true && this.length >= 9
    }

    fun String?.isValidIdentityId(): Boolean {
        return this?.length in 10..20
    }

    fun String?.isValidName(): Boolean {
        return this?.isNotEmpty() == true && this.length >= 3
    }

    fun String?.isValidText(): Boolean {
        return this?.isNotEmpty() == true && this.length >= 3
    }

    fun String?.isValidPassword(): Boolean {
        return this?.isNotEmpty() == true && this.length >= 8
    }

    fun String?.isValidPrice(): Boolean {
        return this?.isNotEmpty() == true
    }

    fun String?.isValidConfirmPassword(password: String): Boolean {
        return this?.isNotEmpty() == true && this == password
    }

    //    fun String?.isValidEmailAddress(): Boolean {
//        val regex: Pattern = Pattern.compile(
//            "[a-z0-9!#$%&'*+/=?^_`{|}~-]+(?:.[a-z0-9!#$%&'*+/=?^_`{|}~-]+)*@(?:[a-z0-9](?:[a-z0-9-]*[a-z0-9])?.)+[a-z0-9](?:[a-z0-9-]*[a-z0-9])?",
//            Pattern.CASE_INSENSITIVE
//        )
//        return regex.matcher(this.toString()).matches()
//    }
    fun String?.isValidEmailAddress(): Boolean {
        return this!!.contains("@") && this.contains(".")
    }

    fun String?.isValidCountryIso(): Boolean {
        return !this.isNullOrEmpty()
    }

    fun String?.isValidDeviceId(): Boolean {
        return !this.isNullOrEmpty()
    }
}