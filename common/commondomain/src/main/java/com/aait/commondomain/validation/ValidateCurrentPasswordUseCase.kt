package com.aait.commondomain.validation

import com.aait.commondomain.exceptions.ValidationException
import javax.inject.Inject

class ValidateCurrentPasswordUseCase @Inject constructor() {

    fun execute(password: String): ValidationResult {
        if (password.isBlank()) {
            return ValidationResult(
                isSuccessful = false,
                errorMessage = ValidationException.InValidEmptyCurrentPasswordException
            )
        } else if (password.length < 6) {
            return ValidationResult(
                isSuccessful = false,
                errorMessage = ValidationException.InValidCurrentPasswordException
            )
        } else {
            return ValidationResult(
                isSuccessful = true,
                errorMessage = null
            )
        }
    }

}