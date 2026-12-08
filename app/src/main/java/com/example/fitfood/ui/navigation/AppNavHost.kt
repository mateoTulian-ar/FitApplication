package com.example.fitfood.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.fitfood.ui.editar_rutina.EditarRutinaScreen
import com.example.fitfood.ui.home.HomeScreen
import com.example.fitfood.ui.lista_rutinas.ListaRutinasScreen
import com.example.fitfood.ui.registro.RegistroUserScreen

/**
 * Define el grafo de navegación: qué pantalla se muestra para cada ruta de [Routes].
 * La app arranca en la pantalla home.
 *
 * Los ViewModels de editar rutina y de registro se piden con `hiltViewModel()`, así cada
 * pantalla recibe el suyo sin tener que crearlo a mano.
 *
 * @param modifier modificador que se le pasa a cada pantalla. Acá llega con el padding
 * del Scaffold para que el contenido no quede tapado por la TopBar.
 * @param navController controlador que maneja la pila de pantallas. Se crea en
 * [com.example.fitfood.MainActivity] para poder usarlo también desde la TopBar.
 */
@Composable
fun AppNavHost(modifier: Modifier = Modifier, navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {
        composable(Routes.HOME) {
            HomeScreen(
                modifier = modifier,
                onCreateAccountClick = { navController.navigate(Routes.REGISTRO) }
            )
        }
        composable(Routes.LIST) {
            ListaRutinasScreen(
                modifier = modifier,
                onClickCardToEdit = {navController.navigate(Routes.EDIT)}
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