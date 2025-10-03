package com.aait.commondomain.validation

import com.aait.commondomain.exceptions.ValidationException
import javax.inject.Inject

class ValidatePasswordUseCase @Inject constructor() {

    fun execute(password: String): ValidationResult {
        if (password.isBlank()) {
            return ValidationResult(
                isSuccessful = false,
                errorMessage = ValidationException.InValidEmptyPasswordException
            )
        } else if (password.length < 6) {
            return ValidationResult(
                isSuccessful = false,
                errorMessage = ValidationException.InValidPasswordException
            )
        } else {
            return ValidationResult(
                isSuccessful = true,
                errorMessage = null
            )
        }
    }

}