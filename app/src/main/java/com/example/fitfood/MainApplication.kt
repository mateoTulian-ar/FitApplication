package com.example.fitfood

import android.app.Application
import dagger.hilt.android.HiltAndroidApp


/**
 * Clase Application de FitFood.
 *
 * Android la crea antes que cualquier Activity. La anotación [HiltAndroidApp] hace que
 * Hilt genere el contenedor de dependencias de toda la app, y sin ella no se podría
 * inyectar nada en las Activities ni en los ViewModels.
 */
@HiltAndroidApp
class MainApplication: Application() {
}