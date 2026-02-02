package com.example.payapp.buychargescreen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.payapp.navigation.Routes

var selectedTab by mutableStateOf(1)
@Composable
fun BuyChargeScreen(navController: NavController) {
    Column(modifier = Modifier.fillMaxSize()) {
        TopApp(navController)
        BodyApp()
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
            Text("خرید شارژ", color = Color.White ,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.W400,
                modifier = Modifier.padding(end = 20.dp)
            )
            Icon(
                Icons.Default.ArrowForwardIos, null, tint = Color.White,
                modifier = Modifier.size(35.dp).offset(y = (-10).dp).clickable(onClick = {navController.navigate(Routes.HomeScreen)})
            )
        }
    }
}

@Composable
private fun ItemsPanel(){
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(modifier = Modifier.fillMaxWidth(0.5f) , horizontalArrangement = Arrangement.Center) {
            Text(
                text = "رمز شارژ",
                color = if (selectedTab == 0) Color(0xFFFF5722) else Color.Gray,
                modifier = Modifier.clickable { selectedTab = 0 }
            )
        }
        Row(modifier = Modifier.fillMaxWidth() , horizontalArrangement = Arrangement.Center) {
            Text(
                text = "شارژ مستقیم",
                color = if (selectedTab == 1) Color(0xFFFF5722) else Color.Gray,
                modifier = Modifier.clickable { selectedTab = 1 }
            )
        }
    }

    Spacer(modifier = Modifier.height(6.dp))
}

@Composable
private fun BodyApp(){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1A1A1A))
            .imePadding()

    ) {
        var mobile by remember { mutableStateOf("") }
        ItemsPanel()
        Box(
            modifier = Modifier
                .height(2.dp)
                .fillMaxWidth(0.5f)
                .align(
                    if (selectedTab == 1) Alignment.End else Alignment.Start
                )
                .background(Color(0xFFFF5722))
        )
        Divider(modifier = Modifier.fillMaxWidth().height(0.5.dp), color = Color.Black.copy(0.5f))

        Spacer(modifier = Modifier.height(24.dp))

        Row(modifier = Modifier.fillMaxWidth() , verticalAlignment = Alignment.CenterVertically , horizontalArrangement = Arrangement.Center){
            Text(
                text = "شماره موبایل مورد نظر را وارد نمایید",
                color = Color.White,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.W700
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth().padding(start = 16.dp , end = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .height(56.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .border(1.dp, Color(0xFF3DDC97), RoundedCornerShape(14.dp))
                    .clickable { }
                    .padding(horizontal = 20.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("مخاطبین", color = Color(0xFF3DDC97))
            }

            Spacer(modifier = Modifier.width(12.dp))

            TextField(
                value = mobile,
                onValueChange = {
                    mobile = it.filter { c -> c.isDigit() }.take(11)
                },
                placeholder = {
                    Text("شماره موبایل", color = Color.Gray , style = TextStyle(textDirection = TextDirection.Rtl) , modifier = Modifier.fillMaxWidth())
                },
                modifier = Modifier
                    .weight(1f)
                    .height(56.dp),
                singleLine = true,
                textStyle = TextStyle(
                    textAlign = TextAlign.Right,
                    color = Color.White
                ),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFF1F1F1F),
                    unfocusedContainerColor = Color(0xFF1F1F1F),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White
                ),
                shape = RoundedCornerShape(14.dp)
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        ButtomApp()
    }
}

@Composable
private fun ButtomApp(){
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(70.dp)
            .padding(start = 16.dp , end = 16.dp , bottom = 16.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(
                Brush.horizontalGradient(
                    listOf(Color(0xFFFF7043), Color(0xFFFF5722))
                )
            )
            .clickable { },
        contentAlignment = Alignment.Center
    ) {
        Text("تایید", color = Color.White, fontSize = 20.sp , fontWeight = FontWeight.W600)
    }
}