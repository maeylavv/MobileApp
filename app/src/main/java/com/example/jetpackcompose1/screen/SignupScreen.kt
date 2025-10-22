package com.example.jetpackcompose1.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignupScreen(
    modifier: Modifier = Modifier,
    navController: NavHostController
) {
    val mainFont = FontFamily.SansSerif
    val snackState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    // 🧸 User input states
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Scaffold(
        snackbarHost = { SnackbarHost(snackState) }
    ) { padding ->

        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(padding)
                .padding(32.dp)
                .background(Color(0xFFFDFDFF)),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Create Account",
                style = TextStyle(
                    fontSize = 32.sp,
                    fontFamily = mainFont,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF2E2E3A)
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "join the plushie world 🧸💖",
                style = TextStyle(
                    fontSize = 16.sp,
                    fontFamily = mainFont,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF7A7A8C)
                )
            )

            Spacer(modifier = Modifier.height(32.dp))

            // ✏️ Name field
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Name") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFFFFA6C9),
                    focusedLabelColor = Color(0xFFFFA6C9)
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFFFFA6C9),
                    focusedLabelColor = Color(0xFFFFA6C9)
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFFFFA6C9),
                    focusedLabelColor = Color(0xFFFFA6C9)
                ),
                visualTransformation = PasswordVisualTransformation()
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {
                    coroutineScope.launch {
                        snackState.showSnackbar("Signed up successfully 🎉")
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFA6C9))
            ) {
                Text(
                    text = "Sign Up",
                    fontSize = 20.sp,
                    fontFamily = mainFont,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            TextButton(onClick = { navController.popBackStack() }) {
                Text(
                    text = "← Back to Home",
                    fontSize = 16.sp,
                    fontFamily = mainFont,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFFFFA6C9)
                )
            }
        }
    }
}
