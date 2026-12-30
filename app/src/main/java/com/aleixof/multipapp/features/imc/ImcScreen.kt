package com.aleixof.multipapp.features.imc

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aleixof.multipapp.R
import com.aleixof.multipapp.features.imc.composables.CounterSelector
import com.aleixof.multipapp.features.imc.composables.GenderSelector
import com.aleixof.multipapp.features.imc.composables.HeightSelector
import com.aleixof.multipapp.ui.theme.BackgroundApp
import com.aleixof.multipapp.ui.theme.PrimaryButton

// Main BMI calculator screen.
// Manages user input, calculation and navigation events.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ImcScreen(onResultSelected: (Float) -> Unit, onBackSelected: () -> Unit) {

    // Holds the screen's input state.
    // Remember preserves these values across recompositions.
    var isMaleSelected by remember { mutableStateOf(true) }
    var height by remember { mutableStateOf(160f) }
    var weight by remember { mutableStateOf(80) }
    var age by remember { mutableStateOf(30) }

    // Defines the screen structure and top navigation bar.
    Scaffold(
        containerColor = BackgroundApp,
        topBar = {
            TopAppBar(
                title = { Text("IMC Calculator") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = BackgroundApp,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                ),

                // Notifies the navigation system when the back icon is pressed.
                navigationIcon = {
                    IconButton(onClick = { onBackSelected() }) {
                        Icon(painter = painterResource(R.drawable.ic_back), contentDescription = "")
                    }
                })
        }) { paddingValues ->

        // Arranges the calculator components vertically.
        Column(
            Modifier
                .background(BackgroundApp)
                .padding(paddingValues)
                .fillMaxSize()
        ) {

            // State Hoisting: the parent owns the selection state,
            // while the child receives the value and reports user actions.
            GenderSelector(
                isMaleSelected = isMaleSelected,
                // Updates the state when a gender is selected.
                onGenderSelected = { isMaleSelected = it }
            )

            // Passes the current height and updates it
            // whenever the slider value changes.
            HeightSelector(height, { height = it })

            // Passes the current age and weight values
            // and handles increment and decrement events.
            CounterSelector(
                age = age,
                onPlusAgeSelected = { age++ },
                onMinusAgeSelected = { age-- },
                weight = weight,
                onPlusWeightSelected = { weight++ },
                onMinusWeightSelected = { weight-- }
            )

            // Uses the remaining available space to position
            // the calculate button at the bottom of the screen.
            Spacer(Modifier.weight(1f))
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp, bottom = 32.dp)
                    .height(72.dp),

                // Calculates the BMI and passes the result
                // to the navigation callback.
                onClick = {
                    val result: Float = calculateBmi(height, weight)
                    onResultSelected(result)
                },
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = PrimaryButton,
                    contentColor = Color.White
                )
            ) {
                Text("Calcular", fontSize = 28.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

// Calculates BMI using weight in kilograms
// and height converted from centimeters to meters.
// BMI formula: weight / height².
fun calculateBmi(
    height: Float,
    weight: Int
): Float {
    val heightInMeters = height / 100
    return weight / (heightInMeters * heightInMeters)
}