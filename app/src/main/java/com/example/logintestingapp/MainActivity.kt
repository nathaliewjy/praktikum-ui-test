package com.example.logintestingapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.logintestingapp.data.FakeAuthRepository
import com.example.logintestingapp.ui.login.LoginScreen
import com.example.logintestingapp.ui.login.LoginViewModel
import com.example.logintestingapp.ui.theme.LoginTestingAppTheme

class MainActivity : ComponentActivity() {

    private val viewModel = LoginViewModel(authRepository = FakeAuthRepository())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LoginTestingAppTheme {
                LoginScreen(
                    uiState = viewModel.uiState,
                    onUsernameChange = { viewModel.onUsernameChange(it) },
                    onPasswordChange = { viewModel.onPasswordChange(it) },
                    onLoginClick = { viewModel.login() }
                )
            }
        }
    }
}