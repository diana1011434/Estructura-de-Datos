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

## ¿Dónde se usa esto?

- **Apps que escalan:** Un algoritmo que tarda 1 segundo con 1.000 usuarios puede tardar 11 días con un millón si es O(n²). Por eso las empresas analizan antes de lanzar.
- **Entrevistas técnicas:** Las empresas de tecnología preguntan siempre el costo de tu solución.

## Material de clase

- [Optimización del cálculo de T(n)](../../material/semana-02/calculo-de-t-n.pdf) (PDF, 1.7 MB)

## Programa completo en Java: Contar operaciones de verdad

Ejecuta cuatro algoritmos para tamaños de n que se duplican (10, 20, 40… 320) y cuenta sus operaciones elementales con un contador. La tabla y la gráfica muestran cómo crece cada uno y se comparan con su fórmula exacta.

![Contar operaciones de verdad](../../java/semana-02/ContadorOperaciones.png)

Código: [ContadorOperaciones.java](../../java/semana-02/ContadorOperaciones.java)

Para ejecutarlo: `java ContadorOperaciones.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Agrega la búsqueda secuencial (peor caso) y verifica que cuenta exactamente n.
2. Agrega un algoritmo con tres ciclos anidados y predice su fórmula antes de ejecutarlo.
3. Mide también el tiempo real con System.nanoTime y compara con las operaciones contadas.
4. Agrega una columna con el cociente cuenta(2n) / cuenta(n) para cada algoritmo.

## Explicación

### ¿Por qué analizar?

El tiempo medido depende del computador, del lenguaje y de otros programas. Contar **operaciones** en función del tamaño de la entrada `n` permite comparar algoritmos de forma justa.

### T(n)

Es la cantidad de operaciones elementales (asignaciones, comparaciones, operaciones aritméticas) que hace el algoritmo para una entrada de tamaño n. Un ciclo de n vueltas con 2 operaciones aporta 2n.

### Ciclos

Simple: n. Anidados de n: n². Triangular (j desde i): n(n+1)/2. Uno que divide a la mitad: log₂ n. Ciclos seguidos se **suman**; ciclos anidados se **multiplican**.

### Mejor, peor y promedio

En la búsqueda lineal el mejor caso es 1 comparación (está al inicio) y el peor n (no está). Casi siempre nos interesa el **peor caso**: es una garantía.

## Diagrama: Cómo contar operaciones

```mermaid
flowchart TD
  A["Fragmento de código"] --> B{"¿Qué tipo de instrucción?"}
  B -- "asignación, comparación, aritmética" --> C["cuesta 1"]
  B -- "ciclo de n vueltas" --> D["n × costo del cuerpo"]
  B -- "ciclos seguidos" --> E["se SUMAN"]
  B -- "ciclos anidados" --> F["se MULTIPLICAN"]
  B -- "ciclo que divide entre 2" --> G["log₂ n vueltas"]
```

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

## Ejemplos resueltos

### Ejemplo 1: T(n) de dos ciclos anidados

Cuenta cuántas veces se ejecuta la instrucción del cuerpo.

```java
int c = 0;
for (int i = 0; i < n; i++)         // n vueltas
    for (int j = 0; j < n; j++)     // n vueltas por cada i
        c++;                        // se ejecuta n · n veces
// T(n) = n²
```

Salida / resultado:

```text
n = 10 -> c = 100
n = 100 -> c = 10.000
```

### Ejemplo 2: Ciclo triangular

j empieza en i.

```java
for (int i = 0; i < n; i++)
    for (int j = i; j < n; j++)
        c++;
// n + (n-1) + ... + 1 = n(n+1)/2
```

Salida / resultado:

```text
n = 10 -> c = 55
```

**Por qué funciona:** la suma de 1 a n es n(n + 1)/2, que sigue creciendo como n².

## Ejercicios de práctica (8)

Intenta cada uno antes de abrir la solución.

### Básico

1. Calcula T(n): `for (i=0;i<n;i++) s+=i;`

<details><summary>Ver solución</summary>

≈ n (más constantes).

</details>

2. T(n) de dos ciclos de n seguidos.

<details><summary>Ver solución</summary>

2n.

</details>

3. ¿Cuántas vueltas da `for (i=1; i<n; i*=2)` con n = 1.024?

<details><summary>Ver solución</summary>

10 (log₂ 1.024).

</details>

### Intermedio

4. T(n) de un ciclo de n con un ciclo interno de 5 vueltas fijas.

<details><summary>Ver solución</summary>

5n.

</details>

5. Cuenta las comparaciones de la búsqueda lineal en el peor caso y en el mejor.

<details><summary>Ver solución</summary>

Peor: n. Mejor: 1.

</details>

6. Mide con System.nanoTime el algoritmo O(n²) para n = 1.000, 2.000 y 4.000. ¿Cuánto crece el tiempo al duplicar n?

<details><summary>Ver solución</summary>

Aproximadamente se multiplica por 4.

</details>

### Avanzado

7. T(n) de: `for(i=1;i<=n;i*=2) for(j=0;j<n;j++) c++;`

<details><summary>Ver solución</summary>

n · log₂ n.

</details>

8. Escribe dos algoritmos para saber si un arreglo tiene un par que sume k: uno O(n²) y otro O(n) con un HashSet.

<details><summary>Ver solución</summary>

O(n): recorre y pregunta si k − a[i] ya está en el conjunto; si no, agrega a[i].

</details>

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
- [Buscar en YouTube: analisis de algoritmos complejidad temporal](https://www.youtube.com/results?search_query=analisis+de+algoritmos+complejidad+temporal)
- [Buscar en YouTube: como calcular T(n)](https://www.youtube.com/results?search_query=como+calcular+T(n))
