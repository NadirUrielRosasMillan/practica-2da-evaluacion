package com.example.moises.ui.pokedex

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class PokedexUiState(
    val isLoading: Boolean = false,
    val isCachedData: Boolean = true, // Indica si los datos vienen de caché local
    val pokemonList: List<Pokemon> = emptyList(),
    val searchQuery: String = "",
    val selectedType: String = "Todos",
    val availableTypes: List<String> = listOf("Todos", "Fuego", "Agua", "Planta", "Eléctrico", "Normal", "Veneno", "Hada", "Fantasma", "Dragón", "Volador", "Psíquico")
)

class PokedexViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(PokedexUiState())
    val uiState: StateFlow<PokedexUiState> = _uiState.asStateFlow()

    private var fullCachedList = emptyList<Pokemon>()

    init {
        // Simular carga inicial desde la Caché (Room/DataStore local)
        loadFromCache()
    }

    private fun loadFromCache() {
        fullCachedList = mockPokemonList
        applyFilters()
    }

    // Mejora 2: Filtrado por búsqueda y Spinner (Tipo)
    fun onSearchQueryChanged(query: String) {
        _uiState.value = _uiState.value.copy(searchQuery = query)
        applyFilters()
    }

    fun onTypeSelected(type: String) {
        _uiState.value = _uiState.value.copy(selectedType = type)
        applyFilters()
    }

    private fun applyFilters() {
        val currentState = _uiState.value
        var filteredList = fullCachedList

        // Filtrar por Spinner (Tipo)
        if (currentState.selectedType != "Todos") {
            filteredList = filteredList.filter { it.types.contains(currentState.selectedType) }
        }

        // Filtrar por Búsqueda (Nombre)
        if (currentState.searchQuery.isNotBlank()) {
            filteredList = filteredList.filter {
                it.name.contains(currentState.searchQuery, ignoreCase = true)
            }
        }

        _uiState.value = currentState.copy(pokemonList = filteredList)
    }

    // Mejora 3: Actualización de datos del servidor y actualización de Caché
    fun refreshDataFromServer() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)

            // Simulamos llamada de red de 1.5 segundos
            delay(1500)

            // Simulamos que el servidor devolvió un nuevo Pokémon (ej. actualización de caché)
            val updatedList = mockPokemonList.toMutableList().apply {
                if (none { it.id == 151 }) add(Pokemon(151, "Mew", listOf("Psíquico")))
            }

            fullCachedList = updatedList
            _uiState.value = _uiState.value.copy(
                isLoading = false,
                isCachedData = false // Datos ya son frescos del servidor
            )
            applyFilters()
        }
    }
}
