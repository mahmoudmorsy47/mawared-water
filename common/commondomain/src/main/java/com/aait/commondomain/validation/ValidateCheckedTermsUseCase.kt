package com.aait.commondomain.validation

import com.aait.commondomain.exceptions.ValidationException
import javax.inject.Inject

class ValidateCheckedTermsUseCase @Inject constructor() {

    fun execute(b: Boolean): ValidationResult {
        return if (!b) {
            ValidationResult(
                isSuccessful = false,
                errorMessage = ValidationException.InValidTermsException
            )
        } else {
            ValidationResult(
                isSuccessful = true,
                errorMessage = null
            )
        }
    }

}