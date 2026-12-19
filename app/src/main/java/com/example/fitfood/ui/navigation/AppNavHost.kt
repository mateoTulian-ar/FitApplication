package com.example.fitfood.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.fitfood.ui.rutinas.editar_rutina.EditarRutinaScreen
import com.example.fitfood.ui.home.HomeScreen
import com.example.fitfood.ui.rutinas.lista_rutinas.ListaRutinasScreen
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
                viewModel = hiltViewModel(),
                onClickCardToEdit = { id -> navController.navigate(Routes.editar(id)) }
            )
        }

        composable(
            route = Routes.EDIT,
            arguments = listOf(
                navArgument(Routes.ARGUMENTO_RUTINA_ID) { type = NavType.IntType }
            )
        ) {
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