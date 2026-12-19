package com.example.fitfood.ui.base.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.FormatListNumbered
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.example.fitfood.R
import com.example.fitfood.ui.theme.FitFoodTheme

/**
 * Barra superior de la app. Tiene la flecha para volver y tres botones de acceso rápido:
 * editar rutina, lista de rutinas y registro.
 *
 * @param onBackClick acción de la flecha de volver.
 * @param onEditClick acción del botón de editar (lápiz).
 * @param onRegistroClick acción del botón de registro (+).
 * @param onListClick acción del botón de la lista de rutinas.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(
    onBackClick: () -> Unit = {},
    onEditClick: () -> Unit,
    onRegistroClick: () -> Unit,
    onListClick: () -> Unit
) {
    TopAppBar(
        title = {
            Text(
                text = stringResource(R.string.cabecera_top_bar),
                textAlign = TextAlign.Center,
            )
        },
        navigationIcon = {
            IconButton(onClick = onBackClick) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = stringResource(R.string.volver)
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.secondary,
            titleContentColor = MaterialTheme.colorScheme.onSecondary,
            navigationIconContentColor = MaterialTheme.colorScheme.onSecondary
        ),
        actions = {
            IconButtonField(icono = Icons.Default.Edit, onNavigationScreen = onEditClick)
            IconButtonField(
                icono = Icons.Default.FormatListNumbered,
                onNavigationScreen = onListClick
            )
            IconButtonField(icono = Icons.Default.Add, onNavigationScreen = onRegistroClick)
        }
    )
}

/**
 * Botón con icono que se usa dentro de la [TopBar] para ir a otra pantalla.
 *
 * @param onNavigationScreen acción que se ejecuta al tocar el botón.
 * @param icono icono que se muestra.
 */
@Composable
fun IconButtonField(onNavigationScreen: () -> Unit, icono: ImageVector) {
    IconButton(onClick = onNavigationScreen) {
        Icon(
            imageVector = icono,
            contentDescription = null,
            tint = Color.White
        )
    }
}

/**
 * Preview de la barra superior con los botones sin acción.
 */
@Preview(showBackground = true)
@Composable
fun PreviewTopBar() {
    FitFoodTheme {
        TopBar(
            onEditClick = {},
            onRegistroClick = {},
            onListClick = {}
        )
    }
}
