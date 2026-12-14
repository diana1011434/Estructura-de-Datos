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

## Explicación

### Métodos simples O(n²)

**Burbuja**: compara vecinos e intercambia. **Selección**: busca el mínimo y lo pone en su lugar. **Inserción**: inserta cada elemento en la parte ya ordenada; es O(n) si el arreglo ya está casi ordenado.

### Merge sort

Divide el arreglo en mitades, ordena cada una recursivamente y las mezcla. Siempre O(n log n), pero necesita O(n) de memoria extra. Es estable.

### Quick sort

Escoge un pivote, deja los menores a la izquierda y los mayores a la derecha, y repite en cada lado. O(n log n) en promedio, O(n²) en el peor caso (pivote malo). Muy rápido en la práctica.

### Estabilidad

Un ordenamiento es estable si mantiene el orden original de los elementos iguales. Importa al ordenar por varios criterios (primero por nombre, luego por nota).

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

## Código en este repositorio

- [Ordenamiento de Burbuja (Bubble Sort)](../../Ordenamiento%20de%20Burbuja%20(Bubble%20Sort))
- [Ordenamiento por Selección (Selection Sort)](../../Ordenamiento%20por%20Selección%20(Selection%20Sort))
- [Ordenamiento por Inserción (Insertion Sort)](../../Ordenamiento%20por%20Inserción%20(Insertion%20Sort))
- [Ordenamiento por el Método Merge Sort](../../Ordenamiento%20por%20el%20Método%20Merge%20Sort)
- [Ordenamiento Rápido (Quick Sort)](../../Ordenamiento%20Rápido%20(Quick%20Sort))
- [Ordenamiento por el método SHELL](../../Ordenamiento%20por%20el%20método%20SHELL)
- [MétodosOrdenamientoBusqueda](../../MétodosOrdenamientoBusqueda)
