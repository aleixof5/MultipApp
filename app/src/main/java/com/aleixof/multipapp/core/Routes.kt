package com.aleixof.multipapp.core

import androidx.navigation3.runtime.NavKey

import kotlinx.serialization.Serializable

// Navigation keys identify the different destinations of the application.
// @Serializable allows navigation keys to be serialized and restored.

// Main menu destination without navigation arguments.
@Serializable
data object Menu: NavKey

// IMC calculator destination without navigation arguments.
@Serializable
data object IMC: NavKey

// Result destination that receives the calculated BMI value.
@Serializable
data class IMCResult(val result: Float): NavKey

@Serializable
data object Settings: NavKey