package com.uvg.campuscircular.data

import com.uvg.campuscircular.model.Resource

/** Texto que representa la ausencia de filtro de categoría. */
const val ALL_CATEGORIES = "Todas"

/**
 * Datos mock que viven solo en memoria. Si la app se cierra, los cambios se pierden.
 *
 * Cumple las condiciones del laboratorio: cinco recursos, tres categorías distintas,
 * dos recursos no disponibles (ids 2 y 5) y dos recursos con note = null (ids 3 y 5).
 */
val sampleResources: List<Resource> = listOf(
    Resource(
        id = 1,
        name = "Calculadora científica",
        category = "Tecnología",
        lender = "Ana",
        isAvailable = true,
        note = "Incluye estuche"
    ),
    Resource(
        id = 2,
        name = "Cargador USB-C",
        category = "Tecnología",
        lender = "Luis",
        isAvailable = false,
        note = "Cable de 1 metro"
    ),
    Resource(
        id = 3,
        name = "Paraguas",
        category = "Clima",
        lender = "María",
        isAvailable = true,
        note = null
    ),
    Resource(
        id = 4,
        name = "Bata de laboratorio",
        category = "Laboratorio",
        lender = "Carlos",
        isAvailable = true,
        note = "Talla M"
    ),
    Resource(
        id = 5,
        name = "Gafas de protección",
        category = "Laboratorio",
        lender = "Sofía",
        isAvailable = false,
        note = null
    )
)
