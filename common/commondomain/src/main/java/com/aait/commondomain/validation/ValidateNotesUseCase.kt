package com.aait.commondomain.validation

import com.aait.commondomain.exceptions.ValidationException
import javax.inject.Inject


class ValidateNotesUseCase @Inject constructor() {

    fun execute(name: String): ValidationResult {

        if (name.isBlank()) {
            return ValidationResult(
                isSuccessful = false,
                errorMessage = ValidationException.InValidEmptyNotesException
            )
        } else {
            return ValidationResult(
                isSuccessful = true,
                errorMessage = null
            )
        }
    }

}