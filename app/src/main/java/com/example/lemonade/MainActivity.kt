package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity

import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lemonade.ui.theme.LemonadeTheme
import kotlin.inc

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            LemonadeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Build(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun Build(modifier: Modifier = Modifier) {
    var index by remember { mutableStateOf(0) }//mutableStateOf allows a value to be observed by Compose so that when it changes, the UI updates automatically
    var clicks by remember { mutableStateOf(0) } //we use remember so that every time we call the compose fun it doesn't reset
    var required by remember { mutableStateOf(1)}//use by for delegation

    val interfaces = listOf(
        mapOf(// Map works similar to python dicts
            "text" to stringResource(R.string.tree),
            "description" to stringResource(R.string.desc_tree),
            "image" to painterResource(R.drawable.lemon_tree)
        ),
        mapOf(
            "text" to stringResource(R.string.squeeze),
            "description" to stringResource(R.string.desc_lemon),
            "image" to painterResource(R.drawable.lemon_squeeze)
        ),
        mapOf(
            "text" to stringResource(R.string.drink),
            "description" to stringResource(R.string.desc_glass),
            "image" to painterResource(R.drawable.lemon_drink)
        ),
        mapOf(
            "text" to stringResource(R.string.empty),
            "description" to stringResource(R.string.desc_empty),
            "image" to painterResource(R.drawable.lemon_restart)
        )
    )
    var screen = interfaces[index]

    GenerateScreen(
        screen["text"] as String, //specify variable type Map<String,Any>
        screen["image"] as Painter,
        screen["description"] as String,
        {
            clicks++
            if (clicks >= required) {
                required = if (index+1==1) (2..4).random() else 1
                index= if (index==interfaces.size-1) 0 else index+1
                clicks = 0
            }


            println("Clicks: $clicks")
            println("required clicks: $required")
            println("index screen: $index")
        }
    )
}


@Composable
fun GenerateScreen(
    text: String,
    image: Painter,
    description: String,
    onClick:()-> Unit,
    modifier: Modifier = Modifier
) {
    Surface(modifier = modifier.fillMaxSize()) {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFF9E44C)),
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = stringResource(R.string.lemonade),
                    modifier = Modifier
                        .padding(16.dp)
                        .align(Alignment.CenterVertically),
                    textAlign = TextAlign.Center,
                    fontWeight = Bold,
                    fontSize = 16.sp
                )
            }

            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Surface(
                    color = Color(0xFFC3ECD2),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .padding(16.dp)
                        .clickable(enabled = true,onClick=onClick)
                ) {
                    Image(
                        painter = image,
                        contentDescription = description,
                        modifier = Modifier.padding(16.dp),
                        contentScale = ContentScale.Crop
                    )
                }

                Text(text = text,modifier = Modifier.padding(16.dp),)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LemonadeTheme {
        Build()
    }
}
