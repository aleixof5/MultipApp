package com.aleixof.multipapp.core

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.aleixof.multipapp.features.MenuScreen
import com.aleixof.multipapp.features.imc.ImcScreen

@Composable
fun AppNavigation() {

    val backStack = rememberNavBackStack(Menu)

    // Displays the screen associated with the current navigation destination.
    NavDisplay(backStack = backStack, entryProvider = entryProvider {
        // Defines the main menu destination.
        entry<Menu> {
            // Navigates to the IMC screen by adding it to the back stack.
            MenuScreen(onImcSelected = { backStack.add(IMC) })
        }

        // Defines the IMC calculator destination.
        entry<IMC> {
            ImcScreen()
        }
    })
}