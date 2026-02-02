package com.example.payapp.payscreen

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.payapp.R
import com.example.payapp.navigation.Routes

@SuppressLint("Range")
@Composable
fun ThirdPayScreen(navController: NavController){
    Column(modifier = Modifier.fillMaxSize().background(Color(0xFF1A1A1A)).verticalScroll(rememberScrollState()
    )) {
        TopApp(navController)
        Column(modifier = Modifier.fillMaxSize().padding(20.dp).clip(RoundedCornerShape(10.dp))) {
            Resid()
            BottomApp(navController)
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
            Box(modifier = Modifier.fillMaxWidth()){
                Text("گزارش تراکنش", color = Color.White ,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.W600,
                    modifier = Modifier.align(Alignment.Center)
                )
                Icon(
                    Icons.Default.Share, null, tint = Color.White,
                    modifier = Modifier.size(35.dp).clickable(onClick = {navController.navigate(Routes.PayScreen)}).align(Alignment.CenterEnd)
                )
            }
        }
    }

    Divider(modifier = Modifier.fillMaxWidth().height(0.5.dp), color = Color.Black.copy(0.5f))

    Spacer(modifier = Modifier.height(5.dp))

}

@Composable
private fun Resid(){
    Box(modifier = Modifier.fillMaxWidth().height(620.dp).background(Color.White)) {
        Column(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier.fillMaxWidth().height(50.dp).background(
                    Color(0xFF3CAB3F)
                )
            ) {
                Text(
                    "تراکنش موفق",
                    fontWeight = FontWeight.W600,
                    modifier = Modifier.align(Alignment.Center),
                    color = Color.White,
                    style = MaterialTheme.typography.titleMedium
                )
            }
            Box(modifier = Modifier.fillMaxWidth()) {
                Text(
                    "انتقال وجه به کارت",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.W600,
                    modifier = Modifier.align(Alignment.Center).padding(top = 10.dp),
                    color = Color.Black
                )
            }
            Box(
                modifier = Modifier.fillMaxWidth().height(35.dp)
                    .background(Color(0xFFE3E3E3))
            ) {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "1400/06/14 11:47:54",
                        modifier = Modifier.padding(start = 5.dp),
                        fontWeight = FontWeight.W700
                    )
                    Text(
                        "تاریخ",
                        modifier = Modifier.padding(end = 10.dp),
                        fontWeight = FontWeight.W700
                    )
                }
            }
            Box(
                modifier = Modifier.fillMaxWidth().height(35.dp)
                    .background(Color.Transparent)
            ) {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row() {
                        Text(
                            "ریال",
                            modifier = Modifier.padding(start = 5.dp),
                            fontWeight = FontWeight.W700,
                            color = Color(0xFF3CAB3F)
                        )
                        Text(
                            price.text,
                            modifier = Modifier.padding(start = 5.dp),
                            fontWeight = FontWeight.W700,
                            color = Color(0xFF3CAB3F)
                        )
                    }
                    Text(
                        "مبلغ",
                        modifier = Modifier.padding(end = 10.dp),
                        fontWeight = FontWeight.W700
                    )
                }
            }
            Box(
                modifier = Modifier.fillMaxWidth().height(35.dp)
                    .background(Color(0xFFE3E3E3))
            ) {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row() {
                        Image(
                            painter = painterResource(R.drawable.saderatbank),
                            contentDescription = null,
                            modifier = Modifier.size(30.dp).padding(start = 5.dp)
                        )
                        Text(
                            startkard.text,
                            modifier = Modifier.padding(start = 5.dp),
                            fontWeight = FontWeight.W700
                        )
                    }
                    Text(
                        "کارت مبدا",
                        modifier = Modifier.padding(end = 10.dp),
                        fontWeight = FontWeight.W700
                    )
                }
            }
            Box(modifier = Modifier.fillMaxWidth().height(35.dp)) {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row() {
                        Image(
                            painter = painterResource(R.drawable.melatbank),
                            contentDescription = null,
                            modifier = Modifier.size(30.dp).padding(start = 5.dp)
                        )
                        Text(
                            finishkard.text,
                            modifier = Modifier.padding(start = 5.dp),
                            fontWeight = FontWeight.W700
                        )
                    }
                    Text(
                        "کارت مقصد",
                        modifier = Modifier.padding(end = 10.dp),
                        fontWeight = FontWeight.W700
                    )
                }
            }
            Box(
                modifier = Modifier.fillMaxWidth().height(35.dp)
                    .background(Color(0xFFE3E3E3))
            ) {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "امیرحسین رحیمی",
                        modifier = Modifier.padding(start = 5.dp),
                        fontWeight = FontWeight.W700
                    )
                    Text(
                        "بنام",
                        modifier = Modifier.padding(end = 10.dp),
                        fontWeight = FontWeight.W700
                    )
                }
            }
            Box(modifier = Modifier.fillMaxWidth().height(35.dp)) {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "037062510903",
                        modifier = Modifier.padding(start = 5.dp),
                        fontWeight = FontWeight.W700
                    )
                    Text(
                        "شماره ارجاع",
                        modifier = Modifier.padding(end = 10.dp),
                        fontWeight = FontWeight.W700
                    )
                }
            }
            Box(modifier = Modifier.fillMaxWidth().fillMaxHeight()) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Top,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        "شماره مرجع بانک : ۲۹۹۶۴۰",
                        color = Color.Black,
                        fontWeight = FontWeight.W600,
                        modifier = Modifier.padding(top = 5.dp)
                    )
                    Text(
                        "کد پیگیری بانک : ۶۲۸۸۷۴۵۸۴۶۵۳",
                        color = Color.Black,
                        fontWeight = FontWeight.W600
                    )
                    Text(
                        "اپلیکیشن آپ خرید آسان بلیت هواپیما از تمامی خطوط",
                        color = Color.Black,
                        fontWeight = FontWeight.W600
                    )
                    Text(
                        "هوایی با بهترین قیمت",
                        color = Color.Black,
                        fontWeight = FontWeight.W600
                    )
                    Box(modifier = Modifier.fillMaxSize()) {
                        Row(
                            modifier = Modifier.fillMaxSize(),
                            verticalAlignment = Alignment.Bottom,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Image(
                                painter = painterResource(R.drawable.melatbank),
                                contentDescription = null,
                                modifier = Modifier.size(40.dp).padding(bottom = 10.dp)
                            )
                            Image(
                                painter = painterResource(R.drawable.oplogo),
                                contentDescription = null,
                                modifier = Modifier.size(40.dp).padding(bottom = 10.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun BottomApp(navController: NavController){
    var checkbox by remember { mutableStateOf(false) }
    Box(modifier = Modifier.fillMaxWidth().height(60.dp)) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.End
        ) {
            Text(
                "افزودن کارت مقصد به ورودی های پرکاربرد",
                color = Color.White,
                modifier = Modifier.padding(end = 10.dp),
                fontWeight = FontWeight.W700,
                style = MaterialTheme.typography.titleMedium
            )
            Checkbox(
                checkbox,
                onCheckedChange = { checkbox = it },
                colors = CheckboxDefaults.colors(
                    checkedColor = Color(0xFF3CAB3F),
                    checkmarkColor = Color.Black,
                )
            )
        }
    }
    Button(
        onClick = {navController.navigate(Routes.HomeScreen)}, modifier = Modifier.fillMaxWidth().height(70.dp).padding(bottom = 10.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF737373),
            contentColor = Color.White
        ), shape = RectangleShape
    ) {
        Box(modifier = Modifier.fillMaxSize()){
            Text("بازگشت", color = Color.White , modifier = Modifier.align(Alignment.Center) , style = MaterialTheme.typography.titleMedium , fontWeight = FontWeight.W700)
            Row(modifier = Modifier.fillMaxSize() , verticalAlignment = Alignment.CenterVertically , horizontalArrangement = Arrangement.End) {
                Icon(imageVector = Icons.Default.Apps , contentDescription = null)
            }
        }
    }
}