package com.example.sprawdzianjetpackcompose

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RecipeScreen()
        }
    }
}

@Composable
fun RecipeScreen() {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1C1F0D))
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "Classic Vanilla Cake",
            color = Color(0xFFE6EFA3),
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(12.dp))

        Image(
            painter = painterResource(id = R.drawable.vanilla_cake),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
        )

        Spacer(Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            InfoItem(R.drawable.ic_time, "Prep\n15 min")
            InfoItem(R.drawable.ic_cook, "Cook\n30 min")
            InfoItem(R.drawable.ic_people, "Serves\n4")
            InfoItem(R.drawable.ic_level, "Level\nEasy")
        }

        Spacer(Modifier.height(16.dp))

        Text(
            text = "Description",
            color = Color.White,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "A moist and fluffy vanilla cake perfect for any celebration. This classic recipe never fails to impress!",
            color = Color.LightGray
        )

        Spacer(Modifier.height(16.dp))

        Text(
            text = "Ingredients",
            color = Color.White,
            fontWeight = FontWeight.Bold
        )

        Ingredient("All-purpose flour", "2 cups")
        Ingredient("Sugar", "1 cup")
        Ingredient("Butter", "1/2 cup")
        Ingredient("Eggs", "3 large")
        Ingredient("Vanilla extract", "2 tsp")
        Ingredient("Baking powder", "1 tsp")

        Spacer(Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(
                onClick = {
                    Toast.makeText(context, "Timer started!", Toast.LENGTH_SHORT).show()
                }
            ) {
                Text("Start Timer")
            }

            Button(
                onClick = {
                    Toast.makeText(context, "Saved to favourites", Toast.LENGTH_SHORT).show()
                }
            ) {
                Text("Save")
            }
        }
    }
}

@Composable
fun InfoItem(icon: Int, text: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(
            painter = painterResource(id = icon),
            contentDescription = null,
            tint = Color(0xFFE6EFA3),
            modifier = Modifier.size(18.dp) // zmniejszone ikonki
        )
        Text(text, color = Color.White, fontSize = 12.sp)
    }
}

@Composable
fun Ingredient(name: String, amount: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = name, color = Color.White)
        Text(text = amount, color = Color(0xFFE6EFA3))
    }
}
