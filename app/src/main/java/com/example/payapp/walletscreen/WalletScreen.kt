package com.example.payapp.walletscreen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.Wallet
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun WalletScreen(
    onBack: () -> Unit = {},
    onConfirm: () -> Unit = {}
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF2D2D2D))
    ) {

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            AppTop(onBack)

            Spacer(modifier = Modifier.height(32.dp))

            BodyApp(onConfirm)
        }
    }
}

@Composable
private fun BottomCircleButton(
    iconText: String,
    title: String
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {

        Box(
            modifier = Modifier
                .size(56.dp)
                .background(Color(0xFF00A86B), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = iconText,
                color = Color.White,
                style = MaterialTheme.typography.titleLarge , fontWeight = FontWeight.W500
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = title,
            color = Color.White,
            style = MaterialTheme.typography.titleLarge , fontWeight = FontWeight.W500
        )
    }
}


@Composable
private fun AppTop(onBack: () -> Unit){
    Box(modifier = Modifier
        .fillMaxWidth()
        .height(100.dp)
        .background(Color(0xFF2D2D2D))
        .padding(horizontal = 16.dp, vertical = 12.dp)){
        Row(
            modifier = Modifier
                .fillMaxSize(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.Wallet, null, tint = Color.White ,
                modifier = Modifier.size(35.dp))
            Row() {
                Text("کیف پول" , color = Color.White , fontWeight = FontWeight.W700
                    , style = MaterialTheme.typography.headlineSmall , modifier = Modifier.padding(end = 20.dp))
                Icon(Icons.Default.ArrowForwardIos, null, tint = Color.White ,
                    modifier = Modifier.size(35.dp).clickable(onClick = {onBack()})
                )
            }
        }
    }
    Divider(modifier = Modifier.fillMaxWidth().height(0.5.dp), color = Color.Black.copy(0.5f))
}

@Composable
private fun BodyApp(onConfirm: () -> Unit){
    Column(modifier = Modifier.fillMaxSize() , horizontalAlignment = Alignment.CenterHorizontally , verticalArrangement = Arrangement.Top) {

        Box(
            modifier = Modifier
                .size(260.dp)
                .background(Color(0xFFF2F2F2), shape = CircleShape),
            contentAlignment = Alignment.Center
        ) {

            Column(horizontalAlignment = Alignment.CenterHorizontally , verticalArrangement = Arrangement.Top) {
                Text(
                    text = "مبلغ",
                    color = Color.Gray,
                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .background(Color.DarkGray, CircleShape)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "ریال",
                    color = Color.Gray,
                    fontSize = 14.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onConfirm,
            modifier = Modifier
                .height(54.dp)
                .width(220.dp),
            shape = RoundedCornerShape(30.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFFF4A2D)
            )
        ) {
            Icon(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = null,
                tint = Color.White
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "تأیید مبلغ",
                color = Color.White,
                fontSize = 16.sp
            )
        }

    Spacer(modifier = Modifier.weight(1f))

        Divider(color = Color.LightGray, thickness = 1.dp)

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 15.dp )
                .padding(top = 5.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            BottomCircleButton("-", "برداشتن")
            BottomCircleButton("⇄", "انتقال")
            BottomCircleButton("+", "افزودن")
        }
    }
}