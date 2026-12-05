package com.example.fitfood.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.fitfood.ui.editar_rutina.EditarRutinaScreen
import com.example.fitfood.ui.lista_rutinas.ListaRutinasScreen
import com.example.fitfood.ui.registro.RegistroUserScreen

@Composable
fun AppNavHost(modifier: Modifier = Modifier, navController: NavHostController) {
    //val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.REGISTRO
    ) {
        composable(Routes.LIST) {
            ListaRutinasScreen(
                modifier = modifier,
            )
        }

        composable(Routes.EDIT) {
            EditarRutinaScreen(
                modifier = modifier,
                viewModel = hiltViewModel()
            )
        }

        composable(Routes.REGISTRO) {
            RegistroUserScreen(
                modifier = modifier,
                viewModel = hiltViewModel()
            )
        }
    }
}