package com.example.payapp.payscreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.material.icons.filled.ArrowForward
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
import androidx.compose.runtime.remember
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

@Composable
fun SecandPayScreen(navController: NavController){
    Column(
        modifier = Modifier.fillMaxSize().background(Color(0xFF1A1A1A)).verticalScroll(rememberScrollState())
    ){
        TopApp(navController = navController)

        Box(
            modifier = Modifier.fillMaxWidth().padding(top = 10.dp , start = 15.dp, end = 15.dp)
                .height(140.dp).background(Color.Transparent ,RoundedCornerShape(10.dp))
                .border(width = 1.dp, color = Color.White.copy(0.3f) , shape = RoundedCornerShape(10.dp))
        ){
            Column(modifier = Modifier.fillMaxSize().padding(10.dp)){
                Row(modifier = Modifier.fillMaxWidth().fillMaxHeight(0.5f)) {
                    Box(modifier = Modifier.fillMaxWidth() , contentAlignment = Alignment.CenterEnd){
                        Row() {
                            Column() {
                                Text("از مبدا" , color = Color.White , modifier = Modifier.offset(x = 37.dp))
                                Text("بانک صادرات" , color = Color.White)
                            }
                            Image(painter = painterResource(R.drawable.saderatbank),contentDescription = null)
                        }
                        Row() {
                            Box(modifier = Modifier.fillMaxWidth()){
                                Text(startkard.text , modifier = Modifier.align(Alignment.CenterStart), color = Color.White)
                            }
                        }
                    }
                }
                Row(modifier = Modifier.fillMaxWidth().fillMaxHeight()) {
                    Box(modifier = Modifier.fillMaxWidth() , contentAlignment = Alignment.CenterEnd){
                        Row() {
                            Column() {
                                Text("به مقصد" , color = Color.White)
                                Text("بانک ملت" , color = Color.White , modifier = Modifier.offset(x = (-5).dp))
                            }
                            Image(painter = painterResource(R.drawable.melatbank),contentDescription = null, modifier = Modifier.size(50.dp).padding(top = 9.dp))
                        }
                        Row() {
                            Box(modifier = Modifier.fillMaxWidth()){
                                Text(finishkard.text , modifier = Modifier.align(Alignment.CenterStart), color = Color.White)
                            }
                        }
                    }
                }
            }

            Box(modifier = Modifier.fillMaxSize()){
                Divider(modifier = Modifier.fillMaxWidth().height(1.dp).align(Alignment.Center), color = Color.White.copy(0.3f))
            }
        }
        AppBody()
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
            verticalAlignment = Alignment.Bottom
        ) {
            Text("کارت به کارت", color = Color.White ,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.W600,
                modifier = Modifier.padding(end = 15.dp)
            )
            Icon(
                Icons.Default.ArrowForwardIos, null, tint = Color.White,
                modifier = Modifier.size(35.dp).offset(y = (-10).dp).clickable(onClick = {navController.navigate(Routes.PayScreen)})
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
                onClick = { navController.navigate(Routes.ThirdPayScreen)}, modifier = Modifier.clip(RoundedCornerShape(5.dp)).fillMaxWidth().height(45.dp).border(width = 2.dp, color = Color.Transparent,RoundedCornerShape(2.dp)),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFD582E),
                    contentColor = Color.White
                ) , shape = RoundedCornerShape(10.dp)) {
                Text("انتقال", fontWeight = FontWeight.W700 , style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}

@Composable
private fun AppBody(){
    var password by remember {mutableStateOf(TextFieldValue("", selection = TextRange(0)))}
    var cvv2 by remember {mutableStateOf(TextFieldValue("", selection = TextRange(0)))}
    var year by remember {mutableStateOf("")}
    Column() {
        Row(modifier = Modifier.fillMaxWidth().padding(top = 10.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center){
            Text(" ریال" , color = Color(0xFFFF9800), style = MaterialTheme.typography.headlineSmall , fontWeight = FontWeight.W600)
            Text(price.text, color = Color(0xFFFF9800), style = MaterialTheme.typography.headlineSmall , fontWeight = FontWeight.W600, modifier = Modifier.padding(end = 5.dp, start = 2.dp))
            Text(": مبلغ انتقال" , color = Color.White)
        }
        Column(modifier = Modifier.fillMaxWidth().padding(10.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
            Text("سقف کارت به کارت با آپ در تمامی بانک ها,10 ملیون تومان", color = Color.Yellow.copy(0.6f))
            Text("شده هست", color = Color.Yellow.copy(0.6f))
        }
        Row(modifier = Modifier.fillMaxWidth().padding(10.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.End) {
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
                value = password,
                onValueChange = {password = it},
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