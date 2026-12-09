package com.norbertotaveras.rm_android.presentation.features.characters.search.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.norbertotaveras.rm_android.R
import com.norbertotaveras.rm_android.domain.character.model.CharacterDataModel
import com.norbertotaveras.rm_android.presentation.ui.components.CharacterImage

@Composable
fun CharacterGridItem(
    character: CharacterDataModel,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        onClick = onClick,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.inversePrimary,
        ),
        modifier =
            modifier
                .fillMaxWidth()
                .semantics {
                role = Role.Button
            },
    ) {
        CharacterImage(
            character.image,
            null,
            Modifier
                .fillMaxWidth()
                .aspectRatio(1f),
            characterId = character.id,
        )
        Column(
            Modifier
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(
                text = character.name,
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.titleMedium,
                minLines = 2,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier =
                    Modifier
                        .semantics {
                        heading()
                    },
            )
            Text(
                text = stringResource(
                    R.string.character_summary,
                    character.status,
                    character.species
                ),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                minLines = 2,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}
