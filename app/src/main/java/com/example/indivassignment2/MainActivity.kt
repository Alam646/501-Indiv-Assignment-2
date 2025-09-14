package com.example.indivassignment2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.indivassignment2.ui.theme.IndivAssignment2Theme
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IndivAssignment2Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // added column to add more cards and to center the content on screen
                    Column(
                        modifier = Modifier.fillMaxSize(), // Column takes up the whole screen
                        horizontalAlignment = Alignment.CenterHorizontally, // Center content horizontally
                        verticalArrangement = Arrangement.Center // Center content vertically
                    ) {
                        // Card 1: padding is used around the card, size, and border
                        ColorCard(
                            color = Color.Red,
                            label = "Red Card",
                            modifier = Modifier
                                .padding(8.dp) // Padding *around* this specific card
                                .size(width = 200.dp, height = 100.dp)
                                .border(
                                    BorderStroke(
                                        2.dp,
                                        Color.DarkGray
                                    )
                                )
                        )

                        // Card 2: Uses size and padding, where the padding is used different;y
                        // The 'background' requirement is met by how ColorCard uses its 'color' param.
                        ColorCard(
                            color = Color( 0xFF30732e), // Green
                            label = "Green Card",
                            modifier = Modifier
                                .size(150.dp) // Square card
                                .padding(top = 16.dp, bottom = 8.dp) // Different padding
                        )

                        // Card 3: Uses border, size different aspect, and padding
                        ColorCard(
                            color = Color.Blue,
                            label = "Blue Card",
                            modifier = Modifier
                                .border(BorderStroke(4.dp, Color.Black))
                                .size(width = 250.dp, height = 80.dp)
                                .padding(all = 12.dp)
                        )
                    }
                }
            }
        }
    }


    @Composable
    fun ColorCard(color: Color, label: String, modifier: Modifier = Modifier) {
        Box(
            modifier = modifier
                .background(color)
                .padding(16.dp), // Padding inside the Box, around the text
            contentAlignment = Alignment.Center // Center the content
        ) {
            Text(
                text = label,
                fontSize = 16.sp,
                color = Color.White // Text color
            )
        }
    }

    @Preview(showBackground = true)
    @Composable
    fun DefaultPreview() {
        IndivAssignment2Theme {
            ColorCard(color = Color.Green, label = "Preview Card")
        }
    }
}