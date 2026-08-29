package com.uvg.campuscircular.ui.screens

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.uvg.campuscircular.data.ALL_CATEGORIES
import com.uvg.campuscircular.data.categoriesOf
import com.uvg.campuscircular.data.countByCategory
import com.uvg.campuscircular.data.filterResources
import com.uvg.campuscircular.data.formatCategorySummary
import com.uvg.campuscircular.data.requestResource
import com.uvg.campuscircular.data.sampleResources
import com.uvg.campuscircular.model.Resource
import com.uvg.campuscircular.ui.components.ResourceCard
import com.uvg.campuscircular.ui.theme.CampusCircularTheme

/**
 * Dueño del estado de la pantalla.
 *
 * Conserva la lista de recursos y los dos filtros. Calcula la lista visible y
 * entrega valores hacia abajo y callbacks hacia arriba, de modo que
 * [CampusCircularContent] no necesita recordar nada por su cuenta.
 */
@Composable
fun CampusCircularScreen(modifier: Modifier = Modifier) {
    var resources by remember { mutableStateOf(sampleResources) }
    var selectedCategory by remember { mutableStateOf(ALL_CATEGORIES) }
    var availableOnly by remember { mutableStateOf(false) }

    val visibleResources = filterResources(resources, selectedCategory, availableOnly)

    CampusCircularContent(
        visibleResources = visibleResources,
        categories = categoriesOf(resources),
        selectedCategory = selectedCategory,
        availableOnly = availableOnly,
        onCategorySelected = { category -> selectedCategory = category },
        onAvailableOnlyChange = { value -> availableOnly = value },
        // Reasignar el estado con una lista nueva es lo que dispara la recomposición.
        onResourceRequested = { id -> resources = requestResource(resources, id) },
        modifier = modifier
    )
}

/**
 * Organiza encabezado, resumen, filtros, resultados y estado vacío.
 *
 * Es un composable sin estado: todo lo que muestra llega por parámetro y todo lo
 * que ocurre se comunica por callback.
 */
@Composable
fun CampusCircularContent(
    visibleResources: List<Resource>,
    categories: List<String>,
    selectedCategory: String,
    availableOnly: Boolean,
    onCategorySelected: (String) -> Unit,
    onAvailableOnlyChange: (Boolean) -> Unit,
    onResourceRequested: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val countsByCategory = countByCategory(visibleResources)
    val availableCount = visibleResources.count { it.isAvailable }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // 1. Encabezado
        Text(
            text = "Campus Circular",
            style = MaterialTheme.typography.headlineMedium
        )

        // 2. Resumen calculado con countByCategory(visibleResources)
        Text(text = "${visibleResources.size} recursos visibles · $availableCount disponibles")
        Text(text = formatCategorySummary(countsByCategory))

        // 3. Filtro de categoría: "Todas" más un botón por cada categoría
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            CategoryButton(
                label = ALL_CATEGORIES,
                isSelected = selectedCategory == ALL_CATEGORIES,
                onClick = { onCategorySelected(ALL_CATEGORIES) }
            )
            categories.forEach { category ->
                CategoryButton(
                    label = category,
                    isSelected = selectedCategory == category,
                    onClick = { onCategorySelected(category) }
                )
            }
        }

        // 4. Filtro de disponibilidad
        Button(onClick = { onAvailableOnlyChange(!availableOnly) }) {
            Text(text = "Solo disponibles: ${if (availableOnly) "SÍ" else "NO"}")
        }

        // 5. Resultados o estado vacío
        if (visibleResources.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 32.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "No hay recursos para los filtros seleccionados")
            }
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                visibleResources.forEach { resource ->
                    ResourceCard(
                        resource = resource,
                        onResourceRequested = onResourceRequested
                    )
                }
            }
        }
    }
}

/** Botón de categoría: relleno cuando está seleccionado, con borde cuando no. */
@Composable
private fun CategoryButton(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    if (isSelected) {
        Button(onClick = onClick) { Text(text = label) }
    } else {
        OutlinedButton(onClick = onClick) { Text(text = label) }
    }
}

@Preview(showBackground = true)
@Composable
fun CampusCircularContentPreview() {
    CampusCircularTheme {
        CampusCircularContent(
            visibleResources = sampleResources,
            categories = categoriesOf(sampleResources),
            selectedCategory = ALL_CATEGORIES,
            availableOnly = false,
            onCategorySelected = {},
            onAvailableOnlyChange = {},
            onResourceRequested = {}
        )
    }
}
