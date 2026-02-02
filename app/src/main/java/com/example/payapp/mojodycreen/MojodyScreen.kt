package com.example.payapp.mojodycreen

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.AutoMode
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.payapp.R
import com.example.payapp.navigation.Routes

var Mojody by mutableStateOf(TextFieldValue("", selection = TextRange(0)))
var ramzpoya by mutableStateOf(TextFieldValue(text = "", selection = TextRange(0)))
var cvv2 by mutableStateOf(TextFieldValue(text = "", selection = TextRange(0)))
var year by mutableStateOf("")

@Composable
fun MojodyScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize().background(Color(0xFF1A1A1A))
    ) {
        TopApp(navController)
        BodyApp()
    }
    BottomApp(navController)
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
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("موجودی کارت", color = Color.White ,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.W600, modifier = Modifier.padding(end = 40.dp)
            )
            Icon(
                Icons.Default.ArrowForwardIos, null, tint = Color.White,
                modifier = Modifier.size(35.dp).clickable(onClick = {navController.navigate(Routes.HomeScreen)})
            )
        }
    }
    Divider(modifier = Modifier.fillMaxWidth().height(0.5.dp), color = Color.Black.copy(0.5f))
    Spacer(modifier = Modifier.height(5.dp))
}
@Composable
private fun BottomApp(navController: NavController){
    Box(modifier = Modifier.fillMaxSize().imePadding(), contentAlignment = Alignment.BottomCenter) {
        Box(modifier = Modifier.fillMaxWidth().padding(top = 20.dp, bottom = 5.dp , end = 10.dp, start = 10.dp).height(60.dp).background(Color(0xFF1A1A1A)),
            contentAlignment = Alignment.Center){
            Button(
                onClick = {}, modifier = Modifier.clip(RoundedCornerShape(5.dp)).fillMaxWidth().height(45.dp).border(width = 2.dp, color = Color.Transparent,RoundedCornerShape(2.dp)),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFD582E),
                    contentColor = Color.White
                ) , shape = RoundedCornerShape(10.dp)) {
                Text("استعلام", fontWeight = FontWeight.W700 , style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}

@Composable
private fun BodyApp() {

    Column(
        modifier = Modifier.fillMaxSize().padding(10.dp).verticalScroll(rememberScrollState())
    ) {
        TextField(
            label = {
                Text(
                    "شماره کارت", color = Color.White, modifier = Modifier.fillMaxWidth(),
                    style = TextStyle(
                        textDirection = TextDirection.Rtl,
                        textAlign = TextAlign.Right
                    ), fontWeight = FontWeight.W700
                )
            },
            value = Mojody,
            onValueChange = { input ->
                val digits = input.text.filter { it.isDigit() }.take(16)
                val formatted = digits.chunked(4).joinToString("-")
                Mojody = TextFieldValue(
                    text = formatted,
                    selection = TextRange(formatted.length)
                )
            },
            modifier = Modifier.fillMaxWidth().height(60.dp)
                .clip(RoundedCornerShape(10.dp)),
            textStyle = TextStyle(
                textAlign = TextAlign.Right,
                textDirection = TextDirection.Ltr
            ), colors = TextFieldDefaults.colors(
                unfocusedContainerColor = Color.Black.copy(0.3f),
                focusedContainerColor = Color.Black.copy(0.3f),
                unfocusedIndicatorColor = Color.Black,
                focusedIndicatorColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedTextColor = Color.White
            ), keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Number
            ), leadingIcon = {
                if (Mojody.text != "") Icon(
                    imageVector = Icons.Default.Clear,
                    contentDescription = null,
                    modifier = Modifier.clickable(onClick = {
                        Mojody = TextFieldValue(text = "", selection = TextRange(0))
                    })
                )
            }, trailingIcon = {
                if (Mojody.text != "") Image(
                    painter = painterResource(R.drawable.saderatbank),
                    contentDescription = null,
                    modifier = Modifier.size(55.dp)
                )
            }
        )
        Row(modifier = Modifier.fillMaxWidth().padding(top = 10.dp , bottom = 10.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.End) {
            Button(
                modifier = Modifier.fillMaxWidth(0.25f).padding(end = 10.dp).height(57.dp)
                , onClick = {} , colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3B8A41)
                    , contentColor = Color.White), shape = RoundedCornerShape(10.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically , horizontalArrangement = Arrangement.Start) {
                    Icon(
                        imageVector = Icons.Default.AutoMode,contentDescription = null,
                        modifier = Modifier.size(21.dp).padding(end = 3.dp), tint = Color(0xFFFFFFFF)
                    )
                    Column() {
                        Text("رمز", color = Color.White , fontWeight = FontWeight.W400)
                        Text("پویا" , color = Color.White, modifier = Modifier.offset(y = (-3).dp) , fontWeight = FontWeight.W400)
                    }
                }
            }
            TextField(
                label = {Text("رمز پویا", color = Color.White, modifier = Modifier.fillMaxWidth(),
                    style = TextStyle(textDirection = TextDirection.Rtl, textAlign = TextAlign.Right) , fontWeight = FontWeight.W700)},
                value = ramzpoya,
                onValueChange = {ramzpoya = it},
                modifier = Modifier.fillMaxWidth().height(60.dp)
                    .clip(RoundedCornerShape(10.dp)),
                textStyle = TextStyle(
                    textAlign = TextAlign.Right,
                    textDirection = TextDirection.Ltr
                ), colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = Color.Black.copy(0.3f),
                    focusedContainerColor = Color.Black.copy(0.3f),
                    unfocusedIndicatorColor = Color.Black,
                    focusedIndicatorColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedTextColor = Color.White
                ), keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Number
                ),leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.ContentCopy,contentDescription = null,
                        modifier = Modifier.clickable{}, tint = Color(0xFF26A12C).copy(0.5f))
                }
            )
        }
        TextField(
            label = {Text("CVV2", color = Color.White, modifier = Modifier.fillMaxWidth(),
                style = TextStyle(textDirection = TextDirection.Rtl, textAlign = TextAlign.Right) , fontWeight = FontWeight.W700)},
            value = cvv2,
            onValueChange = {cvv2 = it},
            modifier = Modifier.fillMaxWidth().height(60.dp)
                .clip(RoundedCornerShape(10.dp)),
            textStyle = TextStyle(
                textAlign = TextAlign.Right,
                textDirection = TextDirection.Ltr
            ), colors = TextFieldDefaults.colors(
                unfocusedContainerColor = Color.Black.copy(0.3f),
                focusedContainerColor = Color.Black.copy(0.3f),
                unfocusedIndicatorColor = Color.Black,
                focusedIndicatorColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedTextColor = Color.White
            ), keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Number
            ),leadingIcon = {
                Icon(
                    imageVector = Icons.Default.ContentCopy,contentDescription = null,
                    modifier = Modifier.clickable{}, tint = Color(0xFF26A12C).copy(0.5f))
            }
        )
        TextField(
            label = {Text("تاریخ انقضا", color = Color.White, modifier = Modifier.fillMaxWidth(),
                style = TextStyle(textDirection = TextDirection.Rtl, textAlign = TextAlign.Right) , fontWeight = FontWeight.W700)},
            value = year,
            onValueChange = {input ->
                val digit = input.filter { it.isDigit() }.take(4)
                val format = when{
                    digit.length <= 2 -> digit
                    else -> digit.take(2) + "/" + digit.drop(2)
                }
                year = format
            },
            modifier = Modifier.fillMaxWidth().padding(top = 10.dp).height(60.dp)
                .clip(RoundedCornerShape(10.dp)),
            textStyle = TextStyle(
                textAlign = TextAlign.Right,
                textDirection = TextDirection.Ltr
            ), colors = TextFieldDefaults.colors(
                unfocusedContainerColor = Color.Black.copy(0.3f),
                focusedContainerColor = Color.Black.copy(0.3f),
                unfocusedIndicatorColor = Color.Black,
                focusedIndicatorColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedTextColor = Color.White,
                unfocusedPlaceholderColor = Color.White,
                focusedPlaceholderColor = Color.White
            ), keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Number
            ),leadingIcon = {
                if(year != ""){
                    Icon(
                        imageVector = Icons.Default.Clear,contentDescription = null,
                        modifier = Modifier.clickable{year = ""}, tint = Color(0xFFFFFFFF).copy(0.5f))
                }

            }, placeholder = {Text("ماه/ سال", color = Color.White, modifier = Modifier.fillMaxWidth(),
                style = TextStyle(textDirection = TextDirection.Rtl, textAlign = TextAlign.Right) , fontWeight = FontWeight.W700)}
        )
    }
}