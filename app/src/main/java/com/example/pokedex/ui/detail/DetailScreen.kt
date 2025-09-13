package com.example.pokedex.ui.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.AssistChip
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.intl.Locale
import androidx.compose.ui.text.toUpperCase
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.example.pokedex.R
import com.example.pokedex.domain.model.PokemonDetail
import com.example.pokedex.domain.model.Stat
import com.example.pokedex.ui.list.ListViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    navController: NavController,
    pokemonId: String,
    viewModel: ListViewModel
) {
    val selectedPokemon by viewModel.selectedPokemon.observeAsState()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Detalles") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            val name = selectedPokemon?.name ?: stringResource(R.string.unknown)

            RemoteImage(
                imageUrl = selectedPokemon?.details?.sprite,
                contentDescription = name,
                modifier = Modifier.size(200.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = name.toUpperCase(Locale.current),
                style = MaterialTheme.typography.titleLarge
            )

            val details = selectedPokemon?.details ?: return@Column

            Spacer(Modifier.height(8.dp))
            BasicInfoSection(details)

            Spacer(Modifier.height(16.dp))
            TypeSection(details.types)

            Spacer(Modifier.height(16.dp))
            AbilitySection(details.abilities)

            Spacer(Modifier.height(16.dp))
            StatsSection(details.stats)

        }
    }
}

@Composable
private fun RemoteImage(
    imageUrl: String?,
    modifier: Modifier = Modifier,
    contentDescription: String? = null
) {
    var hasError by remember { mutableStateOf(false) }

    Box(
        Modifier.padding(start = 8.dp),
    ) {
        AsyncImage(
            model = imageUrl,
            contentDescription = contentDescription,
            modifier = if (hasError) Modifier.size(50.dp) else modifier,
            contentScale = if (hasError) ContentScale.Fit else ContentScale.Crop,
            error = painterResource(R.drawable.ic_image_404),
            onError = { hasError = true }
        )
    }
}

@Composable
fun BasicInfoSection(details: PokemonDetail) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally),
        modifier = Modifier.fillMaxWidth()
    ) {
        val height = convertHeightToMeters(details.height)
        val weight = convertWeightToKilograms(details.weight)

        InfoItem(label = "ID", value = "#${details.id}")
        InfoItem(label = "Height", value = "$height m")
        InfoItem(label = "Weight", value = "$weight kg")
    }
}

@Composable
fun InfoItem(label: String, value: String) {
    Column {
        Text(label, style = MaterialTheme.typography.labelSmall)
        Text(value, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
fun TypeSection(types: List<String>) {
    Text("Types", style = MaterialTheme.typography.titleMedium)
    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        types.forEach { type ->
            AssistChip(label = { Text(text = type) }, onClick = { /* No action needed */ })
        }
    }
}

@Composable
fun AbilitySection(abilities: List<String>) {
    Text("Abilities", style = MaterialTheme.typography.titleMedium)
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        abilities.forEach { ability ->
            Text("• $ability", style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
fun StatsSection(stats: List<Stat>) {
    Text("Stats", style = MaterialTheme.typography.titleMedium)
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        stats.forEach { stat ->
            StatBar(stat)
        }
    }
}

@Composable
fun StatBar(stat: Stat) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text("${stat.name} : ${stat.value}", style = MaterialTheme.typography.bodySmall)

        LinearProgressIndicator(
            progress = stat.value.coerceIn(0, 100) / 100f,
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp),
            color = Color(0xFF4CAF50)
        )
    }
}

fun convertHeightToMeters(heightDm: Int): Float {
    return heightDm / 10f  // 1 dm = 0.1 m
}

fun convertWeightToKilograms(weightHg: Int): Float {
    return weightHg / 10f  // 1 hg = 0.1 kg
}
