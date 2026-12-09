package com.norbertotaveras.rm_android.presentation.ui.extensions

import com.norbertotaveras.rm_android.presentation.ui.model.UiError
import java.io.IOException
import org.junit.Assert.assertEquals
import org.junit.Test

class ErrorExtensionsTest {
    @Test
    fun `maps connection failure to connection error`() {
        val result = IOException().toUiError()
        assertEquals(UiError.Connection, result)
    }
}
