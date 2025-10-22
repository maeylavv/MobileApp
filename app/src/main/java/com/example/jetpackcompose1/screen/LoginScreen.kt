package com.example.jetpackcompose1.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.jetpackcompose1.R

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    navController: NavHostController // 👈 add this so we can navigate back
) {
    val mainFont = FontFamily.SansSerif // You can replace with your custom font if added

    Surface(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFFAFAFF)) // soft pastel lilac
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // 🧸 Cute circular logo
            Image(
                painter = painterResource(id = R.drawable.plushie),
                contentDescription = "App Logo",
                modifier = Modifier
                    .size(130.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFFFE6F3))
                    .padding(16.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // 🌸 Title
            Text(
                text = "Welcome Back!",
                style = TextStyle(
                    fontSize = 32.sp,
                    fontFamily = mainFont,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF2E2E3A),
                    textAlign = TextAlign.Center
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "you’ve been missed 💖",
                style = TextStyle(
                    fontSize = 18.sp,
                    fontFamily = mainFont,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF7A7A8C),
                    textAlign = TextAlign.Center
                )
            )

            Spacer(modifier = Modifier.height(36.dp))

            Button(
                onClick = { /* TODO: Navigate to profile */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF9B8BFF))
            ) {
                Text(
                    text = "Go to Profile",
                    fontSize = 20.sp,
                    fontFamily = mainFont,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedButton(
                onClick = { /* TODO: Navigate to settings */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = Color(0xFF9B8BFF)
                ),
                border = ButtonDefaults.outlinedButtonBorder
            ) {
                Text(
                    text = "Settings",
                    fontSize = 20.sp,
                    fontFamily = mainFont,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // ⬅️ Back button (matches the style)
            TextButton(
                onClick = { navController.popBackStack() }, // 👈 navigate back to previous screen
            ) {
                Text(
                    text = "← Back to Home",
                    fontSize = 16.sp,
                    fontFamily = mainFont,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF9B8BFF)
                )
            }
        }
    }
}
