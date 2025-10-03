package com.aait.authdomain

enum class LoginTypes(val type: String) {
    USER_NAME(type = "userName"),
    PHONE(type = "phone"),
    EMAIL(type = "email")
}