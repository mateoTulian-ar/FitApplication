package com.example.fitfood

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.fitfood.ui.base.components.TopBar
import com.example.fitfood.ui.navigation.AppNavHost
import com.example.fitfood.ui.navigation.Routes
import com.example.fitfood.ui.theme.FitFoodTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * Activity principal y única de la app.
 *
 * Arma la estructura general con Compose: aplica el tema [FitFoodTheme], pone la [TopBar]
 * arriba y debajo carga el [AppNavHost], que muestra la pantalla que corresponde según la
 * ruta. Lleva [AndroidEntryPoint] para que Hilt pueda darle los ViewModels a las pantallas.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            FitFoodTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        TopBar(
                            onBackClick = { navController.navigate(Routes.HOME) },
                            onEditClick = { navController.navigate(Routes.editar(1)) },
                            onRegistroClick = {navController.navigate(Routes.REGISTRO)},
                            onListClick = {navController.navigate(Routes.LIST)}
                        )
                    }
                ) { innerPadding ->
                    AppNavHost(
                        modifier = Modifier.padding(innerPadding),
                        navController = navController
                    )
                }


            }
        }
    }
}