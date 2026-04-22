package com.example.a211296_nelson_lab4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.a211296_nelson_lab4.ui.theme.A211296_Nelson_Lab4Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            A211296_Nelson_Lab4Theme {

                val navController = rememberNavController()
                val pickupViewModel: PickupViewModel = viewModel()
                val userViewModel: UserViewModel = viewModel()

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = { BottomNav(navController) }
                ) { padding ->

                    NavHost(
                        navController = navController,
                        startDestination = "login",
                        modifier = Modifier.padding(padding)
                    ) {

                        composable("login") {
                            LoginScreen(userViewModel) {
                                navController.navigate("home")
                            }
                        }

                        composable("home") {
                            MainScreen(navController, pickupViewModel, userViewModel)
                        }

                        composable("pickup_status") {
                            PickupStatusScreen(pickupViewModel)
                        }

                        composable("stats") {
                            StatsScreen()
                        }

                        composable("features") {
                            FeaturesScreen()
                        }

                        composable("profile") {
                            Profile(
                                userViewModel = userViewModel,
                                onSignOut = {
                                    navController.navigate("login") {
                                        popUpTo("home") { inclusive = true }
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}