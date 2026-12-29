package com.aleixof.multipapp.core

import androidx.navigation3.runtime.NavKey

import kotlinx.serialization.Serializable

// Navigation keys identify the different destinations of the application.

// Serializable allows the navigation keys to be serialized and restored.
@Serializable
data object Menu: NavKey

@Serializable
data object IMC: NavKey