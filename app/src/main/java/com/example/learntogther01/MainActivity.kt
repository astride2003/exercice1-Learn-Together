package com.example.learntogther01

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.learntogther01.ui.theme.LearnTogther01Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LearnTogther01Theme {
                Surface (modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                    ) {
                    GreetingText(
                        text1 = "Jetpack Compose tutorial",
                        text2 = stringResource(R.string.text2_text),
                        text3 = stringResource(R.string.text3_text)

                    )
                }
            }
        }
    }
}

@Composable
fun GreetingText(text1: String, text2: String, text3: String, modifier: Modifier = Modifier) {
    val image = painterResource(R.drawable.bg_compose_background__2_)
    Column(modifier = modifier.fillMaxSize()) {
        Image(
            painter = image,
            modifier =modifier.padding(top = 45.dp) ,
            contentDescription = null
        )
        Text(
            text = text1,
            fontSize = 24.sp,
            modifier = modifier.padding(16.dp)
        )
        Text(
            text = text2,
            textAlign = TextAlign.Justify,
            modifier = modifier.padding(start = 16.dp, end = 16.dp)
        )
        Text(
            text = text3,
            textAlign = TextAlign.Justify,
            modifier = modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true , showSystemUi = true)
@Composable
fun GestionCardPreview() {
    LearnTogther01Theme {
        GreetingText(text1 = "Jetpack Compose tutorial", text2 = stringResource(R.string.text2_text),
            text3 = stringResource(R.string.text3_text)
        )
    }
}