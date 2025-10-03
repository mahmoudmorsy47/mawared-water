package com.aait.commondomain.validation

import com.aait.commondomain.exceptions.ValidationException
import javax.inject.Inject

class ValidateAddressUseCase @Inject constructor() {

    fun execute(address: String): ValidationResult {
        return if (address.isBlank()) {
            ValidationResult(
                isSuccessful = false,
                errorMessage = ValidationException.InValidLocationException
            )
        } else {
            ValidationResult(
                isSuccessful = true,
                errorMessage = null
            )
        }
    }

}