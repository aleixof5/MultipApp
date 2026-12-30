package com.aleixof.multipapp.features.imc.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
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

// Stateless UI component that displays the current height.
// Receives its value from the parent and reports changes through a callback.
@Composable
fun HeightSelector(height:Float, onHeightChange:(Float) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .height(180.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = BackgroundComponent)
    ) {
        // Centers the content vertically and horizontally.
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Altura", fontSize = 18.sp, color = SecondaryText)

            // Converts the Float value to an integer for display.
            // The original Float value remains available for calculations.
            Text("${height.toInt()} cm", fontSize = 48.sp, fontWeight = FontWeight.Bold, color = Color.White)

            // Allows the user to select a height within a predefined range.
            Slider(
                value = height,
                // Notifies the parent whenever the slider value changes.
                onValueChange = {onHeightChange(it)},
                // Defines the minimum and maximum height in centimeters.
                valueRange = 120f..220f,
                // Customizes the slider appearance.
                colors = SliderDefaults.colors(
                    thumbColor = ControlColor,
                    activeTrackColor = ControlColor,
                    inactiveTrackColor = Color.White.copy(alpha = 0.25f)
                )
            )

        }

    }

}

// Previews the height selector using a sample height value.
@Preview
@Composable
fun HeightSelectorPreview() {
    HeightSelector(193f, {})
}