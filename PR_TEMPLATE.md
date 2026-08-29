# Plantilla de descripción del Pull Request

> Copia el contenido de abajo (desde la línea `## Laboratorio objetivo`) y pégalo en la
> descripción del PR al finalizar el laboratorio. Completa **todos** los apartados.
>
> Título exacto del PR: `Lab X - Recuperación - Campus Circular`
> (reemplaza `X` por 1, 2, 3, 5, 6 o 7 — el Lab 4 no es elegible).
>
> Recuerda: `base` = `main`, `compare` = `complementary-lab`, y **no** presiones
> *Merge pull request*.

---

## Laboratorio objetivo

- Laboratorio que deseo recuperar: **Lab X**
- Nota previa obtenida en ese laboratorio: **XX / 100**
- Nota registrada = `max(nota previa, nota de Campus Circular)`

## Evidencia obligatoria del laboratorio objetivo

<!-- Deja solo el bloque del laboratorio que declaraste arriba y llena las rutas. -->

**Si es Lab 1** — `val`/`var`, tipos, una función, `if`/`when` y un ciclo:
- `val`/`var` y tipos: `archivo.kt:línea`
- Función: `nombreDeLaFuncion()` en `archivo.kt:línea`
- `if` o `when`: `archivo.kt:línea`
- Ciclo: `archivo.kt:línea`

**Si es Lab 2** — `data class`, tipos coherentes, `note` nullable, sin `!!`:
- `data class Resource`: `archivo.kt:línea`
- Manejo seguro de `note` con `?.` / `?:`: `Resource.displayNote()` en `archivo.kt:línea`

**Si es Lab 3** — `List`, `filter`, `map`, `groupBy`, lambdas y función de extensión:
- `filter`: `filterResources()` en `archivo.kt:línea`
- `map`: `archivo.kt:línea`
- `groupBy`: `countByCategory()` en `archivo.kt:línea`
- Función de extensión: `Resource.displayNote()` en `archivo.kt:línea`
- Dónde se ven los resultados en la UI: `archivo.kt:línea`

**Si es Lab 5** — Activity, `setContent`, composables, `Preview`, `Column`/`Row`/`Box`,
`Modifier`, cuatro callbacks del ciclo de vida e `Intent` implícito:
- `MainActivity` y `setContent`: `MainActivity.kt:línea`
- `@Preview` de `CampusCircularContent`: `archivo.kt:línea`
- Contenedores `Column` / `Row` / `Box`: `archivo.kt:línea`
- `Modifier` exterior: `archivo.kt:línea`
- Cuatro callbacks con `Log.d` (`onCreate`, `onStart`, `onResume`, `onPause`/`onStop`/`onDestroy`):
  `MainActivity.kt:línea`
- Botón con `Intent` implícito hacia `https://developer.android.com/kotlin`: `archivo.kt:línea`

**Si es Lab 6** — `remember`, `mutableStateOf` y dos interacciones con recomposición:
- `remember { mutableStateOf(...) }`: `archivo.kt:línea`
- Interacción 1 (filtro de categoría / disponibilidad): `archivo.kt:línea`
- Interacción 2 (botón "Solicitar" cambia la disponibilidad): `archivo.kt:línea`

**Si es Lab 7** — state hoisting:
- Estado conservado en `CampusCircularScreen`: `archivo.kt:línea`
- `CampusCircularContent` sin estado propio (solo valores y callbacks): `archivo.kt:línea`
- Callback que sube desde `ResourceCard`: `onResourceRequested` en `archivo.kt:línea`

## Consulta o decisión registrada

- **Qué necesitaba comprender:**
- **Qué decisión tomé:**
- **En qué archivo o función se observa:** `archivo.kt` → `nombreDeLaFuncion()`

## Uso de IA

- **¿Usé una herramienta de IA?** Sí / No
- **Herramienta:**
- **Para qué la usé:**
- **Qué verifiqué o modifiqué por mi cuenta:**

## Checklist final

- [ ] La aplicación compila y contiene los datos, el valor nulo y las transformaciones solicitadas.
- [ ] La pantalla muestra encabezado, resumen, filtros, tarjetas y estado vacío.
- [ ] "Solicitar" cambia la disponibilidad y actualiza la pantalla.
- [ ] El estado permanece en `CampusCircularScreen`, los callbacks actualizan la UI y existe un `@Preview` con recursos.
- [ ] El PR está abierto hacia `main`, sin fusionar, y declara laboratorio objetivo, nota previa, una decisión y uso de IA.
- [ ] Si recupero Lab 5: también incluye los cuatro callbacks y el `Intent` implícito.
