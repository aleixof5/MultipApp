package com.aleixof.multipapp.core

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.aleixof.multipapp.features.MenuScreen
import com.aleixof.multipapp.features.imc.ImcResultScreen
import com.aleixof.multipapp.features.imc.ImcScreen
import com.aleixof.multipapp.features.settings.SettingsScreen

@Composable
fun AppNavigation() {

    // Creates the navigation back stack with Menu as the initial destination.
    val backStack = rememberNavBackStack(Menu)

    // Displays the screen associated with the current navigation destination.
    NavDisplay(backStack = backStack, entryProvider = entryProvider {

        // Defines the main menu destination.
        entry<Menu> {
            // Navigates to the IMC screen by adding it to the back stack.
            MenuScreen(onImcSelected = { backStack.add(IMC) }, onSettingsSelected = { backStack.add(Settings)
            })
        }

        // Defines the IMC calculator destination.
        entry<IMC> {
            ImcScreen(

                // Navigates to the result screen and passes
                // the calculated BMI as a navigation argument.
                onResultSelected = { result -> backStack.add(IMCResult(result)) },

                // Removes the current destination to return
                // to the previous screen.
                onBackSelected = { backStack.removeLastOrNull() })
        }

        // Retrieves the BMI value from the navigation destination
        // and passes it to the result screen.
        entry<IMCResult> { data ->
            ImcResultScreen(data.result, onBackSelected = { backStack.removeLastOrNull() })
        }

        entry<Settings> {
            SettingsScreen(onBackSelected = { backStack.removeLastOrNull() } )
        }
    })
}