package com.norbertotaveras.rm_android.presentation.sharing

import android.content.Context
import android.graphics.Bitmap
import androidx.annotation.StringRes
import androidx.core.content.FileProvider
import coil3.imageLoader
import coil3.request.ErrorResult
import coil3.request.ImageRequest
import coil3.request.SuccessResult
import coil3.request.allowHardware
import coil3.size.Size
import coil3.toBitmap
import com.norbertotaveras.rm_android.R
import com.norbertotaveras.rm_android.di.qualifiers.IoDispatcher
import com.norbertotaveras.rm_android.domain.character.model.CharacterDataModel
import com.norbertotaveras.rm_android.presentation.ui.extensions.toDisplayCreatedDate
import dagger.hilt.android.qualifiers.ApplicationContext
import java.io.File
import java.io.IOException
import javax.inject.Inject
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext

class CharacterShareManager @Inject constructor(
    @param:ApplicationContext private val context: Context,
    @param:IoDispatcher private val ioDispatcher: CoroutineDispatcher,
) {
    suspend fun prepare(character: CharacterDataModel): CharacterShareContent {
        return withContext(ioDispatcher) {
            val request = ImageRequest.Builder(context)
                .data(character.image)
                .size(Size.ORIGINAL)
                .allowHardware(false)
                .build()
            val image = when (val result = context.imageLoader.execute(request)) {
                is SuccessResult -> result.image
                is ErrorResult -> throw result.throwable
            }
            val directory = File(context.cacheDir, "shared_images")
            if (!directory.isDirectory && !directory.mkdirs()) {
                throw IOException("Unable to create the sharing cache directory")
            }
            val file = File.createTempFile("character-${character.id}-", ".jpg", directory)
            try {
                file.outputStream().use { output ->
                    if (!image.toBitmap().compress(Bitmap.CompressFormat.JPEG, 95, output)) {
                        throw IOException("Unable to encode the character image")
                    }
                }
                CharacterShareContent(
                    imageUri = FileProvider.getUriForFile(
                        context,
                        "${context.packageName}.fileprovider",
                        file,
                    ),
                    name = character.name,
                    metadata = character.toShareText(),
                )
            } catch (error: Exception) {
                file.delete()
                throw error
            }
        }
    }

    private fun CharacterDataModel.toShareText(): String {
        return buildString {
            appendLine(name)
            appendField(R.string.species, species)
            appendField(R.string.status, status)
            appendField(R.string.origin, origin.name)
            if (type.isNotBlank()) {
                appendField(R.string.type, type)
            }
            appendField(
                R.string.created,
                created.toDisplayCreatedDate() ?: context.getString(R.string.unknown_date),
            )
        }.trimEnd()
    }

    private fun StringBuilder.appendField(@StringRes label: Int, value: String) {
        appendLine(context.getString(R.string.share_metadata_line, context.getString(label), value))
    }
}
