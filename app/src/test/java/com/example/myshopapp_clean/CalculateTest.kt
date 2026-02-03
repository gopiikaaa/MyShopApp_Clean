package com.example.myshopapp_clean

import org.junit.Assert.assertEquals
import org.junit.Test

class CalculateTest {
    private val calculator = Calculator()

    @Test
    fun additionTest(){
        assertEquals(4, calculator.addition(2,2))
    }

    @Test
    fun subtractionTest(){
        assertEquals(0, calculator.subtraction(2,2))
    }
}