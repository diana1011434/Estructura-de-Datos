# Semana 5: Algoritmos de ordenamiento

**Estructuras de Datos** · TIC42627 · Ing. Diana Carolina Arias Sosa

> Burbuja, selección, inserción, merge sort y quick sort: cómo funcionan y cuánto cuestan.

**Parcial 1 · Entrega 1 del proyecto**

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Estructura-de-Datos/#semana-5

## Objetivos

- Implementar los ordenamientos clásicos.
- Comparar su complejidad y estabilidad.
- Demostrar lo aprendido en el primer parcial y en la entrega 1 del proyecto.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | Ordenar cartas a mano: ¿qué método usas tú? |
| 35 min | O(n²): burbuja, selección, inserción; O(n log n): merge y quick |
| 55 min | Laboratorio: ordenamiento paso a paso |
| 15 min | Repaso para el parcial |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 15 min | Repaso dirigido: dudas de los temas del corte |
| 90 min | Parcial individual escrito y en computador |
| 15 min | Cierre: qué venía en el parcial y cómo se califica |

## ¿Dónde se usa esto?

- **Tiendas en línea:** “Ordenar por precio” o “por más vendidos” ejecuta un algoritmo de ordenamiento sobre miles de productos.
- **Collections.sort:** Java usa TimSort, una mezcla de merge sort e inserción, porque los datos reales suelen venir casi ordenados.

## Programa completo en Java: Visualizador de algoritmos de ordenamiento

Ordena el mismo arreglo con burbuja, selección, inserción, merge sort o quicksort y observa cada comparación (rojo y amarillo) y cada intercambio. Al final compara cuántas comparaciones y escrituras hizo cada algoritmo.

![Visualizador de algoritmos de ordenamiento](../../java/semana-05/VisualizadorOrdenamiento.png)

Código: [VisualizadorOrdenamiento.java](../../java/semana-05/VisualizadorOrdenamiento.java)

Para ejecutarlo: `java VisualizadorOrdenamiento.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Agrega shell sort y heap sort.
2. Agrega un botón para generar arreglos casi ordenados o invertidos y compara cómo se comporta cada algoritmo.
3. Cambia el pivote de quicksort por la mediana de tres y mide la diferencia.
4. Haz una tabla que ejecute los cinco algoritmos sin animación y muestre sus contadores lado a lado.

## Explicación

### Métodos simples O(n²)

**Burbuja**: compara vecinos e intercambia. **Selección**: busca el mínimo y lo pone en su lugar. **Inserción**: inserta cada elemento en la parte ya ordenada; es O(n) si el arreglo ya está casi ordenado.

### Merge sort

Divide el arreglo en mitades, ordena cada una recursivamente y las mezcla. Siempre O(n log n), pero necesita O(n) de memoria extra. Es estable.

### Quick sort

Escoge un pivote, deja los menores a la izquierda y los mayores a la derecha, y repite en cada lado. O(n log n) en promedio, O(n²) en el peor caso (pivote malo). Muy rápido en la práctica.

### Estabilidad

Un ordenamiento es estable si mantiene el orden original de los elementos iguales. Importa al ordenar por varios criterios (primero por nombre, luego por nota).

## Diagrama: Merge sort: dividir y mezclar

log₂ n niveles de división y n trabajo de mezcla en cada nivel: O(n log n).

```mermaid
flowchart TD
  A["38 27 43 3 9 82 10"] --> B["38 27 43 3"]
  A --> C["9 82 10"]
  B --> D["38 27"] --> D2["27 38"]
  B --> E["43 3"] --> E2["3 43"]
  C --> F["9 82"] --> F2["9 82"]
  C --> G["10"]
  D2 --> H["3 27 38 43"]
  E2 --> H
  F2 --> I["9 10 82"]
  G --> I
  H --> J["3 9 10 27 38 43 82"]
  I --> J
```

## Código de ejemplo

```java
static void insercion(int[] a) {                      // O(n²)
    for (int i = 1; i < a.length; i++) {
        int clave = a[i], j = i - 1;
        while (j >= 0 && a[j] > clave) { a[j + 1] = a[j]; j--; }
        a[j + 1] = clave;
    }
}

static void mergeSort(int[] a, int ini, int fin) {     // O(n log n)
    if (ini >= fin) return;
    int mid = (ini + fin) / 2;
    mergeSort(a, ini, mid);
    mergeSort(a, mid + 1, fin);
    int[] tmp = new int[fin - ini + 1];
    int i = ini, j = mid + 1, k = 0;
    while (i <= mid && j <= fin) tmp[k++] = a[i] <= a[j] ? a[i++] : a[j++];
    while (i <= mid) tmp[k++] = a[i++];
    while (j <= fin) tmp[k++] = a[j++];
    System.arraycopy(tmp, 0, a, ini, tmp.length);
}
```

## Ejemplos resueltos

### Ejemplo 1: Quick sort

Partición de Lomuto: el pivote es el último elemento.

```java
static void quick(int[] a, int lo, int hi) {
    if (lo >= hi) return;
    int p = a[hi], i = lo;
    for (int j = lo; j < hi; j++)
        if (a[j] < p) { int t = a[i]; a[i] = a[j]; a[j] = t; i++; }
    int t = a[i]; a[i] = a[hi]; a[hi] = t;     // pivote a su lugar
    quick(a, lo, i - 1);
    quick(a, i + 1, hi);
}
```

Salida / resultado:

```text
{38, 27, 43, 3, 9, 82, 10} -> {3, 9, 10, 27, 38, 43, 82}
```

**Por qué funciona:** después de partir, el pivote queda en su posición definitiva; se repite a cada lado.

### Ejemplo 2: Burbuja con bandera

Si en una pasada no hubo intercambios, ya está ordenado.

```java
static void burbuja(int[] a) {
    boolean cambio = true;
    for (int pasada = 0; pasada < a.length - 1 && cambio; pasada++) {
        cambio = false;
        for (int j = 0; j < a.length - 1 - pasada; j++)
            if (a[j] > a[j + 1]) { int t = a[j]; a[j] = a[j + 1]; a[j + 1] = t; cambio = true; }
    }
}
```

**Por qué funciona:** con un arreglo ya ordenado termina en una pasada: O(n) en el mejor caso.

## Ejercicios de práctica (8)

Intenta cada uno antes de abrir la solución.

### Básico

1. Haz a mano las pasadas de burbuja sobre {5, 1, 4, 2}.

<details><summary>Ver solución</summary>

{1,4,2,5} → {1,2,4,5} → sin cambios.

</details>

2. Haz a mano selección sobre {29, 10, 14, 37, 13}.

<details><summary>Ver solución</summary>

{10,29,14,37,13} → {10,13,14,37,29} → {10,13,14,37,29} → {10,13,14,29,37}.

</details>

3. ¿Cuál es el peor caso de quick sort?

<details><summary>Ver solución</summary>

Cuando el pivote es siempre el menor o el mayor (arreglo ya ordenado con pivote fijo): O(n²).

</details>

### Intermedio

4. Ordena un arreglo de String alfabéticamente con inserción usando compareTo.

<details><summary>Ver solución</summary>

`while (j >= 0 && a[j].compareTo(clave) > 0)`

</details>

5. Ordena estudiantes por nota descendente y, si empatan, por nombre (Comparator encadenado).

<details><summary>Ver solución</summary>

`Comparator.comparingDouble(Est::nota).reversed().thenComparing(Est::nombre)`

</details>

6. Mide el tiempo de burbuja, inserción, merge y Arrays.sort con 50.000 enteros aleatorios.

<details><summary>Ver solución</summary>

Burbuja e inserción tardan segundos; merge y Arrays.sort, milisegundos.

</details>

### Avanzado

7. Implementa counting sort para notas enteras de 0 a 100 en O(n + k).

<details><summary>Ver solución</summary>

Arreglo contador de 101 posiciones y luego reconstruye en orden.

</details>

8. Encuentra el k-ésimo menor elemento sin ordenar todo (quickselect).

<details><summary>Ver solución</summary>

Parte como quick sort y sigue solo por el lado donde está la posición k: O(n) promedio.

</details>

## Taller en clase

1. Implementa burbuja, selección e inserción y cuenta comparaciones e intercambios.
2. Ordena 10.000, 20.000 y 40.000 enteros aleatorios con inserción y con merge sort; mide el tiempo.
3. Ordena una lista de estudiantes por nota con un método estable.
4. Usa el laboratorio con datos ya ordenados: ¿qué método se beneficia?

## Reto de la semana

Implementa quick sort con el pivote como la mediana de tres (primero, medio, último) y compara con el pivote fijo en un arreglo ya ordenado.

## Evidencia de aprendizaje

Parcial del primer corte. Primera entrega del proyecto (sustentación en la sesión 2).

## Lectura

Weiss (2013), capítulo de ordenamiento.

## Videos y recursos

- [VisuAlgo: ordenamiento](https://visualgo.net/es/sorting)
- [Buscar en YouTube: algoritmos de ordenamiento explicacion visual](https://www.youtube.com/results?search_query=algoritmos+de+ordenamiento+explicacion+visual)
- [Buscar en YouTube: algoritmos de ordenamiento visualizacion](https://www.youtube.com/results?search_query=algoritmos+de+ordenamiento+visualizacion)
- [Buscar en YouTube: merge sort quick sort explicacion](https://www.youtube.com/results?search_query=merge+sort+quick+sort+explicacion)

## Código en este repositorio

- [Ordenamiento de Burbuja (Bubble Sort)](../../Ordenamiento%20de%20Burbuja%20(Bubble%20Sort))
- [Ordenamiento por Selección (Selection Sort)](../../Ordenamiento%20por%20Selección%20(Selection%20Sort))
- [Ordenamiento por Inserción (Insertion Sort)](../../Ordenamiento%20por%20Inserción%20(Insertion%20Sort))
- [Ordenamiento por el Método Merge Sort](../../Ordenamiento%20por%20el%20Método%20Merge%20Sort)
- [Ordenamiento Rápido (Quick Sort)](../../Ordenamiento%20Rápido%20(Quick%20Sort))
- [Ordenamiento por el método SHELL](../../Ordenamiento%20por%20el%20método%20SHELL)
- [MétodosOrdenamientoBusqueda](../../MétodosOrdenamientoBusqueda)
