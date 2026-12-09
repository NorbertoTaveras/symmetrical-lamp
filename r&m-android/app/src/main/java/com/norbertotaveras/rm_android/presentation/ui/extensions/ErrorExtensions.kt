package com.norbertotaveras.rm_android.presentation.ui.extensions

import androidx.annotation.StringRes
import com.norbertotaveras.rm_android.R
import com.norbertotaveras.rm_android.presentation.ui.model.UiError
import java.io.IOException
import retrofit2.HttpException

fun Throwable.toUiError(): UiError {
    return when (this) {
        is IOException -> UiError.Connection
        is HttpException -> if (code() == 404) UiError.NotFound else UiError.Server
        else -> UiError.Unexpected
    }
}

@StringRes
fun UiError.toMessageResId(): Int {
    return when (this) {
        UiError.Connection -> R.string.error_connection
        UiError.NotFound -> R.string.error_not_found
        UiError.Server -> R.string.error_server
        UiError.Unexpected -> R.string.error_unexpected
    }
}
