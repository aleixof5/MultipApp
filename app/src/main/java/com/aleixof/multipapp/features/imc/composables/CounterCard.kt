package com.aleixof.multipapp.features.imc.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aleixof.multipapp.ui.theme.BackgroundComponent
import com.aleixof.multipapp.ui.theme.ControlColor
import com.aleixof.multipapp.ui.theme.SecondaryText

// Displays independent age and weight counters.
// All state changes are handled by the parent composable.
@Composable
fun CounterSelector(
    age: Int,
    onPlusAgeSelected: () -> Unit,
    onMinusAgeSelected: () -> Unit,
    weight: Int,
    onPlusWeightSelected: () -> Unit,
    onMinusWeightSelected: () -> Unit
) {
    // Arranges both counter cards horizontally with consistent spacing.
    Row(
        Modifier
            .fillMaxWidth()
            .padding(16.dp), horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Reuses CounterCard to manage weight input.
        CounterCard(
            modifier = Modifier.weight(1f),
            title = "Peso",
            value = weight,
            onPlus = { onPlusWeightSelected() },
            onMinus = { onMinusWeightSelected() })

        // Reuses the same component to manage age input.
        CounterCard(
            modifier = Modifier.weight(1f),
            title = "Edad",
            value = age,
            onPlus = { onPlusAgeSelected() },
            onMinus = { onMinusAgeSelected() })
    }
}

// Reusable stateless counter component.
// Receives its current value and exposes increment
// and decrement events through callbacks.
@Composable
fun CounterCard(
    modifier: Modifier = Modifier,
    title: String,
    value: Int,
    onMinus: () -> Unit,
    onPlus: () -> Unit
) {

    Card(
        modifier.height(180.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = BackgroundComponent)
    ) {
        // Centers the title, current value and controls inside the card.
        Column(
            Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Converts the integer value into a string for display.
            Text(
                title, color = SecondaryText, fontSize = 18.sp
            )
            Spacer(
                Modifier.height(8.dp)
            )
            Text(
                value.toString(),
                fontSize = 48.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Spacer(Modifier.height(8.dp))
            // Arranges the increment and decrement controls horizontally.
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                // Delegates the decrement event to the parent composable.
                FloatingActionButton(
                    onClick = { onMinus() },
                    modifier = Modifier.size(52.dp),
                    shape = RoundedCornerShape(16.dp),
                    containerColor = ControlColor,
                    contentColor = Color.White
                    ) {
                    Text("-", fontSize = 32.sp)
                }
                // Delegates the increment event to the parent composable.
                FloatingActionButton(
                    onClick = { onPlus() },
                    modifier = Modifier.size(52.dp),
                    shape = RoundedCornerShape(16.dp),
                    containerColor = ControlColor,
                    contentColor = Color.White
                ) {
                    Text("+", fontSize = 32.sp)
                }
            }
        }
    }

}

// Previews the counter component using sample data
// without running the application.
@Preview
@Composable
fun CounterCardPreview() {
    CounterCard(
        modifier = Modifier.width(200.dp),
        title = "PESO",
        value = 80,
        onPlus = {},
        onMinus = {})
}