package com.aait.commondomain.validation

import com.aait.commondomain.exceptions.ValidationException
import javax.inject.Inject

class ValidateCountryUseCase @Inject constructor() {

    fun execute(country: String): ValidationResult {
        return if (country.isBlank() || country == "0") {
            ValidationResult(
                isSuccessful = false,
                errorMessage = ValidationException.InValidCountryIdException
            )
        } else {
            ValidationResult(
                isSuccessful = true,
                errorMessage = null
            )
        }
    }

}