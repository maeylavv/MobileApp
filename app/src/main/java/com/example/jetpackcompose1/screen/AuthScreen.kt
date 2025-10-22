package com.example.jetpackcompose1.screen

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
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
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.res.painterResource


@Composable
fun AuthScreen(
    modifier: Modifier = Modifier,
    navController: NavHostController
) {
    val mainFont = FontFamily.SansSerif

    val infiniteTransition = rememberInfiniteTransition(label = "floatTransition")

    val floatY1 by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 40f,
        animationSpec = infiniteRepeatable(
            animation = tween(4000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "floatY1"
    )

    val floatY2 by infiniteTransition.animateFloat(
        initialValue = -30f,
        targetValue = 30f,
        animationSpec = infiniteRepeatable(
            animation = tween(5000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "floatY2"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFFF0F5),
                        Color(0xFFFFE6F3),
                        Color(0xFFFFF8FA)
                    )
                )
            )
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val butterflyColor = Color(0xFFFFCDE4).copy(alpha = 0.25f)
            drawCircle(butterflyColor, radius = 180f, center = Offset(180f, 250f))
            drawCircle(butterflyColor, radius = 130f, center = Offset(700f, 400f))
            drawCircle(butterflyColor, radius = 200f, center = Offset(300f, 900f))
        }

        Image(
            painter = painterResource(id = R.drawable.butterfly),
            contentDescription = null,
            modifier = Modifier
                .offset(x = 50.dp, y = (100 + floatY1).dp)
                .size(60.dp)
                .alpha(0.7f)
        )

        Image(
            painter = painterResource(id = R.drawable.butterfly),
            contentDescription = null,
            modifier = Modifier
                .offset(x = 280.dp, y = (500 + floatY2).dp)
                .size(50.dp)
                .alpha(0.5f)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Image(
                painter = painterResource(id = R.drawable.plushie),
                contentDescription = "Cute Plushie",
                modifier = Modifier
                    .fillMaxWidth(0.7f)
                    .height(220.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "PlushiePal",
                style = TextStyle(
                    fontSize = 36.sp,
                    fontFamily = mainFont,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF2E2E3A),
                    textAlign = TextAlign.Center
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "collect. cuddle. vibe.",
                style = TextStyle(
                    fontSize = 18.sp,
                    fontFamily = mainFont,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF7A7A8C),
                    textAlign = TextAlign.Center
                )
            )

            Spacer(modifier = Modifier.height(40.dp))

            Button(
                onClick = { navController.navigate("login") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFBFA2FF))
            ) {
                Text(
                    text = "Login",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { navController.navigate("signup") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFA6C9))
            ) {
                Text(
                    text = "Sign Up",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )
            }
        }
    }
}
