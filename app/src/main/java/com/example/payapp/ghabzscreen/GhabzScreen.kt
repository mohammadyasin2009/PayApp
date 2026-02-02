package com.example.payapp.ghabzscreen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.payapp.navigation.Routes

@Composable
fun GhabzScreen(navController: NavController) {
    Column(modifier = Modifier.fillMaxSize().background(Color(0xFF0F0F0F))) {
        TopApp(navController)
        Column(modifier = Modifier.fillMaxSize() , horizontalAlignment = Alignment.CenterHorizontally , verticalArrangement = Arrangement.Center) {
            Button(
                onClick = {},
                modifier = Modifier.width(290.dp).height(80.dp)
                , shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF0EE592),
                    contentColor = Color.White
                )
            ) {
                Text("افزودن قبض +", style = MaterialTheme.typography.headlineLarge , fontWeight = FontWeight.W700)
            }
        }
    }

}

@Composable
private fun TopApp(navController: NavController){
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .background(Color(0xFF1A1A1A))
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize(),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.Bottom
        ) {
            Text(
                "اینترنت", color = Color.White,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.W400,
                modifier = Modifier.padding(end = 20.dp)
            )
            Icon(
                Icons.Default.ArrowForwardIos, null, tint = Color.White,
                modifier = Modifier.size(35.dp).offset(y = (-10).dp)
                    .clickable(onClick = { navController.navigate(Routes.HomeScreen) })
            )

        }
    }
}