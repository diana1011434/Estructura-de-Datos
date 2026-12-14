# Semana 3: Notación asintótica y complejidad espacial

**Estructuras de Datos** · TIC42627 · Ing. Diana Carolina Arias Sosa

> O, Ω y Θ: cómo crece el costo cuando n es muy grande.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Estructura-de-Datos/#semana-3

## Objetivos

- Expresar la complejidad con notación O grande.
- Comparar órdenes de crecimiento: O(1), O(log n), O(n), O(n log n), O(n²), O(2ⁿ).
- Analizar el uso de memoria de un algoritmo.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | ¿Cuánto tarda O(n²) con un millón de datos? |
| 40 min | O, Ω, Θ; reglas de simplificación |
| 50 min | Laboratorio: crecimiento de funciones |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso |
| 35 min | Complejidad espacial y recursión |
| 60 min | Taller: clasificar algoritmos |
| 15 min | Quiz |

## ¿Dónde se usa esto?

- **Escoger la librería correcta:** La documentación de Java indica la complejidad de cada operación: ArrayList.get es O(1) y LinkedList.get es O(n). Leerla evita lentitudes.
- **Big Data:** Con millones de registros solo sirven algoritmos O(n log n) o mejores.

## Programa completo en Java: ¿Qué tan rápido crece?

Grafica las funciones de crecimiento O(1), O(log n), O(n), O(n log n), O(n²), O(n³) y O(2ⁿ). Escribe un tamaño n y calcula cuánto tardaría un computador de mil millones de operaciones por segundo con cada una, además de la memoria de un arreglo de n enteros.

![¿Qué tan rápido crece?](../../java/semana-03/CrecimientoAsintotico.png)

Código: [CrecimientoAsintotico.java](../../java/semana-03/CrecimientoAsintotico.java)

Para ejecutarlo: `java CrecimientoAsintotico.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Agrega O(n!) y encuentra el n más grande que se puede resolver en un minuto.
2. Agrega un botón que muestre el n máximo de cada función para un tiempo dado (1 segundo, 1 hora).
3. Grafica en escala logarítmica para ver todas las curvas a la vez.
4. Agrega la complejidad espacial de una matriz n×n y de una lista enlazada.

## Explicación

### O grande

T(n) es O(f(n)) si, para n suficientemente grande, T(n) ≤ c·f(n). En la práctica: se toma el término que más crece y se quitan las constantes. 3n² + 5n + 2 es O(n²).

### Ω y Θ

Ω da una cota inferior (al menos crece así) y Θ una cota ajustada (crece exactamente así, salvo constantes). La búsqueda lineal es O(n) y Ω(1).

### Órdenes comunes

O(1) constante: acceso a un arreglo. O(log n): búsqueda binaria. O(n): recorrer. O(n log n): merge sort. O(n²): burbuja. O(2ⁿ): probar todos los subconjuntos.

### Complejidad espacial

La memoria extra que usa el algoritmo. Invertir un arreglo en el mismo arreglo es O(1) espacial; crear una copia es O(n). La recursión usa espacio en la pila: factorial recursivo es O(n).

## Diagrama: Órdenes de crecimiento (de mejor a peor)

Con n = 1.000.000: O(log n) ≈ 20 pasos, O(n) un millón, O(n²) un billón.

```mermaid
flowchart LR
  A["O(1)"] --> B["O(log n)"] --> C["O(n)"] --> D["O(n log n)"] --> E["O(n²)"] --> F["O(2ⁿ)"] --> G["O(n!)"]
```

## Código de ejemplo

```java
// O(1): no depende de n
int primero(int[] a) { return a[0]; }

// O(n): recorre una vez
int suma(int[] a) { int s = 0; for (int x : a) s += x; return s; }

// O(n²): compara todos los pares
boolean hayRepetidos(int[] a) {
    for (int i = 0; i < a.length; i++)
        for (int j = i + 1; j < a.length; j++)
            if (a[i] == a[j]) return true;
    return false;
}

// O(n log n) tiempo, O(1) espacio extra (si el sort es in-place)
boolean hayRepetidos2(int[] a) {
    java.util.Arrays.sort(a);
    for (int i = 1; i < a.length; i++) if (a[i] == a[i - 1]) return true;
    return false;
}
```

## Ejemplos resueltos

### Ejemplo 1: Tabla de crecimiento

Calcula cuántas operaciones hace cada orden.

```java
int[] ns = {10, 100, 1_000, 1_000_000};
for (int n : ns)
    System.out.printf("n=%,9d  log=%4.0f  n log n=%,14.0f  n²=%,18.0f%n",
        n, Math.log(n) / Math.log(2), n * Math.log(n) / Math.log(2), (double) n * n);
```

Salida / resultado:

```text
n=       10  log=   3  n log n=            33  n²=               100
n=1.000.000  log=  20  n log n=    19.931.569  n²=1.000.000.000.000
```

## Ejercicios de práctica (8)

Intenta cada uno antes de abrir la solución.

### Básico

1. Simplifica: 7n³ + 2n + 100.

<details><summary>Ver solución</summary>

O(n³).

</details>

2. ¿Qué es mejor para n grande: O(n log n) u O(n²)?

<details><summary>Ver solución</summary>

O(n log n).

</details>

3. Complejidad espacial de un algoritmo que crea una copia del arreglo.

<details><summary>Ver solución</summary>

O(n).

</details>

### Intermedio

4. Ordena: 2ⁿ, n log n, 1, n², log n, n.

<details><summary>Ver solución</summary>

1, log n, n, n log n, n², 2ⁿ.

</details>

5. Si un algoritmo O(n²) tarda 2 s con n = 10.000, ¿cuánto tardará con 40.000?

<details><summary>Ver solución</summary>

32 s (16 veces).

</details>

6. Complejidad de buscar en un arreglo ordenado con búsqueda binaria y de recorrerlo.

<details><summary>Ver solución</summary>

O(log n) y O(n).

</details>

### Avanzado

7. Demuestra que 3n² + 10n es O(n²) encontrando c y n₀.

<details><summary>Ver solución</summary>

Para n ≥ 10: 3n² + 10n ≤ 4n², con c = 4 y n₀ = 10.

</details>

8. Fibonacci recursivo es O(2ⁿ) y el iterativo O(n). Mídelo para n = 30, 35 y 40.

<details><summary>Ver solución</summary>

El recursivo se dispara exponencialmente; el iterativo es instantáneo.

</details>

## Taller en clase

1. Simplifica a O grande: 5n³ + 100n² + 7; n + log n; 2ⁿ + n¹⁰; 1000; n log n + 3n.
2. Clasifica por complejidad 8 fragmentos de código.
3. Ordena de menor a mayor crecimiento: n², 2ⁿ, log n, n, n log n, 1, n³.
4. Usa el laboratorio para encontrar el n a partir del cual O(n²) tarda más de un segundo.

## Reto de la semana

Demuestra con la definición que 4n + 10 es O(n) encontrando los valores de c y n₀.

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo propuesto por la docente.

## Lectura

Weiss (2013), capítulo de análisis de algoritmos.

## Videos y recursos

- [Big-O Cheat Sheet](https://www.bigocheatsheet.com/)
- [Buscar en YouTube: notacion big O explicacion](https://www.youtube.com/results?search_query=notacion+big+O+explicacion)
- [Buscar en YouTube: notacion big O explicada](https://www.youtube.com/results?search_query=notacion+big+O+explicada)
- [Buscar en YouTube: complejidad algoritmica ejemplos](https://www.youtube.com/results?search_query=complejidad+algoritmica+ejemplos)
