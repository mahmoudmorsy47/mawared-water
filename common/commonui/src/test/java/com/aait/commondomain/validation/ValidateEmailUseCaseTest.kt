package com.aait.commondomain.validation

import org.junit.Assert.*

import org.junit.Before
import org.junit.Test

class ValidateEmailUseCaseTest {

    private lateinit var validateEmail: ValidateEmailUseCase


    @Before
    fun setUp() {
        validateEmail = ValidateEmailUseCase()
    }


    @Test
    fun `check is regex error , return error`() {
        val result = validateEmail.execute("hhh@hh")

        assertEquals(result.isSuccessful, false)
    }


    @Test
    fun `check is blank , return error`() {
        val result = validateEmail.execute("")
        assertEquals(result.isSuccessful, false)
    }


}