package com.norbertotaveras.rm_android.presentation.ui.extensions

import java.util.Locale
import org.junit.Assert.assertEquals
import org.junit.Test

class DateExtensionsTest {
    @Test
    fun `formats API date in English`() {
        assertEquals(
            "November 4, 2017",
            "2017-11-04T18:48:46.250Z"
                .toDisplayCreatedDate(Locale.US)
        )
    }
}
