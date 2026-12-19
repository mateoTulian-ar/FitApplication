# FitFood

> Aplicación Android para crear rutinas de entrenamiento, registrar tus series y seguir tu progreso.
> Proyecto de Trabajo de Fin de Grado (TFG).

![Kotlin](https://img.shields.io/badge/Kotlin-2.1.0-7F52FF?logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?logo=jetpackcompose&logoColor=white)
![Hilt](https://img.shields.io/badge/Hilt-2.54-34A853)
![minSdk](https://img.shields.io/badge/minSdk-24-3DDC84?logo=android&logoColor=white)
![targetSdk](https://img.shields.io/badge/targetSdk-35-3DDC84?logo=android&logoColor=white)

---

## Índice

1. [Descripción](#descripción)
2. [Funcionalidades](#funcionalidades)
3. [Capturas de pantalla](#capturas-de-pantalla)
4. [Tecnologías](#tecnologías)
5. [Arquitectura](#arquitectura)
6. [Estructura del proyecto](#estructura-del-proyecto)
7. [Fragmentos de código destacados](#fragmentos-de-código-destacados)
8. [Instalación y ejecución](#instalación-y-ejecución)
9. [Estado del proyecto y próximos pasos](#estado-del-proyecto-y-próximos-pasos)
10. [Recursos de interés](#recursos-de-interés)
11. [Autor](#autor)

---

## Descripción

**FitFood** es una aplicación nativa para Android, escrita íntegramente en **Kotlin** con **Jetpack Compose**.
Permite al usuario darse de alta, consultar sus rutinas de entrenamiento y editarlas (nivel, objetivo,
duración, ejercicios…).

El proyecto sigue una **arquitectura por capas** (UI · dominio · infraestructura) con el patrón **MVVM**
y usa **Hilt** para la inyección de dependencias. Así cada pieza es independiente y fácil de sustituir:
por ejemplo, el repositorio en memoria actual se podrá cambiar por una base de datos Room sin tocar
los ViewModels.

## Funcionalidades

| Módulo | Qué hace |
|---|---|
| **Inicio** | Pantalla de bienvenida con las funciones principales y acceso al registro. |
| **Registro de usuario** | Formulario con nombre, apellidos, email, contraseña, fecha de nacimiento, sexo, objetivo y recordatorios. **Valida los campos** y muestra los errores en un diálogo. |
| **Lista de rutinas** | Carga asíncrona de las rutinas desde el repositorio, con pantalla de **carga** y de **sin datos**. Cada tarjeta tiene un color e icono según su objetivo. |
| **Editar rutina** | Navegación con argumento (`id` de la rutina) a un formulario con nombre, descripción, minutos, fecha, nivel, objetivo, ejercicios y estado activo/inactivo. |
| **Tema** | Modo claro y oscuro con Material 3. |

## Capturas de pantalla

| Inicio | Registro | Validación del registro |
|:---:|:---:|:---:|
| <img src="docs/screenshots/01_home.png" width="240" alt="Pantalla de inicio"/> | <img src="docs/screenshots/02_registro.png" width="240" alt="Formulario de registro"/> | <img src="docs/screenshots/03_registro_errores.png" width="240" alt="Diálogo con los errores de validación"/> |

| Cargando rutinas | Lista de rutinas | Editar rutina |
|:---:|:---:|:---:|
| <img src="docs/screenshots/04_lista_cargando.png" width="240" alt="Pantalla de carga"/> | <img src="docs/screenshots/05_lista_rutinas.png" width="240" alt="Lista de rutinas"/> | <img src="docs/screenshots/06_editar_rutina.png" width="240" alt="Editar rutina"/> |

> Capturas tomadas en un emulador Pixel 5 con la versión actual de la app.

## Tecnologías

| Categoría | Librería / herramienta | Versión |
|---|---|---|
| Lenguaje | Kotlin | 2.1.0 |
| UI | Jetpack Compose (BOM) + Material 3 | 2024.12.01 |
| Navegación | Navigation Compose | 2.8.5 |
| Inyección de dependencias | Hilt (Dagger) + Hilt Navigation Compose | 2.54 / 1.2.0 |
| Procesado de anotaciones | KSP | 2.1.0-1.0.29 |
| Estado y ciclo de vida | AndroidX Lifecycle (ViewModel, `viewModelScope`) | 2.8.7 |
| Asincronía | Kotlin Coroutines | — |
| Animaciones | Lottie Compose | 6.7.1 |
| Build | Android Gradle Plugin + Version Catalog (`libs.versions.toml`) | 8.8.0 |

## Arquitectura

La app separa responsabilidades en tres capas. Las dependencias siempre apuntan hacia el **dominio**,
que es Kotlin puro y no conoce Android:

```
┌──────────────────────────────────────────────────────────────┐
│  UI (Jetpack Compose)                                        │
│  Screen ──► Content ◄── State      Events (lambdas)          │
│     │                                                        │
│     ▼                                                        │
│  ViewModel  (mutableStateOf + viewModelScope)                │
└─────┬────────────────────────────────────────────────────────┘
      │ depende de la interfaz
┌─────▼────────────────────────────────────────────────────────┐
│  DOMINIO (Kotlin puro)                                       │
│  Modelos · RutinaRepository / UsuarioRepository (interfaces) │
│  BaseResult · RutinaException · UserValidator                │
└─────▲────────────────────────────────────────────────────────┘
      │ implementa la interfaz
┌─────┴────────────────────────────────────────────────────────┐
│  INFRAESTRUCTURA                                             │
│  InMemoryRutinaRepository · InMemoryUsuarioRepository        │
└──────────────────────────────────────────────────────────────┘
        ▲
        └── Hilt (módulos en `di/`) une la interfaz con su implementación
```

**Flujo de datos (unidireccional):**

1. La *Screen* recibe el ViewModel de Hilt (`hiltViewModel()`) y construye un objeto `Events` con sus funciones.
2. El *Content* solo recibe `State` y `Events`, así que se puede previsualizar con `@Preview` sin ViewModel.
3. Cuando el usuario actúa, se dispara un evento → el ViewModel actualiza el `State` con `copy()` → Compose vuelve a dibujar la pantalla.
4. Los repositorios devuelven un `BaseResult` (`Success` / `Error`), de modo que el ViewModel no necesita `try/catch`.

## Estructura del proyecto

```
app/src/main/java/com/example/fitfood/
├── MainActivity.kt            # Scaffold + TopBar + AppNavHost
├── MainApplication.kt         # @HiltAndroidApp
├── di/                        # Módulos de Hilt
│   ├── RutinaModule.kt
│   └── UsuarioModule.kt
├── domain/                    # Capa de dominio (sin dependencias de Android)
│   ├── error/rutina/          # RutinaError (validación) y RutinaException (repositorio)
│   ├── model/                 # Rutina, Ejercicio, Usuario, enums Nivel/Objetivo/Sexo…
│   ├── repository/            # Contratos de los repositorios
│   ├── result/BaseResult.kt   # Success / Error
│   └── validator/             # UserValidator
├── infraestructure/local/     # Implementaciones de los repositorios (en memoria)
└── ui/
    ├── base/                  # Componentes reutilizables y pantallas Loading / NoData
    ├── home/                  # Pantalla de inicio
    ├── navigation/            # AppNavHost y Routes
    ├── registro/              # Registro de usuario (Screen, State, Events, ViewModel, components/)
    ├── rutinas/               # Lista y edición de rutinas
    ├── state/ProgressState.kt # Estado de carga
    └── theme/                 # Colores, tipografía y tema Material 3
```

## Fragmentos de código destacados

### 1. ViewModel con carga asíncrona — `ListaRutinasViewModel`

El ViewModel pide las rutinas al repositorio en una corrutina y traduce el `BaseResult` a estado de UI.
Mientras tanto, la pantalla muestra el `LoadingScreen`.

```kotlin
@HiltViewModel
class ListaRutinasViewModel @Inject constructor(
    val repository: RutinaRepository
) : ViewModel() {
    var uiState by mutableStateOf(ListaRutinasState())
        private set

    fun loadRutinas() {
        uiState = uiState.copy(progressState = ProgressState.IsLoading, error = null)

        viewModelScope.launch(Dispatchers.IO) {
            val result = repository.getRutinas()
            uiState = when (result) {
                is BaseResult.Success -> uiState.copy(
                    progressState = ProgressState.None,
                    rutinas = result.data,
                    noData = result.data.isEmpty()
                )
                is BaseResult.Error -> uiState.copy(
                    progressState = ProgressState.None,
                    error = result.exception
                )
            }
        }
    }
}
```

```kotlin
// ListaRutinasScreen.kt: la UI reacciona al estado
when {
    uiState.progressState == ProgressState.IsLoading -> LoadingScreen()
    uiState.noData -> NoDataScreen()
    else -> ListaRutinas(rutinas = rutinas, onClickCardToEdit = onClickCardToEdit)
}
```

### 2. Contrato del repositorio y resultado tipado — capa de dominio

El dominio define **qué** se necesita, no **cómo** se consigue:

```kotlin
interface RutinaRepository {
    suspend fun getRutinas(): BaseResult<List<Rutina>>
    suspend fun getRutina(id: Int): BaseResult<Rutina>
    suspend fun insert(rutina: Rutina): BaseResult<Unit>
    suspend fun update(rutina: Rutina): BaseResult<Unit>
    suspend fun delete(id: Int): BaseResult<Unit>
}

sealed class BaseResult<out T> {
    data class Success<T>(val data: T) : BaseResult<T>()
    data class Error(val exception: RutinaException) : BaseResult<Nothing>()
}
```

### 3. Implementación del repositorio — `InMemoryRutinaRepository`

Implementación en memoria con datos de ejemplo. El `@Inject constructor()` permite que Hilt la cree:

```kotlin
class InMemoryRutinaRepository @Inject constructor() : RutinaRepository {
    private val listaRutinas = mutableListOf<Rutina>()

    override suspend fun getRutinas(): BaseResult<List<Rutina>> {
        delay(2000) // simula una consulta lenta para ver la pantalla de carga
        return BaseResult.Success(data = listaRutinas)
    }

    override suspend fun insert(rutina: Rutina): BaseResult<Unit> {
        val duplicate = listaRutinas.any { it.nombre.equals(rutina.nombre, ignoreCase = true) }
        return if (duplicate) {
            BaseResult.Error(RutinaException.Duplicate())
        } else {
            listaRutinas.add(rutina)
            BaseResult.Success(Unit)
        }
    }
    // getRutina, update y delete siguen el mismo patrón
}
```

### 4. Módulo de Hilt — `RutinaModule`

`@Binds` le indica a Hilt qué implementación entregar cuando alguien pide la interfaz. Con `@Singleton`,
toda la app comparte la misma instancia:

```kotlin
@Module
@InstallIn(SingletonComponent::class)
abstract class RutinaModule {
    @Binds
    @Singleton
    abstract fun bindRutinaRepository(
        impl: InMemoryRutinaRepository
    ): RutinaRepository
}
```

> Para pasar a Room bastaría con crear `RoomRutinaRepository` y cambiar el parámetro `impl` de este módulo.

### 5. Validación del registro con diálogo de errores

El validador vive en el dominio y devuelve un `RutinaError`:

```kotlin
class UserValidator @Inject constructor() {
    fun emailInvalido(email: String): RutinaError {
        val emailValido = Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
        return if (!emailValido.matches(email)) RutinaError.EmailInvalido else RutinaError.None
    }
    // nombreVacio(), apellidoVacio()…
}
```

La pantalla convierte los errores en textos de `strings.xml` y los muestra en un `AlertDialogOK`:

```kotlin
val mensajeError = mensajeErrores(registroUserState)
if (mensajeError.isNotEmpty()) {
    AlertDialogOK(
        text = mensajeError,
        onDismiss = registroUserEvents.onCerrarDialogoError
    )
}
```

### 6. Navegación con argumentos — `AppNavHost`

```kotlin
composable(
    route = Routes.EDIT, // "edit/{rutinaId}"
    arguments = listOf(navArgument(Routes.ARGUMENTO_RUTINA_ID) { type = NavType.IntType })
) {
    EditarRutinaScreen(modifier = modifier, viewModel = hiltViewModel())
}
```

## Instalación y ejecución

### Requisitos

- **Android Studio** Ladybug Feature Drop (2024.2.2) o superior (necesario para AGP 8.8)
- **JDK 17**
- Un dispositivo o emulador con **Android 7.0 (API 24)** o superior

### Pasos

```bash
# 1. Clonar el repositorio
git clone https://github.com/mateoTulian-ar/FitApplication.git
cd FitApplication

# 2. Compilar el APK de depuración
./gradlew assembleDebug

# 3. Instalarlo en un dispositivo o emulador conectado
./gradlew installDebug
```

También se puede abrir la carpeta en Android Studio y pulsar **Run ▶**.

## Estado del proyecto y próximos pasos

El proyecto está **en desarrollo**. Los cambios de cada versión se recogen en el [CHANGELOG](CHANGELOG.md).

- [x] Navegación entre pantallas con argumentos
- [x] Inyección de dependencias con Hilt
- [x] Capa de dominio y repositorios desacoplados
- [x] Estados de carga y de lista vacía
- [x] Validación del formulario de registro
- [ ] Persistencia real con **Room**
- [ ] Guardar los cambios en editar rutina (`update` del repositorio)
- [ ] Inicio de sesión
- [ ] Registro de series y gráficas de progreso
- [ ] Tests unitarios de ViewModels y validadores

## Recursos de interés

**Documentación oficial**
- [Guía de arquitectura de apps Android](https://developer.android.com/topic/architecture)
- [Jetpack Compose](https://developer.android.com/develop/ui/compose/documentation)
- [Material Design 3 en Compose](https://developer.android.com/develop/ui/compose/designsystems/material3)
- [Estado en Compose](https://developer.android.com/develop/ui/compose/state)
- [ViewModel](https://developer.android.com/topic/libraries/architecture/viewmodel)
- [Navigation Compose](https://developer.android.com/develop/ui/compose/navigation)
- [Inyección de dependencias con Hilt](https://developer.android.com/training/dependency-injection/hilt-android)
- [Corrutinas de Kotlin en Android](https://developer.android.com/kotlin/coroutines)
- [Room (próxima capa de persistencia)](https://developer.android.com/training/data-storage/room)

**Librerías**
- [Dagger / Hilt](https://dagger.dev/hilt/)
- [Lottie para Android](https://airbnb.io/lottie/#/android-compose)
- [Documentación de Kotlin](https://kotlinlang.org/docs/home.html)

**Convenciones**
- [Keep a Changelog](https://keepachangelog.com/es-ES/1.1.0/)
- [Versionado semántico](https://semver.org/lang/es/)

## Autor

**Mateo Tulian**: Trabajo de Fin de Grado.
