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
import com.example.fitfood.ui.editar_rutina.EditarRutinaScreen
import com.example.fitfood.ui.editar_rutina.EditarRutinaViewModel
import com.example.fitfood.ui.lista_rutinas.ListaRutinasScreen
import com.example.fitfood.ui.navigation.AppNavHost
import com.example.fitfood.ui.navigation.Routes
import com.example.fitfood.ui.registro.RegistroUserScreen
import com.example.fitfood.ui.registro.RegistroUserViewModel
import com.example.fitfood.ui.theme.FitFoodTheme
import dagger.hilt.android.AndroidEntryPoint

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
                            onBackClick = { navController.popBackStack() },
                            onEditClick = {navController.navigate(Routes.EDIT)},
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