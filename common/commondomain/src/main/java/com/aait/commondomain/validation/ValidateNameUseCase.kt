package com.aait.commondomain.validation

import com.aait.commondomain.exceptions.ValidationException
import javax.inject.Inject


class ValidateNameUseCase @Inject constructor() {

    fun execute(name: String): ValidationResult {
        val regex = Regex("[a-zA-Z\u0600-\u06FF]+")

        if (name.isBlank()) {
            return ValidationResult(
                isSuccessful = false,
                errorMessage = ValidationException.InValidEmptyTextException
            )
        } else if (!regex.containsMatchIn(name))
            return ValidationResult(
                isSuccessful = false,
                errorMessage = ValidationException.InValidTextException
            )
        else {
            return ValidationResult(
                isSuccessful = true,
                errorMessage = null
            )
        }
    }

}