package com.aait.commondomain.validation

import org.junit.Assert.*

import org.junit.Before
import org.junit.Test

class ValidatePhoneUseCaseTest {

    private lateinit var validatePhone: ValidatePhoneUseCase


    @Before
    fun setUp() {
        validatePhone = ValidatePhoneUseCase()
    }


    @Test
    fun `check if phone is blank, return error`() {
        val result = validatePhone.execute("")

        assertEquals(result.isSuccessful, false)
    }

    @Test
    fun `check if phone length less 10 , return error`() {
        val result = validatePhone.execute("012345678")

        assertEquals(result.isSuccessful, false)
    }

}