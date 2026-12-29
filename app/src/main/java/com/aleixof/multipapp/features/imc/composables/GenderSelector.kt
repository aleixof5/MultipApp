package com.aleixof.multipapp.features.imc.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aleixof.multipapp.ui.theme.SelectedCard
import com.aleixof.multipapp.ui.theme.UnselectedCard

// Displays two selectable gender cards.
// The selection state is managed by the parent composable.
@Preview
@Composable
fun GenderSelector(
    isMaleSelected: Boolean = true,
    onGenderSelected: (Boolean) -> Unit = {}
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Both cards use the same weight to share the available width equally.
        GenderCard(
            Modifier.weight(1f),
            gender = "Hombre",
            symbol = "♂",
            isSelected = isMaleSelected,
            // Notifies the parent that male has been selected.
            onClick = { onGenderSelected(true) }
        )
        GenderCard(
            Modifier.weight(1f),
            gender = "Mujer",
            symbol = "♀",
            // Inverts the selection state to keep only one card selected.
            isSelected = !isMaleSelected,
            // Notifies the parent that female has been selected.
            onClick = { onGenderSelected(false) }
        )
    }

}


// Reusable UI component that represents a selectable gender card.
// Its appearance and behavior are controlled through parameters.
@Preview
@Composable
fun GenderCard(
    modifier: Modifier = Modifier,
    isSelected: Boolean = true,
    gender: String = "",
    symbol: String = "",
    onClick: () -> Unit = {}
) {

    // Determines the background color based on the selection state.
    val containerColor = if (isSelected) {
        SelectedCard
    } else {
        UnselectedCard
    }

    Card(
        modifier = modifier
            .height(160.dp)
            // Delegates the click event to the parent composable.
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = containerColor,
            contentColor = Color.White
        )
    ) {
        // Centers the symbol and gender label inside the card.
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(symbol, fontSize = 64.sp, fontWeight = FontWeight.ExtraBold)
            Text(gender, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
    }
}