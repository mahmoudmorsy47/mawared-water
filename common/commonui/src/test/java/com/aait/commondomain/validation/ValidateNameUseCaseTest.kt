package com.aait.commondomain.validation

import org.junit.Assert.*

import org.junit.Before
import org.junit.Test

class ValidateNameUseCaseTest {

    private lateinit var validateName: ValidateNameUseCase

    @Before
    fun setUp() {
        validateName = ValidateNameUseCase()
    }


    @Test
    fun `check if name is blank , return error`() {
        val result = validateName.execute("")

        assertEquals(result.isSuccessful, false)
    }

    @Test
    fun `check if name is number , return error`() {
        val result = validateName.execute("1234")

        assertEquals(result.isSuccessful, false)
    }

    @Test
    fun `check if name is text , return success`() {
        val result = validateName.execute("Hesham")

        assertEquals(result.isSuccessful, true)
    }


}