package com.norbertotaveras.rm_android.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.norbertotaveras.rm_android.R
import com.norbertotaveras.rm_android.presentation.navigation.characterImageTransition

private enum class ImageStatus {
    Loading,
    Ready,
    Failed,
}

@Composable
fun CharacterImage(
    url: String,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    characterId: Int? = null,
) {
    val imageModifier = if (characterId != null) {
        Modifier.characterImageTransition(characterId).then(modifier)
    } else {
        modifier
    }
    var status by remember(url) {
        mutableStateOf(ImageStatus.Loading)
    }
    Box(
        imageModifier
            .background(MaterialTheme.colorScheme.surfaceContainerHighest)
    ) {
        AsyncImage(
            model = url,
            contentDescription = contentDescription,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
            onLoading = {
                status = ImageStatus.Loading
            },
            onSuccess = {
                status = ImageStatus.Ready
            },
            onError = {
                status = ImageStatus.Failed
            },
        )
        when (status) {
            ImageStatus.Loading -> {
                CircularProgressIndicator(Modifier.size(24.dp).align(Alignment.Center))
            }
            ImageStatus.Ready -> Unit
            ImageStatus.Failed -> {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.align(Alignment.Center).padding(8.dp),
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        modifier = Modifier.size(40.dp),
                    )
                    Text(
                        stringResource(R.string.image_unavailable),
                        style = MaterialTheme.typography.labelSmall,
                    )
                }
            }
        }
    }
}
