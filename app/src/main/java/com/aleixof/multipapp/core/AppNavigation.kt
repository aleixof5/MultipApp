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

    NavDisplay(backStack = backStack, entryProvider = entryProvider {
        entry<Menu> {
            MenuScreen(onImcSelected = { backStack.add(IMC) })
        }

        entry<IMC> {
            ImcScreen()
        }
    })
}