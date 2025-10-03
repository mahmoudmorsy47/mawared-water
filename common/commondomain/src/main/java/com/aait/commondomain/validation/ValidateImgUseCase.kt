package com.aait.commondomain.validation

import com.aait.commondomain.exceptions.ValidationException
import com.aait.commondomain.validation.ValidationResult
import javax.inject.Inject

class ValidateImgUseCase @Inject constructor() {


    fun execute(img: String?): ValidationResult {
        return if (img.isNullOrEmpty()) {
            ValidationResult(
                isSuccessful = false,
                errorMessage = ValidationException.InValidImgException
            )
        } else {
            ValidationResult(
                isSuccessful = true,
                errorMessage = null
            )
        }
    }


}