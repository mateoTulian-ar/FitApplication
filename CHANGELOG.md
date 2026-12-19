# Changelog

Todos los cambios relevantes de **FitFood** se documentan en este archivo.

El formato se basa en [Keep a Changelog](https://keepachangelog.com/es-ES/1.1.0/) y el proyecto sigue
[Versionado Semántico](https://semver.org/lang/es/). Mientras la app esté en desarrollo se usan
versiones `0.x.y`: un cambio en la versión *minor* indica una funcionalidad o un cambio de arquitectura
importante.

Tipos de cambio: **Añadido** · **Cambiado** · **Corregido** · **Eliminado**.

---

## [0.5.0] - 2026-12-19

Versión centrada en convertir la app en una arquitectura por capas real: los datos llegan de
repositorios inyectados con Hilt, la UI reacciona a estados de carga y el registro valida los datos
del usuario.

### Añadido

- **Repositorios inyectados con Hilt.** Nuevos módulos `RutinaModule` y `UsuarioModule` (`di/`), que
  enlazan con `@Binds @Singleton` las interfaces `RutinaRepository` y `UsuarioRepository` con sus
  implementaciones en memoria. Los ViewModels ya no crean ni conocen la fuente de datos; cambiar a
  Room solo requerirá modificar estos módulos.
- **Carga asíncrona con estados de UI.** `ListaRutinasViewModel` obtiene las rutinas del repositorio
  en una corrutina (`viewModelScope` + `Dispatchers.IO`) y expone un `ProgressState`. La pantalla
  muestra:
  - `LoadingScreen`: indicador de progreso con el texto «Cargando...» mientras llegan los datos.
  - `NoDataScreen`: animación Lottie cuando la lista está vacía.
- **Validación del formulario de registro.** Nuevo `UserValidator` en la capa de dominio que comprueba
  nombre y apellidos no vacíos y el formato del email mediante una expresión regular. Si algún campo
  es incorrecto, al pulsar «Crear cuenta» se muestra el nuevo componente reutilizable `AlertDialogOK`
  con todos los errores (un mensaje por línea, definidos en `strings.xml`). Al cerrarlo, los errores
  se limpian.
- **Gestión de errores tipada.** `RutinaError` (errores de validación) y `RutinaException` (errores
  del repositorio: rutina duplicada o inexistente). `BaseResult.Error` transporta ahora una
  `RutinaException`.
- Dependencia **Lottie Compose 6.7.1** para las animaciones.
- `TextosRutina.kt`: funciones que convierten los enums en texto legible y asignan a cada objetivo su
  color e icono.

### Cambiado

- **Migración a enums de dominio en el registro.** El sexo y el objetivo del usuario pasan de `String`
  a los enums `Sexo` y `Objetivo`. Las opciones se generan con `Sexo.entries` y `Objetivo.entries`,
  así que la UI no puede desincronizarse del modelo. Se añadió `textoSexo()` para mostrar textos
  legibles.
- `InMemoryRutinaRepository` contiene ahora los datos de ejemplo e implementa `getRutinas`,
  `getRutina`, `insert` (con detección de duplicados) y `delete`.
- `RegistroUserViewModel` construye un `Usuario` y lo guarda mediante `UsuarioRepository`, actualizando
  el estado con el resultado (`saved` / `savedError`).

### Corregido

- Error de compilación `Dagger/MissingBinding`: los repositorios no tenían constructor con `@Inject`,
  así que Hilt no podía crearlos.
- `RegistroUserViewModel` no tenía `@HiltViewModel` y usaba `jakarta.inject.Inject` en lugar de
  `javax.inject.Inject`, lo que habría provocado un cierre de la app al abrir el registro.
- El botón «Crear cuenta» no tenía ninguna acción asignada.

---

## [0.4.0] - 2026-12-19

### Añadido

- **Capa de dominio**: modelos `Rutina`, `Ejercicio` y `Usuario`, y los enums `Nivel`, `Objetivo`,
  `Sexo` y `GrupoMuscular`.
- Interfaces `RutinaRepository` y `UsuarioRepository`, y el tipo de resultado `BaseResult`
  (`Success` / `Error`).
- Primeras implementaciones en memoria de los repositorios (`infraestructure/local`).
- `ListaRutinasViewModel` y `ListaRutinasState`; la lista de rutinas obtiene su ViewModel con Hilt.
- Previews de Compose en la mayoría de pantallas y componentes, en modo claro y oscuro.

### Cambiado

- Reorganización de paquetes de la UI: las pantallas de rutinas se agrupan en `ui/rutinas/`
  (`lista_rutinas/` y `editar_rutina/`).

## [0.3.0] - 2026-12-08

### Añadido

- **Navegación con argumentos**: al pulsar una tarjeta de la lista se abre «Editar rutina» con el
  `id` de esa rutina (`Routes.EDIT = "edit/{rutinaId}"`).
- `EditarRutinaViewModel` carga los datos de la rutina a partir del `id` recibido.
- `RutinasFalsas`: datos de prueba centralizados en un solo lugar.
- Estado «rutina activa» y selección de ejercicios en editar rutina.

### Cambiado

- Limpieza de previews e imports en `ListaRutinasScreen`.

## [0.2.0] - 2026-12-06

### Añadido

- **Pantalla de inicio (`HomeScreen`)** con las funciones principales y los botones «Iniciar sesión» y
  «Crear cuenta».
- La app arranca en la pantalla de inicio (`startDestination = Routes.HOME`).
- Documentación KDoc en componentes de UI, ViewModels y navegación.

### Cambiado

- Refactorizaciones menores en componentes de UI y limpieza de imports.

## [0.1.1] - 2026-12-05

### Cambiado

- Textos de la interfaz movidos a `strings.xml`.

## [0.1.0] - 2026-12-05

### Añadido

- Versión inicial del proyecto con Jetpack Compose y Material 3.
- Pantallas de **registro de usuario**, **lista de rutinas** y **editar rutina**.
- Configuración de **Hilt** (`@HiltAndroidApp`) y de **Navigation Compose** con `TopBar` común.
- Componentes reutilizables: `CampoTexto`, `CampoPassword`, `CampoFecha` y `TopBar`.
- Tema claro y oscuro.

[0.5.0]: https://github.com/mateoTulian-ar/FitApplication/compare/4516d90...915d84f
[0.4.0]: https://github.com/mateoTulian-ar/FitApplication/compare/0823012...4516d90
[0.3.0]: https://github.com/mateoTulian-ar/FitApplication/compare/b0aab7c...0823012
[0.2.0]: https://github.com/mateoTulian-ar/FitApplication/compare/e1d4b07...b0aab7c
[0.1.1]: https://github.com/mateoTulian-ar/FitApplication/compare/de7593e...e1d4b07
[0.1.0]: https://github.com/mateoTulian-ar/FitApplication/commit/de7593e
