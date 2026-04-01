package com.example.userauthapp.screens


import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.userauthapp.navigation.Screen
import com.google.firebase.auth.FirebaseAuth

@Composable
fun HomeScreen(navController: NavController) {

    val auth = FirebaseAuth.getInstance()
    val user = auth.currentUser

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Welcome Home 🎉")

        Spacer(modifier = Modifier.height(10.dp))

        Text("Email: ${user?.email}")

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            // 👉 SIGN OUT
            auth.signOut()

            navController.navigate(Screen.Login.route) {
                popUpTo(Screen.Home.route) { inclusive = true }
            }
        }) {
            Text("Sign Out")
        }
    }
}