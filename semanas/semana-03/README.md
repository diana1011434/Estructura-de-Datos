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

## Explicación

### O grande

T(n) es O(f(n)) si, para n suficientemente grande, T(n) ≤ c·f(n). En la práctica: se toma el término que más crece y se quitan las constantes. 3n² + 5n + 2 es O(n²).

### Ω y Θ

Ω da una cota inferior (al menos crece así) y Θ una cota ajustada (crece exactamente así, salvo constantes). La búsqueda lineal es O(n) y Ω(1).

### Órdenes comunes

O(1) constante: acceso a un arreglo. O(log n): búsqueda binaria. O(n): recorrer. O(n log n): merge sort. O(n²): burbuja. O(2ⁿ): probar todos los subconjuntos.

### Complejidad espacial

La memoria extra que usa el algoritmo. Invertir un arreglo en el mismo arreglo es O(1) espacial; crear una copia es O(n). La recursión usa espacio en la pila: factorial recursivo es O(n).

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
