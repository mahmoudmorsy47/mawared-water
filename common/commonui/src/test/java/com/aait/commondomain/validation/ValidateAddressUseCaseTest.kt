package com.aait.commondomain.validation

import org.junit.Assert.*

import org.junit.Before
import org.junit.Test

class ValidateAddressUseCaseTest {

    private lateinit var validateAddressUseCase: ValidateAddressUseCase

    @Before
    fun setUp() {
        validateAddressUseCase = ValidateAddressUseCase()
    }


    @Test
    fun `check if address is blank, return error`() {
        val result = validateAddressUseCase.execute("")

        assertEquals(result.isSuccessful, false)
    }


}