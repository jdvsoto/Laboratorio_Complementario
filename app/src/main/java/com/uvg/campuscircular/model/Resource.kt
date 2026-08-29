package com.uvg.campuscircular.model

/**
 * Recurso universitario que alguien presta por poco tiempo.
 *
 * [note] es la única propiedad opcional: hay recursos que no necesitan
 * información adicional, por eso su tipo es String? y no String.
 */
data class Resource(
    val id: Int,
    val name: String,
    val category: String,
    val lender: String,
    val isAvailable: Boolean,
    val note: String?
)

/**
 * Función de extensión: convierte [Resource.note] en un texto listo para la tarjeta.
 *
 * Usa `?.let` para transformar la nota solo cuando existe y el operador Elvis `?:`
 * para el caso nulo. Nunca se usa `!!`, así que la app no puede lanzar
 * NullPointerException por esta propiedad.
 */
fun Resource.displayNote(): String = note?.let { "Nota: $it" } ?: "Sin nota adicional"
