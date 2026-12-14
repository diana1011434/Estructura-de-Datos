# Semana 2: Análisis de algoritmos: contar operaciones

**Estructuras de Datos** · TIC42627 · Ing. Diana Carolina Arias Sosa

> Medir la eficiencia sin cronómetro: la función T(n).

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Estructura-de-Datos/#semana-2

## Objetivos

- Explicar por qué se analiza un algoritmo independientemente del computador.
- Contar operaciones elementales y escribir T(n).
- Analizar ciclos simples, anidados y logarítmicos.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | Reto: dos algoritmos que hacen lo mismo, ¿cuál es mejor? |
| 40 min | Operaciones elementales, T(n), mejor, peor y caso promedio |
| 50 min | Laboratorio: cuenta las operaciones de verdad |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso |
| 35 min | Medición empírica con System.nanoTime() |
| 60 min | Taller: T(n) de fragmentos de código |
| 15 min | Quiz |

## Explicación

### ¿Por qué analizar?

El tiempo medido depende del computador, del lenguaje y de otros programas. Contar **operaciones** en función del tamaño de la entrada `n` permite comparar algoritmos de forma justa.

### T(n)

Es la cantidad de operaciones elementales (asignaciones, comparaciones, operaciones aritméticas) que hace el algoritmo para una entrada de tamaño n. Un ciclo de n vueltas con 2 operaciones aporta 2n.

### Ciclos

Simple: n. Anidados de n: n². Triangular (j desde i): n(n+1)/2. Uno que divide a la mitad: log₂ n. Ciclos seguidos se **suman**; ciclos anidados se **multiplican**.

### Mejor, peor y promedio

En la búsqueda lineal el mejor caso es 1 comparación (está al inicio) y el peor n (no está). Casi siempre nos interesa el **peor caso**: es una garantía.

## Código de ejemplo

```java
public class Medir {
    static long sumaCuadratica(int n) {     // T(n) ≈ n²
        long s = 0;
        for (int i = 1; i <= n; i++)
            for (int j = 1; j <= i; j++) s++;
        return s;
    }
    static long sumaFormula(int n) {        // T(n) = 1
        return (long) n * (n + 1) / 2;
    }
    public static void main(String[] args) {
        for (int n = 10_000; n <= 80_000; n *= 2) {
            long t0 = System.nanoTime();
            sumaCuadratica(n);
            long t1 = System.nanoTime();
            sumaFormula(n);
            long t2 = System.nanoTime();
            System.out.printf("n=%,d  ciclo: %6.2f ms   fórmula: %6.4f ms%n",
                    n, (t1 - t0) / 1e6, (t2 - t1) / 1e6);
        }
    }
}
```

## Taller en clase

1. Calcula T(n) de cinco fragmentos de código dados en clase.
2. Ejecuta el programa `Medir` y grafica en Excel el tiempo contra n. ¿Qué pasa cuando n se duplica?
3. Escribe un algoritmo que diga si un arreglo tiene elementos repetidos y calcula su T(n) en el peor caso.
4. Mejora el algoritmo anterior ordenando primero y compara.

## Reto de la semana

¿Cuántas veces se ejecuta `c++` en `for(i=1;i<n;i*=2) for(j=0;j<i;j++) c++;`? Pruébalo con el laboratorio y explica el resultado.

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo propuesto por la docente.

## Lectura

Weiss (2013), capítulo de análisis de algoritmos.

## Videos y recursos

- [Buscar en YouTube: analisis de algoritmos conteo de operaciones T(n)](https://www.youtube.com/results?search_query=analisis+de+algoritmos+conteo+de+operaciones+T(n))
