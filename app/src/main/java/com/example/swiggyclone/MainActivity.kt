package com.example.swiggyclone

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ContentTransform
import androidx.compose.animation.Crossfade
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.animation.with
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.swiggyclone.ui.theme.SwiggyCloneTheme
import kotlinx.coroutines.delay

val textValues = listOf("'Milk'", "'Atta'", "'Paneer'", "'Aloo Paratha'")

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            var textValue by remember { mutableStateOf(textValues[0]) }
            val textState = rememberTextFieldState()
            LaunchedEffect(true) {
                while (true) {
                    delay(1500)
                    textValue =
                        textValues.getOrNull(textValues.indexOf(textValue) + 1) ?: textValues[0]
                }
            }
            SwiggyCloneTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                ) { innerPadding ->
                    Column(
                        Modifier
                            .padding(innerPadding)
                            .fillMaxSize()
                    ) {
                        Row(
                            Modifier
                                .padding(all = 16.dp)
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .height(54.dp)
                                .background(Color(0xFFDADFE2)),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                Modifier.size(54.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Search,
                                    contentDescription = "Search Icon",
                                    tint = Color.Gray
                                )
                            }
                            Row(Modifier.weight(1f)) {
                                BasicTextField(
                                    state = textState,
                                    textStyle = TextStyle.Default.copy(
                                        color = Color.DarkGray,
                                        fontSize = 16.sp
                                    ),
                                    lineLimits = TextFieldLineLimits.SingleLine,
                                    modifier = Modifier.padding(end = 16.dp),
                                    decorator = { innerTextField ->
                                        Box(
                                            Modifier
                                                .fillMaxWidth(),
                                            contentAlignment = Alignment.CenterStart
                                        ) {
                                            Crossfade(
                                                targetState = textState.text.isEmpty()
                                            ) { animatedCrossFadeState ->
                                                if (animatedCrossFadeState) {
                                                    Row(
                                                        verticalAlignment = Alignment.CenterVertically
                                                    ) {
                                                        Text(
                                                            "Search for  ",
                                                            style = TextStyle.Default.copy(
                                                                color = Color.Gray,
                                                                fontSize = 16.sp
                                                            ),
                                                        )
                                                        AnimatedContent(
                                                            textValue,
                                                            transitionSpec = {
                                                                slideInVertically(initialOffsetY = { it }) + fadeIn() togetherWith slideOutVertically(targetOffsetY = { -it }) + fadeOut()
                                                            },
                                                            modifier = Modifier.weight(1f),
                                                            contentAlignment = Alignment.CenterStart
                                                        ) { animatedTextValue ->
                                                            Text(
                                                                animatedTextValue,
                                                                style = TextStyle.Default.copy(
                                                                    color = Color.Gray,
                                                                    fontSize = 16.sp
                                                                ),
                                                            )
                                                        }

                                                    }
                                                }
                                            }
                                            innerTextField()
                                        }
                                    }
                                )
                            }
                            Box(
                                Modifier
                                    .height(20.dp)
                                    .width(0.6.dp)
                                    .background(Color.Gray)
                            )
                            Box(
                                Modifier.size(54.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.LocationOn,
                                    contentDescription = "Location Icon",
                                    tint = Color.Gray
                                )
                            }

                        }
                    }
                }
            }
        }
    }
}