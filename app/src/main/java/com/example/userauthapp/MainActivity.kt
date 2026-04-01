package com.example.userauthapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

// 🔥 QUAN TRỌNG: import đúng
import androidx.compose.runtime.Composable

import androidx.navigation.compose.*
import com.example.userauthapp.navigation.Screen
import com.example.userauthapp.screens.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MyNavigation()
        }
    }
}

// 🔥 THIẾU import Composable sẽ lỗi ngay
@Composable
fun MyNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {

        composable(Screen.Login.route) {
            LoginScreen(navController)
        }

        composable(Screen.Register.route) {
            RegisterScreen(navController)
        }

        composable(Screen.Home.route) {
            HomeScreen(navController)
        }
    }
}