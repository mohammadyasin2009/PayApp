package com.example.payapp.homescreen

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.payapp.R
import com.example.payapp.navigation.Routes
import com.example.payapp.panel.Panel
import com.example.payapp.panel.TopPage_ViewModel

@Composable
fun HomeScreen(toppageViewmodel: TopPage_ViewModel,navController: NavController) {
    val scrollState = rememberScrollState()

    Column(modifier = Modifier.fillMaxSize()) {
        AppTop(toppageViewmodel)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF0F0F0F))
                .verticalScroll(scrollState)
                .padding(bottom = 24.dp)
        ) {

            Spacer(Modifier.height(32.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .clickable(onClick = {navController.navigate(Routes.WalletScreen)})
                    .background(Color(0xFF2D2D2D), RoundedCornerShape(24.dp))
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.ArrowBack, null, tint = Color.White)
                Spacer(Modifier.weight(1f))
                Text("کیف پول", color = Color.White, fontSize = 16.sp)
                Spacer(Modifier.width(8.dp))
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .background(Color(0xFFE74C3C), RoundedCornerShape(8.dp))
                )
            }

            Spacer(Modifier.height(16.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .padding(horizontal = 16.dp)
                    .background(Color(0xFF2D2D2D), RoundedCornerShape(20.dp)),
                contentAlignment = Alignment.Center
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    repeat(3) {
                        Box(
                            Modifier
                                .size(8.dp)
                                .background(Color.Gray, CircleShape)
                        )
                    }
                }
            }

            Spacer(Modifier.height(24.dp))

            AppBoddy(navController)

            Spacer(Modifier.height(32.dp))

            AppButtom(navController)
        }
    }
    if(toppageViewmodel.panel){
        Box(modifier = Modifier.fillMaxSize().background(Color.Black.copy(0.8f))
            .clickable(onClick = {toppageViewmodel.Panel()})){
        }
        Box(){
            Panel(toppageViewmodel = toppageViewmodel, navController = navController)
        }
    }

}



@Composable
private fun IconsNeeds(title: String){
    if(title == "قبض‌های من"){
        Image(painter = painterResource(R.drawable.ghabzha),contentDescription = null)
    }
    if(title == "موجودی کارت"){
        Image(painter = painterResource(R.drawable.mojody),contentDescription = null)
    }
    if(title == "چک صیادی"){
        Image(painter = painterResource(R.drawable.check),contentDescription = null)
    }
    if(title == "خدمات گردشگری"){
        Image(painter = painterResource(R.drawable.gardeshgary),contentDescription = null)
    }
    if(title == "فروشگاه"){
        Image(painter = painterResource(R.drawable.foroshgah),contentDescription = null)
    }
    if(title == "بیمه"){
        Image(painter = painterResource(R.drawable.bime),contentDescription = null)
    }
    if(title == "سرمایه گذاری"){
        Image(painter = painterResource(R.drawable.tala),contentDescription = null)
    }
    if(title == "خدمات خودرو"){
        Image(painter = painterResource(R.drawable.khodro),contentDescription = null)
    }
    if(title == "همه خدمات"){
        Image(painter = painterResource(R.drawable.hamekhadamat),contentDescription = null)
    }
}

@Composable
private fun AppButtom(navController: NavController){
    val icons2 = listOf("بسته اینترنت", "خرید شارژ", "کارت به کارت")

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 2.dp)
            .padding(end = 15.dp, start = 15.dp)
            .background(Color(0xFF484848), RoundedCornerShape(20.dp))
            .padding(vertical = 2.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        icons2.forEach {title ->
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .background(Color.Transparent)
                        .width(100.dp)
                        .height(70.dp)
                        .clickable(onClick = {
                            if(title == "کارت به کارت") navController.navigate(Routes.PayScreen)
                            if(title == "خرید شارژ") navController.navigate(Routes.BuyChargeScreen)
                            if(title == "بسته اینترنت") navController.navigate(Routes.BuyInternetScreen)
                        })
                ){
                    if(title == "بسته اینترنت"){
                        Image(painter = painterResource(R.drawable.internet),contentDescription = null, modifier = Modifier.fillMaxSize())
                    }
                    if(title == "خرید شارژ"){
                        Image(painter = painterResource(R.drawable.sharj),contentDescription = null, modifier = Modifier.fillMaxSize())
                    }
                    if(title == "کارت به کارت"){
                        Image(painter = painterResource(R.drawable.kartbekart),contentDescription = null, modifier = Modifier.fillMaxSize())
                    }
                }
                Spacer(Modifier.height(3.dp))
                Text(title, color = Color.White, fontSize = 20.sp)
            }
        }
    }
}

@Composable
private fun AppBoddy(navController: NavController){
    val services = listOf(
        "چک صیادی", "موجودی کارت", "قبض‌های من",
        "بیمه", "فروشگاه", "خدمات گردشگری",
        "همه خدمات", "خدمات خودرو", "سرمایه گذاری"
    )

    Column(
        modifier = Modifier.padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        services.chunked(3).forEach { rowItems ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                rowItems.forEach { title ->
                    Column(
                        modifier = Modifier.width(96.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .clickable(onClick = {
                                    if(title == "قبض‌های من") navController.navigate(Routes.GhabzScreen)
                                    if(title == "موجودی کارت") navController.navigate(Routes.MojodyScreen)
                                    if(title == "چک صیادی") navController.navigate(Routes.CheckScreen)
                                    if(title == "خدمات گردشگری") navController.navigate(Routes.TravelScreen)
                                    if(title == "فروشگاه") navController.navigate(Routes.ShopeScreen)
                                    if(title == "بیمه") navController.navigate(Routes.BimeScreen)
                                    if(title == "سرمایه گذاری") navController.navigate(Routes.GoldScren)
                                    if(title == "خدمات خودرو") navController.navigate(Routes.CarScreen)

                                })
                                .background(
                                    if (title == "فروشگاه")
                                        Color(0xFF222222)
                                    else Color(0xFF1A1A1A),
                                    RoundedCornerShape(15.dp)
                                )
                                .border(
                                    width = if (title == "فروشگاه") 2.dp else 0.dp,
                                    color = Color(0xFF3A7AFE),
                                    shape = RoundedCornerShape(15.dp)
                                )
                        ){
                            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
                                IconsNeeds(title = title)
                            }
                        }
                        Spacer(Modifier.height(8.dp))
                        Text(
                            title,
                            color = if (title == "همه خدمات") Color(0xFFE74C3C) else Color.White,
                            fontSize = 13.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun AppTop(toppageViewmodel: TopPage_ViewModel){
    Box(modifier = Modifier
        .fillMaxWidth()
        .height(100.dp)
        .background(Color(0xFF2D2D2D))
        .padding(horizontal = 16.dp, vertical = 12.dp)){
        Box(
            modifier = Modifier
                .fillMaxSize()
        ) {
            Icon(Icons.Default.Search, null, tint = Color.White ,
                modifier = Modifier.size(35.dp).align(Alignment.CenterStart))
            Text("توسعه دهنده کاظمی با کمک رحیمی",
                style = MaterialTheme.typography.titleLarge,
                color = Color.White.copy(0.8f),
                fontWeight = FontWeight.W700,
                modifier = Modifier.align(Alignment.Center)
            )
            Icon(Icons.Default.Menu, null, tint = Color.White ,
                modifier = Modifier.size(35.dp).clickable(onClick = {
                    toppageViewmodel.Panel()
                }).align(Alignment.CenterEnd)
            )
        }
    }
}