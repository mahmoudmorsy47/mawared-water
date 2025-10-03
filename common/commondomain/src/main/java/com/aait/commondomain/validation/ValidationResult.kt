package com.aait.commondomain.validation

import com.aait.commondomain.exceptions.ValidationException

data class ValidationResult(
    val isSuccessful: Boolean = false,
    val errorMessage: ValidationException? = null,
    val error: Any? = null
)
