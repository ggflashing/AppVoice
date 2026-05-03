package com.example.appvoice

import android.window.SplashScreen
import androidx.compose.runtime.Composable
import androidx.navigation.NavHost
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.appvoice.Presentation.HomeScreen


object AppRouts {

    const val HomeScreen = "HomeScreen"
    const val SplashScreen = "SplashScreen"
    const val SettingScreen = "SettingScreen"
    const val ResultScreen = "ResultScreen"

}

@Composable
fun AppNavigation() {

    var navController = rememberNavController()

    val startDestination = AppRouts.HomeScreen

    NavHost(
        navController = navController,
        startDestination = startDestination

    ){


        composable (AppRouts.HomeScreen){
            HomeScreen(
                navController = navController,


            )


        }

        composable (AppRouts.SettingScreen){


        }


        composable (AppRouts.ResultScreen){


        }

        composable (AppRouts.SplashScreen){


        }

    }

}
