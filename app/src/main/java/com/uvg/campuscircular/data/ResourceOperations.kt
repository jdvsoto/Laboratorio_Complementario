package com.uvg.campuscircular.data

import com.uvg.campuscircular.model.Resource

/**
 * Aplica los dos filtros de la pantalla sobre la lista completa.
 *
 * `filter` recorre la lista y conserva únicamente los elementos cuya lambda
 * devuelve true. La lista original no se modifica: se devuelve una nueva.
 *
 * @param selectedCategory categoría elegida, o [ALL_CATEGORIES] para no filtrar.
 * @param availableOnly cuando es true descarta los recursos ya prestados.
 */
fun filterResources(
    resources: List<Resource>,
    selectedCategory: String,
    availableOnly: Boolean
): List<Resource> = resources
    .filter { selectedCategory == ALL_CATEGORIES || it.category == selectedCategory }
    .filter { !availableOnly || it.isAvailable }

/**
 * Cuenta cuántos recursos hay por categoría.
 *
 * `groupBy` produce un Map<String, List<Resource>> agrupando por la clave que
 * devuelve la lambda; `mapValues` reemplaza cada lista por su tamaño para
 * obtener el Map<String, Int> que consume el resumen.
 */
fun countByCategory(resources: List<Resource>): Map<String, Int> = resources
    .groupBy { it.category }
    .mapValues { (_, grouped) -> grouped.size }

/**
 * Categorías disponibles para los botones de filtro.
 *
 * `map` transforma cada Resource en su categoría y `distinct` elimina repetidos,
 * de modo que los botones se generan a partir de los datos y no de una lista fija.
 */
fun categoriesOf(resources: List<Resource>): List<String> = resources
    .map { it.category }
    .distinct()

/**
 * Devuelve una lista nueva en la que el recurso solicitado queda como no disponible.
 *
 * `map` recorre la lista y sustituye únicamente el elemento cuyo id coincide,
 * usando `copy` porque [Resource] es inmutable. Al ser una lista distinta,
 * Compose detecta el cambio de estado y recompone la pantalla.
 */
fun requestResource(resources: List<Resource>, resourceId: Int): List<Resource> = resources
    .map { resource ->
        if (resource.id == resourceId) resource.copy(isAvailable = false) else resource
    }

/**
 * Construye el texto "Tecnología: 2 · Clima: 1 · Laboratorio: 2" del resumen.
 */
fun formatCategorySummary(counts: Map<String, Int>): String = counts.entries
    .joinToString(separator = " · ") { (category, count) -> "$category: $count" }
