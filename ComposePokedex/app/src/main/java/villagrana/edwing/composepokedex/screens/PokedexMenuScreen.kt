package villagrana.edwing.composepokedex.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import villagrana.edwing.composepokedex.dummies.pokemonList
import villagrana.edwing.composepokedex.ui.theme.ComposePokedexTheme

@Composable
fun PokedexMenuScreen(
    modifier: Modifier = Modifier
) {
    val visiblePokemon = listOf(
        PokedexMenuData(
            position = "left",
            image = pokemonList[0].image,
            name = pokemonList[0].name,
            number = pokemonList[0].number
        ),
        PokedexMenuData(
            position = "right",
            image = pokemonList[1].image,
            name = pokemonList[1].name,
            number = pokemonList[1].number
        )
    )

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier
            .background(Color.White),
        userScrollEnabled = false
    ) {
        items(count = visiblePokemon.size) { index ->
            val pokemon = visiblePokemon[index]

            PokedexMenuItem(
                position = pokemon.position,
                image = pokemon.image,
                name = pokemon.name,
                number = pokemon.number,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

data class PokedexMenuData(
    val position: String,
    val image: Int,
    val name: String,
    val number: Int
)

@Composable
fun PokedexMenuItem(
    position: String,
    image: Int,
    name: String,
    number: Int,
    modifier: Modifier = Modifier
) {
    val isLeft = position.lowercase() == "left"
    val arrow = if (isLeft) "◀" else "▶"

    Box(
        modifier = modifier
            .height(170.dp)
            .padding(horizontal = 4.dp)
    ) {
        Image(
            painter = painterResource(id = image),
            contentDescription = name,
            modifier = Modifier
                .size(105.dp)
                .align(Alignment.TopCenter)
        )

        if (isLeft) {
            ArrowButton(
                arrow = arrow,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(bottom = 12.dp)
            )

            PokemonNameAndNumber(
                name = name,
                number = number,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(start = 48.dp, bottom = 16.dp)
            )
        } else {
            ArrowButton(
                arrow = arrow,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(bottom = 12.dp)
            )

            PokemonNameAndNumber(
                name = name,
                number = number,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(end = 48.dp, bottom = 16.dp)
            )
        }
    }
}

@Composable
fun ArrowButton(
    arrow: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(42.dp)
            .background(Color(0xFF495057), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = arrow,
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun PokemonNameAndNumber(
    name: String,
    number: Int,
    modifier: Modifier = Modifier
) {
    Text(
        text = "$name N.°\n${number.toString().padStart(4, '0')}",
        color = Color(0xFF5F6368),
        fontSize = 22.sp,
        fontWeight = FontWeight.SemiBold,
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun PokedexMenuScreenPreview() {
    ComposePokedexTheme {
        PokedexMenuScreen()
    }
}