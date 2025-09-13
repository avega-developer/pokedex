package com.example.pokedex.ui.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.example.pokedex.R
import com.example.pokedex.ui.main.Routes

@Composable
fun ListScreen(
    navController: NavController,
    viewModel: ListViewModel
) {
    val viewState by viewModel.viewState.collectAsState()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {

        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            WelcomeMessage()
            Spacer(modifier = Modifier.height(20.dp))
            Controls(viewModel, viewState)
            Spacer(modifier = Modifier.height(5.dp))
            PokemonList(navController, viewModel, viewState)
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
private fun WelcomeMessage() {
    Text(
        text = stringResource(id = R.string.welcome_message),
        textAlign = TextAlign.Center,
        fontSize = 30.sp,
        color = OutlinedTextFieldDefaults.colors().cursorColor,
        modifier = Modifier
            .fillMaxWidth()
            .padding(0.dp, 40.dp, 0.dp, 0.dp)
    )
    Text(
        text = stringResource(id = R.string.instructions)
    )
}

@Composable
private fun Controls(viewModel: ListViewModel, viewState: ListState) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Button(
            onClick = { viewModel.prevPage() },
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(12.dp),
            enabled = viewState.visiblePrev
        ) {
            Icon(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = "Back"
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Prev")
        }

        Button(
            onClick = { viewModel.nextPage() },
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(12.dp),
            enabled = viewState.visibleNext
        ) {
            Text("Next")
            Spacer(modifier = Modifier.width(8.dp))
            Icon(
                imageVector = Icons.Default.ArrowForward,
                contentDescription = "Forward"
            )
        }
    }

}

@Composable
private fun PokemonList(
    navController: NavController,
    viewModel: ListViewModel,
    viewState: ListState
) {

    val pokemonList by viewModel.pokemonList.observeAsState()

    if (viewState.isLoading)
        LoadingIndicator()
    else
        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            val list = pokemonList?.pokemons

            items(list?.size ?: 0) { index ->

                val name = list?.get(index)?.name.orEmpty()
                val url = list?.get(index)?.details?.sprite

                PokemonItem(
                    name = name,
                    url = url,
                    onItemClick = {
                        navController.navigate("${Routes.Detail.route}/${name}")
                        viewModel.setSelectPokemon(name)
                    }
                )

                HorizontalDivider(
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f)
                )
            }
        }
}

@Composable
private fun PokemonItem(
    name: String,
    url: String?,
    onItemClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable { onItemClick() }
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            RemoteImage(
                imageUrl = url,
                contentDescription = name,
                modifier = Modifier.size(100.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = name.replaceFirstChar { it.uppercase() },
                style = MaterialTheme.typography.bodyMedium
            )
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
private fun LoadingIndicator() {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        CircularProgressIndicator(modifier = Modifier.size(50.dp))
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Loading...",
            style = MaterialTheme.typography.labelMedium
        )
    }
}