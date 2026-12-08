#  Práctica de Interfaces Móviles: PokeDex

## 1.  Fase de Investigación y Arquitectura

### 1.1. Objetivo
Desarrollar el prototipo y la arquitectura de UI de una **PokeDex** moderna utilizando **Jetpack Compose**, **Material Design 3**, y **Material You**. Además de enfocarnos en el diseño, se implementan tres requerimientos técnicos (propuestas de mejora) para enriquecer la experiencia de usuario y arquitectura.

### 1.2. Arquitectura (MVVM y Offline-first)
Para abordar la propuesta de la caché, la interfaz se acopla a un `PokedexViewModel`. Este ViewModel gestiona un `UiState` inmutable, permitiendo:
1. **Estado Offline:** Iniciar mostrando datos guardados en Caché sin bloquear al usuario.
2. **Filtrado Reactivo:** Búsquedas y filtros se aplican a nivel de UI sin recargar datos de base.
3. **Flujo Unidireccional (UDF):** La UI solo escucha estados, y despacha eventos (ej. `refreshDataFromServer`).

---

## 2.  Bocetos (Sketches)

La distribución inicial planeada para la interfaz de la Pokedex es la siguiente:
*   **TopAppBar:** Título 'Pokédex' y botón de actualización (Refresh).
*   **SearchBar:** Barra de búsqueda para filtrar por nombre en tiempo real.
*   **Spinner (Filtro):** Desplegable para seleccionar el tipo de Pokémon.
*   **Indicador de Estado:** Mensaje visual que indica si los datos provienen de la red o caché.
*   **Cuadrícula (Grid):** Presentación tipo álbum a 2 columnas con tarjetas por cada Pokémon.

---

## 3.  Esquemas Estructurales (Wireframes)

| Componente M3 | Función | Detalles Estructurales |
| :--- | :--- | :--- |
| `Scaffold` | Estructura base | Contiene TopAppBar y Padding general de la pantalla. |
| `TopAppBar` | Título y Acciones | Usa el color dinámico del sistema (`PrimaryContainer`). |
| `OutlinedTextField` | Barra de Búsqueda | Forma redondeada (`RoundedCornerShape(24.dp)`), icono `Search`. |
| `ExposedDropdownMenuBox` | Spinner / Filtro | Componente moderno que reemplaza al Spinner clásico en Material 3. |
| `LazyVerticalGrid` | Lista en Cuadrícula | Layout en malla usando `GridCells.Fixed(2)` y spacing de `12.dp`. |
| `Card` | Tarjetas por Pokémon | Color dinámico que reacciona al tipo del Pokémon (`containerColor`). |

---

## 4.  Resolución de Propuestas de Mejora

### Mejora 1: Mejora a la Interfaz Visual
*   **Implementación:** Se abandonó la típica lista lineal (`LazyColumn`) para utilizar un `LazyVerticalGrid` de 2 columnas, simulando un álbum real. Cada `Card` posee un fondo tonal dinámico (inspirado en Material You) que se adapta al tipo principal del Pokémon (ej. naranja pálido para Fuego, azul para Agua, verde para Planta).

### Mejora 2: Filtrado de las Búsquedas y Llenado del Spinner
*   **Implementación:** 
    *   Se añadió un **Buscador (SearchBar)** implementado con `OutlinedTextField` que filtra por nombre de Pokémon en tiempo real a medida que el usuario escribe.
    *   Se implementó el llenado dinámico del **Spinner** utilizando `ExposedDropdownMenuBox` (estándar de Material 3 para combos de selección) donde se cargan los Tipos de Pokémon ("Agua", "Fuego", "Planta", etc.). Al seleccionar uno, el ViewModel filtra automáticamente la lista en pantalla sin pérdida de rendimiento.

### Mejora 3: Mejora a la Caché y Actualización de Datos
*   **Implementación:** 
    *   Se aplicó un enfoque **Offline-first**. Al abrir la app, el `ViewModel` inyecta instantáneamente datos que simulan estar guardados localmente en caché (Simulando Room).
    *   Se añadió un botón de **Sincronización (Refresh)** en el `TopAppBar`. Al pulsarlo, el ViewModel simula una petición de red con `delay(1500)`, mostrando un `LinearProgressIndicator` (Feedback de carga al usuario).
    *   Al terminar la carga, se integran "nuevos" datos (ej. aparece Mew #151) simulando así la validación y actualización de la base de datos hacia la UI.

---

## 5.  Maquetado Visual y Ejecución
El diseño completo se basa en **Material 3** usando **Kotlin y Jetpack Compose**. 

### Para visualizarlo o testearlo:
1. Clonar el repositorio y abrir en **Android Studio**.
2. Ejecutarlo en el emulador de Android Studio o en un dispositivo Android real. (Nota: Al compilarse tomará el sistema de colores de tu sistema operativo gracias al tema dinámico de Material You).
3. Todo el código referente a la Pokedex se encuentra en la ruta: `app/src/main/java/com/example/moises/ui/pokedex/`
