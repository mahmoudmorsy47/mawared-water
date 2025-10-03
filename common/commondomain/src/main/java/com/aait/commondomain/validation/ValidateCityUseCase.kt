package com.aait.commondomain.validation

import com.aait.commondomain.exceptions.ValidationException
import javax.inject.Inject

class ValidateCityUseCase @Inject constructor() {

    fun execute(city: String): ValidationResult {
        return if (city.isBlank() || city == "0") {
            ValidationResult(
                isSuccessful = false,
                errorMessage = ValidationException.InValidCityException
            )
        } else {
            ValidationResult(
                isSuccessful = true,
                errorMessage = null
            )
        }
    }

}