# Semana 17: Semana de exámenes finales

**Estructuras de Datos** · TIC42627 · Ing. Diana Carolina Arias Sosa

> Examen final integrador del curso.

**Examen final**

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Estructura-de-Datos/#semana-17

## Objetivos

- Demostrar el dominio de las estructuras de datos del curso y su análisis.
- Revisar tu desempeño y planear los siguientes cursos.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | Indicaciones del examen |
| 100 min | Examen final individual |
| 5 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 40 min | Revisión del examen y notas definitivas |
| 40 min | Ruta: algoritmos, bases de datos, programación competitiva |
| 40 min | Evaluación del curso por parte de los estudiantes |

## Explicación

### Qué entra

Análisis de algoritmos y notación O; arreglos, ordenamiento y búsqueda; listas, pilas y colas; árboles, ABB y AVL; tablas hash; grafos, BFS, DFS y Dijkstra. Incluye ejercicios a mano y código.

### Cómo prepararte

Repite los quices, practica a mano inserciones en ABB/AVL y tablas hash, y recorridos de grafos. Ten claro el costo de cada operación.

## Diagrama: ¿Qué estructura uso?

```mermaid
flowchart TD
  Q{"¿Qué necesitas?"} --> A["Buscar por clave en O(1)"] --> H["HashMap / HashSet"]
  Q --> B["Datos ordenados y búsqueda O(log n)"] --> T["TreeMap / AVL"]
  Q --> C["Siempre el más prioritario"] --> P["PriorityQueue"]
  Q --> D["Último en entrar, primero en salir"] --> S["Pila"]
  Q --> E["Primero en entrar, primero en salir"] --> C2["Cola"]
  Q --> F["Relaciones entre elementos"] --> G["Grafo"]
  Q --> I["Acceso por índice"] --> R["Arreglo / ArrayList"]
```

## Ejercicios de práctica (6)

Intenta cada uno antes de abrir la solución.

### Básico

1. Complejidad de buscar en: arreglo desordenado, arreglo ordenado, ABB balanceado, tabla hash.

<details><summary>Ver solución</summary>

O(n), O(log n), O(log n), O(1) promedio.

</details>

2. ¿Qué recorrido de un ABB entrega los datos ordenados?

<details><summary>Ver solución</summary>

Inorden.

</details>

### Intermedio

3. Inserta en AVL: 10, 20, 30, 40, 50, 25 y dibuja el resultado.

<details><summary>Ver solución</summary>

Raíz 30; izquierda 20 (10, 25); derecha 40 (50).

</details>

4. Inserta en una tabla hash de tamaño 7 (sondeo lineal): 50, 700, 76, 85, 92, 73, 101.

<details><summary>Ver solución</summary>

50→1, 700→0, 76→6, 85→2 (1 ocupado), 92→3, 73→4, 101→5.

</details>

### Avanzado

5. Diseña la estructura de datos de una red de bibliotecas: catálogo, préstamos, reservas y rutas entre sedes. Justifica cada estructura.

<details><summary>Ver solución</summary>

Catálogo: HashMap por ISBN + TreeMap por título; reservas: cola por libro; préstamos vencidos: PriorityQueue por fecha; sedes: grafo con Dijkstra.

</details>

6. Resuelve con la estructura adecuada: ¿cuál es el producto más vendido en cada ciudad de un archivo de un millón de ventas?

<details><summary>Ver solución</summary>

HashMap<Ciudad, HashMap<Producto, Integer>> y luego el máximo de cada mapa interno: O(n).

</details>

## Taller en clase

1. Arma tu tabla final de costos de todas las estructuras del curso.
2. Resuelve a mano: inserción AVL de 6 números, tabla hash de tamaño 7 y Dijkstra en un grafo de 6 vértices.

## Evidencia de aprendizaje

Examen final (15 %). Límite de calificaciones del tercer corte y definitivas según el calendario académico.

## Videos y recursos

- [VisuAlgo](https://visualgo.net/es)
- [Buscar en YouTube: estructuras de datos repaso examen](https://www.youtube.com/results?search_query=estructuras+de+datos+repaso+examen)
