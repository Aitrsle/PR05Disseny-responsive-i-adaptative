package com.example.myapplication.navigation

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import com.example.myapplication.ui.compact.CompactView
import com.example.myapplication.ui.medium.MediumView
import com.example.myapplication.ui.expanded.ExpandedView
import com.example.myapplication.ui.compact.ConfirmationView
import com.example.myapplication.viewmodel.RegisterViewModel

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    val viewModel: RegisterViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "registro"
    ) {

        composable("registro") {

            BoxWithConstraints(
                modifier = Modifier.fillMaxSize()
            ) {

                when {
                    maxWidth < 600.dp -> {

                        CompactView(
                            viewModel = viewModel,
                            onRegister = {
                                navController.navigate("confirmacion")
                            }
                        )
                    }

                    maxWidth < 840.dp -> {

                        MediumView(
                            viewModel = viewModel,
                            onRegister = {
                                navController.navigate("confirmacion")
                            }
                        )
                    }

                    else -> {

                        ExpandedView(
                            viewModel = viewModel,
                            onRegister = {
                                navController.navigate("confirmacion")
                            }
                        )
                    }
                }
            }
        }

        composable("confirmacion") {

            ConfirmationView(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}