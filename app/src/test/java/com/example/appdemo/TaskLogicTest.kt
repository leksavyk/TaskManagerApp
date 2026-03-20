package com.example.appdemo

import org.junit.Assert.assertEquals
import org.junit.Test

class TaskLogicTest {
    @Test
    fun toggleTask() {
        var isDone = false
        var count = 0

        isDone = !isDone
        count++

        assertEquals(true, isDone)
        assertEquals(1, count)
    }
}
