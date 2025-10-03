package com.aait.commondomain.validation

import com.aait.commondomain.exceptions.ValidationException
import javax.inject.Inject

class ValidateConfirmPasswordUseCase @Inject constructor() {
    fun execute(password: String, confirmPassword: String): ValidationResult {
        if (confirmPassword.isBlank()) {
            return ValidationResult(
                isSuccessful = false,
                errorMessage = ValidationException.InValidEmptyConfirmationPasswordException
            )
        } else if (password != confirmPassword) {
            return ValidationResult(
                isSuccessful = false,
                errorMessage = ValidationException.InValidConfirmationPasswordException
            )
        } else {
            return ValidationResult(
                isSuccessful = true,
                errorMessage = null
            )
        }
    }

}