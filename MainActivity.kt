package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.data.model.ThemeMode
import com.example.ui.BhonduMainContainer
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.theme.BhonduTheme
import com.example.ui.viewmodel.BhonduViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: BhonduViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val themeMode by viewModel.themeMode.collectAsState()
            val isAuthenticated by viewModel.isAuthenticated.collectAsState()

            val isDark = when (themeMode) {
                ThemeMode.DARK -> true
                ThemeMode.LIGHT -> false
                ThemeMode.SYSTEM -> isSystemInDarkTheme()
            }

            var isSplashFinished by remember { mutableStateOf(false) }

            BhonduTheme(darkTheme = isDark) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    if (!isSplashFinished) {
                        SplashScreen(
                            onSplashFinished = { isSplashFinished = true }
                        )
                    } else if (!isAuthenticated) {
                        AuthScreen(
                            onLoginSuccess = {
                                viewModel.repository.login("sarkerpriya558@gmail.com", "password123")
                            },
                            onSignUp = { name, username, email, password ->
                                viewModel.repository.signUp(name, username, email, password)
                            }
                        )
                    } else {
                        BhonduMainContainer(
                            viewModel = viewModel,
                            onLogout = {
                                viewModel.repository.logout()
                            }
                        )
                    }
                }
            }
        }
    }
}
