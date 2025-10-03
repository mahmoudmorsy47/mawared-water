package com.aait.commondomain.validation

import com.aait.commondomain.exceptions.ValidationException
import javax.inject.Inject

class ValidateCategoryUseCase @Inject constructor() {

    fun execute(categories: List<String>): ValidationResult {
        return if (categories.isEmpty()) {
            ValidationResult(
                isSuccessful = false,
                errorMessage = ValidationException.InValidCategoryException
            )
        } else {
            ValidationResult(
                isSuccessful = true,
                errorMessage = null
            )
        }
    }

}