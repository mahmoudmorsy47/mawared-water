package com.aait.commondomain.validation

import com.aait.commondomain.exceptions.ValidationException
import javax.inject.Inject

class ValidateDateUseCase @Inject constructor() {

    fun execute(address: String): ValidationResult {
        return if (address.isBlank()) {
            ValidationResult(
                isSuccessful = false,
                errorMessage = ValidationException.InValidDateException
            )
        } else {
            ValidationResult(
                isSuccessful = true,
                errorMessage = null
            )
        }
    }

}