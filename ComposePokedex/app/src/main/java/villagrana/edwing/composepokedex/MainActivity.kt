package villagrana.edwing.composepokedex

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import villagrana.edwing.composepokedex.components.Ability
import villagrana.edwing.composepokedex.components.Chip
import villagrana.edwing.composepokedex.domain.Pokemon
import villagrana.edwing.composepokedex.screens.PokedexMenuScreen
import villagrana.edwing.composepokedex.ui.theme.ComposePokedexTheme
import villagrana.edwing.composepokedex.ui.theme.ElectricYellow
import villagrana.edwing.composepokedex.ui.theme.White

class MainActivity : ComponentActivity() {
    val pokemon = Pokemon(
        "Pikachu", 25,
        "eléctrico",
        "Cuando se enfada, este Pokémon descarga " +
                "la energía que almacena en el interior de las " +
                "bolsas de las mejillas",
        0.4f,
        6f,
        true,
        "Gruñido",
        R.drawable.pikachu
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposePokedexTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        pokemon = pokemon,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }

    @Composable
    fun PokemonHeader(name: String, number: Int, fav: Boolean) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(15.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(name)
                Text(
                    "${number}",
                    modifier = Modifier.align(Alignment.End)
                )
            }
            Box() {
                Image(
                    painter = painterResource(R.drawable.pokeball),
                    contentDescription = "Pokeballimage",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .size(160.dp)
                        .offset(25.dp, 45.dp)
                        .rotate(30f),
                )
                Image(
                    painter = painterResource(
                        if (fav) R.drawable.star_filled else R.drawable.star_outline
                    ),
                    contentDescription =
                        if (fav) "Yellow star filled" else "yellow star outlined",
                    modifier = Modifier.align(Alignment.TopEnd)
                )
            }
        }
    }


    @Composable
    fun PokemonCard(
        name: String,
        number: Int,
        description: String,
        type: String,
        weight: Float,
        height: Float,
        ability: String,
        image: Int,
        modifier: Modifier = Modifier
    ) {
        Box(
            modifier = modifier,
            contentAlignment = Alignment.TopCenter
        ) {
            Image(
                painter = painterResource(image),
                contentDescription = "Imagen del pokemon",
                modifier = Modifier
                    .offset(0.dp, -80.dp)
                    .zIndex(2f)
                    .size(130.dp)
            )

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                colors = CardDefaults.cardColors(containerColor = White)
            ) {
                Column(Modifier.fillMaxWidth()) {
                    Chip(
                        type,
                        ElectricYellow,
                        Modifier
                            .padding(top = 70.dp)
                            .align(Alignment.CenterHorizontally)
                    )

                    Row(
                        Modifier
                            .fillMaxWidth()
                            .align(Alignment.CenterHorizontally)
                            .padding(top = 15.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        Column {
                            Ability("Row", "Altura", "$height")
                            Ability("Row", "Peso", "$weight")
                        }

                        Ability("Column", "Habilidad", ability)
                    }

                    Row(
                        Modifier
                            .fillMaxWidth()
                            .align(Alignment.CenterHorizontally)
                            .padding(top = 25.dp)
                    ) {
                        Text(description)
                    }
                }
            }
        }
    }

    @Composable
    fun Greeting(pokemon: Pokemon, modifier: Modifier = Modifier) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .background(ElectricYellow, RectangleShape)
        ) {
            PokemonHeader(
                pokemon.name,
                pokemon.number,
                pokemon.fav
            )

            PokemonCard(
                name = pokemon.name,
                number = pokemon.number,
                description = pokemon.description,
                type = pokemon.type,
                weight = pokemon.weight,
                height = pokemon.height,
                ability = pokemon.ability,
                image = pokemon.image,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            )

            PokedexMenuScreen(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(170.dp)
            )
        }
    }

    @Preview(showBackground = true)
    @Composable
    fun GreetingPreview() {
        ComposePokedexTheme {
            Greeting(
                Pokemon(
                    "Pikachu", 25,
                    "eléctrico",
                    "Cuando se enfada, este Pokémon descarga " +
                            "la energía que almacena en el interior de las " +
                            "bolsas de las mejillas",
                    0.4f,
                    6f,
                    true,
                    "Gruñido",
                    R.drawable.pikachu
                )
            )
        }
    }

    @Preview(showBackground = true)
    @Composable
    fun PokemonHeaderPreview() {
        ComposePokedexTheme {
            PokemonHeader("Pikachu", 25, true)
        }
    }
}