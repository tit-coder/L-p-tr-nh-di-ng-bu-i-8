package com.example.userauthapp.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.userauthapp.navigation.Screen
import com.google.firebase.auth.FirebaseAuth
import androidx.compose.ui.platform.LocalContext

@Composable
fun RegisterScreen(navController: NavController) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val auth = FirebaseAuth.getInstance()
    val context = LocalContext.current

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Create Account")

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(value = email, onValueChange = { email = it })
        OutlinedTextField(value = password, onValueChange = { password = it })

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            auth.createUserWithEmailAndPassword(email.trim(), password.trim())
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        Toast.makeText(context, "Thành công!", Toast.LENGTH_SHORT).show()
                        navController.popBackStack()
                    } else {
                        // Hiển thị lỗi chi tiết từ Firebase (Ví dụ: Email sai định dạng, mạng yếu...)
                        val errorMsg = task.exception?.message ?: "Lỗi không xác định"
                        Toast.makeText(context, "Lỗi: $errorMsg", Toast.LENGTH_LONG).show()
                    }
                }
        }) {
            Text("Sign Up")
        }
    }
}