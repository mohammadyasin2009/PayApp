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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCard
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.KeyboardArrowLeft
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
fun PayScreen(navController: NavController) {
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
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Default.Description, null, tint = Color.White,
                modifier = Modifier.size(35.dp).clickable(onClick = {})
            )
            Text("کارت به کارت", color = Color.White ,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.W600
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
                onClick = { navController.navigate(Routes.SecandPayScreen)}, modifier = Modifier.clip(RoundedCornerShape(5.dp)).fillMaxWidth().height(45.dp).border(width = 2.dp, color = Color.Transparent,RoundedCornerShape(2.dp)),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFD582E),
                    contentColor = Color.White
                ) , shape = RoundedCornerShape(10.dp)) {
                Text("مرحله بعد", fontWeight = FontWeight.W700 , style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}

var startkard by mutableStateOf(TextFieldValue("", selection = TextRange(0)))
var finishkard by mutableStateOf(TextFieldValue(text = "", selection = TextRange(0)))
var price by mutableStateOf(TextFieldValue(text = "", selection = TextRange(0)))
var discription by mutableStateOf("")
@Composable
private fun BodyApp(){

    Column(modifier = Modifier.fillMaxSize().padding(10.dp).verticalScroll(rememberScrollState())) {
        TextField(
            label = {Text("کارت مبدا", color = Color.White, modifier = Modifier.fillMaxWidth(),
                style = TextStyle(textDirection = TextDirection.Rtl, textAlign = TextAlign.Right) , fontWeight = FontWeight.W700)},
            value = startkard,
            onValueChange = {input ->
                val digits = input.text.filter { it.isDigit() }.take(16)
                val formatted = digits.chunked(4).joinToString("-")
                startkard = TextFieldValue(
                    text = formatted,
                    selection = TextRange(formatted.length)
                )},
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
                if(startkard.text != "") Icon(imageVector = Icons.Default.Clear,contentDescription = null, modifier = Modifier.clickable(onClick = {startkard = TextFieldValue(text = "", selection = TextRange(0))}))
            }, trailingIcon = {
                if(startkard.text != "") Image(painter = painterResource(R.drawable.saderatbank) , contentDescription = null , modifier = Modifier.size(55.dp))
            }
        )
        TextField(
            label = {Text("کارت مقصد", color = Color.White, modifier = Modifier.fillMaxWidth(),
                style = TextStyle(textDirection = TextDirection.Rtl, textAlign = TextAlign.Right) , fontWeight = FontWeight.W700)},
            value = finishkard,
            onValueChange = {input ->
                val digits = input.text.filter { it.isDigit() }.take(16)
                val formatted = digits.chunked(4).joinToString("-")
                finishkard = TextFieldValue(
                    text = formatted,
                    selection = TextRange(formatted.length)
                )},
            modifier = Modifier.fillMaxWidth().padding(top = 15.dp).height(60.dp)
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
                if(finishkard.text != "") Icon(imageVector = Icons.Default.Clear,contentDescription = null, modifier = Modifier.clickable(onClick = {finishkard = TextFieldValue(text = "", selection = TextRange(0))}))
            }, trailingIcon = {
                if(finishkard.text != "") Image(painter = painterResource(R.drawable.melatbank) , contentDescription = null , modifier = Modifier.size(40.dp))
            }
        )
        TextField(
            label = {Text("مبلغ (ریال)", color = Color.White, modifier = Modifier.fillMaxWidth(),
                style = TextStyle(textDirection = TextDirection.Rtl, textAlign = TextAlign.Right) , fontWeight = FontWeight.W700)},
            value = price,
            onValueChange = {input ->
                val digits = input.text.filter { it.isDigit() }
                val formatted = digits.reversed().chunked(3).joinToString(",").reversed()
                price = TextFieldValue(
                    text = formatted,
                    selection = TextRange(formatted.length)
                )},
            modifier = Modifier.fillMaxWidth().padding(top = 15.dp).height(60.dp)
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
                if(price.text != "") Icon(imageVector = Icons.Default.Clear,contentDescription = null, modifier = Modifier.clickable(onClick = {price = TextFieldValue(text = "", selection = TextRange(0))}))
            }, trailingIcon = {
                if(price.text != "") Image(painter = painterResource(R.drawable.saderatbank) , contentDescription = null , modifier = Modifier.size(60.dp))
            }
        )
        val digits = price.text.filter { it.isDigit() }
        if(digits != ""){
            val amoutman = digits.toInt() / 10
            val lasttoman = amoutman.toString().reversed().chunked(3).joinToString(",").reversed()
            Text("$lasttoman تومان  ", modifier = Modifier.fillMaxWidth().padding(top = 10.dp) , color = Color(0xFFFF9800),
                style = TextStyle(textAlign = TextAlign.Right , textDirection = TextDirection.Rtl)
            )
        }
        TextField(
            label = {Text("توضیحات (اختیاری)", color = Color.White, modifier = Modifier.fillMaxWidth(),
                style = TextStyle(textDirection = TextDirection.Rtl, textAlign = TextAlign.Right) , fontWeight = FontWeight.W700)},
            value = discription,
            onValueChange = {discription = it},
            modifier = Modifier.fillMaxWidth().padding(top = 15.dp).height(60.dp)
                .clip(RoundedCornerShape(10.dp)),
            textStyle = TextStyle(
                textAlign = TextAlign.Right,
                textDirection = TextDirection.Rtl
            ), colors = TextFieldDefaults.colors(
                unfocusedContainerColor = Color.Black.copy(0.3f),
                focusedContainerColor = Color.Black.copy(0.3f),
                unfocusedIndicatorColor = Color.Black,
                focusedIndicatorColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedTextColor = Color.White
            ), maxLines = 1,leadingIcon = {
                if(discription != "") Icon(imageVector = Icons.Default.Clear,contentDescription = null, modifier = Modifier.clickable(onClick = {discription = ""}))
            }
        )
        Button(
            onClick = {}, modifier = Modifier.fillMaxWidth().padding(top = 20.dp).height(55.dp)
                .clip(RoundedCornerShape(20.dp)).border(0.5.dp, color = Color.White, shape = RoundedCornerShape(20.dp)),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = Color.White
            )
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.End
            ) {
                Box(modifier = Modifier.fillMaxWidth()){
                    Icon(imageVector = Icons.Default.KeyboardArrowLeft,contentDescription = null, modifier = Modifier.align(Alignment.CenterStart))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.End
                    ){
                        Text("مشاهده بانک های مبدا تحت پوشش", modifier = Modifier.padding(end = 10.dp), fontWeight = FontWeight.W500)
                        Icon(imageVector = Icons.Default.AddCard,contentDescription = null)
                    }
                }
            }
        }
    }
}