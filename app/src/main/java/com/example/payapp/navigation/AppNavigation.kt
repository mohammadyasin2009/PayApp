package com.example.payapp.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.payapp.bimescreen.BimeScreen
import com.example.payapp.buychargescreen.BuyChargeScreen
import com.example.payapp.buyinternetscreen.BuyInternetScreen
import com.example.payapp.carscreen.CarScreen
import com.example.payapp.ckeckscreen.CheckScreen
import com.example.payapp.ghabzscreen.GhabzScreen
import com.example.payapp.goldscreen.GoldScreen
import com.example.payapp.payscreen.PayScreen
import com.example.payapp.homescreen.HomeScreen
import com.example.payapp.mojodycreen.MojodyScreen
import com.example.payapp.panel.TopPage_ViewModel
import com.example.payapp.payscreen.SecandPayScreen
import com.example.payapp.payscreen.ThirdPayScreen
import com.example.payapp.shopscreen.ShopeScreen
import com.example.payapp.travelscreen.TravelScreen
import com.example.payapp.walletscreen.WalletScreen

@Composable
fun AppNavigation(toppageViewmodel: TopPage_ViewModel = viewModel()){
    val navController = rememberNavController()
    NavHost(navController = navController , startDestination = Routes.HomeScreen){
        composable(Routes.HomeScreen){
            HomeScreen(toppageViewmodel,navController)
        }
        composable(Routes.PayScreen){
            PayScreen(navController)
        }
        composable(Routes.SecandPayScreen){
            SecandPayScreen(navController)
        }
        composable(Routes.ThirdPayScreen){
            ThirdPayScreen(navController)
        }
        composable(Routes.BuyChargeScreen){
            BuyChargeScreen(navController)
        }
        composable(Routes.BuyInternetScreen){
            BuyInternetScreen(navController)
        }
        composable(Routes.GhabzScreen){
            GhabzScreen(navController)
        }
        composable(Routes.MojodyScreen){
            MojodyScreen(navController)
        }
        composable(Routes.CheckScreen){
            CheckScreen(navController)
        }
        composable(Routes.TravelScreen){
            TravelScreen(navController)
        }
        composable(Routes.ShopeScreen){
            ShopeScreen(navController)
        }
        composable(Routes.BimeScreen){
            BimeScreen(navController)
        }
        composable(Routes.GoldScren){
            GoldScreen(navController)
        }
        composable(Routes.CarScreen){
            CarScreen(navController)
        }
        composable(Routes.WalletScreen){
            WalletScreen(onBack = {navController.navigate(Routes.HomeScreen)})
        }
    }
}