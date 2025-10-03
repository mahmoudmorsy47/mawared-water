package com.aait.commondomain.validation

import com.aait.commondomain.exceptions.ValidationException
import javax.inject.Inject

class ValidateTimeUseCase @Inject constructor() {

    fun execute(address: String): ValidationResult {
        return if (address.isBlank()) {
            ValidationResult(
                isSuccessful = false,
                errorMessage = ValidationException.InValidTimeException
            )
        } else {
            ValidationResult(
                isSuccessful = true,
                errorMessage = null
            )
        }
    }

}