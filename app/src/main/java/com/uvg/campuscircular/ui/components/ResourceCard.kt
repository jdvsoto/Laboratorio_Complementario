package com.uvg.campuscircular.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.uvg.campuscircular.model.Resource
import com.uvg.campuscircular.model.displayNote
import com.uvg.campuscircular.ui.theme.CampusCircularTheme

/**
 * Muestra un recurso. No guarda estado: recibe el dato y avisa hacia arriba
 * mediante [onResourceRequested] cuando la persona presiona "Solicitar".
 */
@Composable
fun ResourceCard(
    resource: Resource,
    onResourceRequested: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = resource.name,
                style = MaterialTheme.typography.titleMedium
            )
            Text(text = "Categoría: ${resource.category}")
            Text(text = "Prestador: ${resource.lender}")
            // displayNote() resuelve el caso note = null sin usar !!.
            Text(text = resource.displayNote())

            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (resource.isAvailable) "Estado: Disponible" else "Estado: Prestado"
                )
                Button(
                    onClick = { onResourceRequested(resource.id) },
                    enabled = resource.isAvailable
                ) {
                    Text(text = "Solicitar")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ResourceCardPreview() {
    CampusCircularTheme {
        ResourceCard(
            resource = Resource(
                id = 1,
                name = "Calculadora científica",
                category = "Tecnología",
                lender = "Ana",
                isAvailable = true,
                note = "Incluye estuche"
            ),
            onResourceRequested = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}
