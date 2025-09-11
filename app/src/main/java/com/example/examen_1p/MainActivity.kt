package com.example.examen_1p

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.examen_1p.ui.theme.Examen_1PTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Examen_1PTheme {
                var currentCharacter by remember { mutableStateOf(1) }
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    floatingActionButton = {
                        FloatingActionButton(onClick = {
                            currentCharacter = when (currentCharacter) {
                                1 -> 2
                                2 -> 3
                                else -> 1
                            }
                        }) {
                            Icon(Icons.Filled.Refresh, "Cambiar Personaje")
                        }
                    }
                ) { innerPadding ->
                    CharSelection(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize(),
                        characterId = currentCharacter
                    )
                }
            }
        }
    }
}

@Composable
fun CharSelection(modifier: Modifier = Modifier, characterId: Int) {
    val characterImageRes = when (characterId) {
        1 -> R.drawable.char_01
        2 -> R.drawable.char_02
        else -> R.drawable.char_03
    }
    val characterName = buildAnnotatedString {
        withStyle(style = SpanStyle(fontWeight = FontWeight.Bold, fontSize = 26.sp)) {
            when (characterId) {
                1 -> append("Witney".uppercase())
                2 -> append("Ethan".uppercase())
                else -> append("Alex".uppercase())
            }
        }
    }


    val characterDescription = buildAnnotatedString {
        when (characterId) {
            1 -> {
                append("Witney es la capitana del embarque, una lider muy fuerte y astuta\n")
                withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) { append("Resistencia") }
                append("= Alta\n")
                withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) { append("Fuerza") }
                append("= Media\n")
                withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) { append("Defensa") }
                append("= Baja")
            }
            2 -> {
                append("Ethan es el ingeniero del grupo, un genio inventor y estratega.\n")
                withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) { append("Resistencia") }
                append("= Media\n")
                withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) { append("Fuerza") }
                append("= Baja\n")
                withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) { append("Defensa") }
                append("= Alta")
            }
            else -> {
                append("Alex es la comida, es aquel a quien siempre buscas por las mañanas o cuando sientes que te falta energia. Todos queremos a Alex (Menos yo, no me gusta el café)\n")
                withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) { append("Resistencia") }
                append("= Baja\n")
                withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) { append("Fuerza") }
                append("= Media\n")
                withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) { append("Defensa") }
                append("= Media")
            }
        }
    }

    Box(modifier = modifier) {
        Image(
            painter = painterResource(id = R.drawable.bck01),
            contentDescription = "Background Image",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = characterImageRes),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(16.dp)),
                    contentScale = ContentScale.Crop,
                    alignment = Alignment.TopCenter
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight(0.8f),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.LightGray)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(text = "Character Details", modifier = Modifier.padding(bottom = 8.dp), fontSize = 20.sp, fontWeight = FontWeight.Bold)
                            Text(text = characterName)
                            Text(text = characterDescription, modifier = Modifier.padding(top = 8.dp))
                        }
                    }
                }
            }
        }
    }
}




@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Preview() {
    Examen_1PTheme {
        CharSelection(modifier = Modifier.fillMaxSize(), characterId = 1)
    }
}