package com.norbertotaveras.rm_android.presentation.sharing

import android.content.ClipData
import android.content.Intent
import android.net.Uri

data class CharacterShareContent(
    val imageUri: Uri,
    val name: String,
    val metadata: String,
) {
    fun toIntent(): Intent {
        return Intent(Intent.ACTION_SEND).apply {
            type = "image/jpeg"
            putExtra(Intent.EXTRA_STREAM, imageUri)
            putExtra(Intent.EXTRA_TEXT, metadata)
            putExtra(Intent.EXTRA_TITLE, name)
            clipData = ClipData.newRawUri(name, imageUri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
    }
}
