package com.example.moises.ui.pokedex

data class Pokemon(
    val id: Int,
    val name: String,
    val types: List<String>
)

val mockPokemonList = listOf(
    Pokemon(1, "Bulbasaur", listOf("Planta", "Veneno")),
    Pokemon(4, "Charmander", listOf("Fuego")),
    Pokemon(7, "Squirtle", listOf("Agua")),
    Pokemon(25, "Pikachu", listOf("Eléctrico")),
    Pokemon(39, "Jigglypuff", listOf("Normal", "Hada")),
    Pokemon(94, "Gengar", listOf("Fantasma", "Veneno")),
    Pokemon(133, "Eevee", listOf("Normal")),
    Pokemon(143, "Snorlax", listOf("Normal")),
    Pokemon(149, "Dragonite", listOf("Dragón", "Volador")),
    Pokemon(150, "Mewtwo", listOf("Psíquico"))
)
