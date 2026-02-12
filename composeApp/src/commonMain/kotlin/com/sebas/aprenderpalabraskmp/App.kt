package com.sebas.aprenderpalabraskmp

import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sebas.aprenderpalabraskmp.data.provideDataStore
import com.sebas.aprenderpalabraskmp.data.ThemePreferenceManager
import com.sebas.aprenderpalabraskmp.ui.navigation.AppNavigation
import com.sebas.aprenderpalabraskmp.ui.theme.AprenderPalabrasTheme
import com.sebas.aprenderpalabraskmp.viewmodels.ThemeViewModel

@Composable
fun App() {
    val dataStore = remember { provideDataStore() }
    val themePreferenceManager = remember { ThemePreferenceManager(dataStore) }
    
    val themeViewModel: ThemeViewModel = viewModel {
        ThemeViewModel(themePreferenceManager)
    }
    
    val isDarkMode by themeViewModel.isDarkMode

    AprenderPalabrasTheme(darkTheme = isDarkMode) {
        AppNavigation(themeViewModel = themeViewModel)
    }
}