package com.aait.commondomain.validation

import com.aait.commondomain.exceptions.ValidationException
import javax.inject.Inject


class ValidatePhoneUseCase @Inject constructor() {

    fun execute(phone: String): ValidationResult {
        if (phone.isBlank()) {
            return ValidationResult(
                isSuccessful = false,
                errorMessage = ValidationException.InValidEmptyPhoneException
            )
        } else if (phone.length < 10) {
            return ValidationResult(
                isSuccessful = false,
                errorMessage = ValidationException.InValidPhoneException
            )
        } else {
            return ValidationResult(
                isSuccessful = true,
                errorMessage = null
            )
        }
    }

}