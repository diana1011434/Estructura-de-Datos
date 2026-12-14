# Semana 13: Árboles balanceados AVL y otras estructuras jerárquicas

**Estructuras de Datos** · TIC42627 · Ing. Diana Carolina Arias Sosa

> Mantener la altura en O(log n) con rotaciones. Montículos y tries.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Estructura-de-Datos/#semana-13

## Objetivos

- Calcular el factor de balance y detectar desbalances.
- Aplicar rotaciones simples y dobles en un AVL.
- Conocer montículos (heaps) y tries y sus usos.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | ¿Cómo evitar que el ABB degenere? |
| 40 min | Factor de balance; rotaciones simples y dobles |
| 50 min | Laboratorio: modo AVL |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso |
| 40 min | Montículo binario; trie; mención a quadtrees y árboles B |
| 55 min | Taller: rotaciones a mano e implementación |
| 15 min | Quiz |

## ¿Dónde se usa esto?

- **Bases de datos:** Los índices de SQL Server, Oracle y MySQL son árboles B balanceados: garantizan pocas lecturas de disco por búsqueda.
- **Mapas y juegos:** Los quadtrees dividen un mapa en cuadrantes para encontrar rápido los objetos cercanos.

## Programa completo en Java: Árbol AVL frente a ABB

Inserta claves en un árbol AVL: cada nodo muestra su factor de balance y, cuando llega a 2 o −2, se aplica la rotación simple o doble que corresponde. Al lado está el ABB sin balancear con las mismas claves, para comparar alturas; prueba insertar 1 a 10 en orden.

![Árbol AVL frente a ABB](../../java/semana-13/ArbolAVLVisual.png)

Código: [ArbolAVLVisual.java](../../java/semana-13/ArbolAVLVisual.java)

Para ejecutarlo: `java ArbolAVLVisual.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Implementa la eliminación en el AVL con sus rotaciones.
2. Cuenta las rotaciones de cada tipo al insertar 1000 claves al azar.
3. Grafica la altura del AVL y la del ABB a medida que se insertan claves ordenadas.
4. Verifica después de cada operación que todos los factores de balance estén entre −1 y 1.

## Explicación

### AVL

Un ABB donde, en cada nodo, la diferencia de alturas entre los subárboles (factor de balance) es −1, 0 o 1. Garantiza altura O(log n) y operaciones O(log n).

### Rotaciones

Desbalance izquierda-izquierda: rotación simple a la derecha. Derecha-derecha: simple a la izquierda. Izquierda-derecha y derecha-izquierda: rotación **doble**. Cada rotación es O(1).

### Montículo (heap)

Árbol binario completo donde cada padre es menor (min-heap) que sus hijos. Se guarda en un arreglo: hijos de i en 2i+1 y 2i+2. Base de `PriorityQueue` y del heap sort.

### Trie y otras

Un **trie** guarda palabras letra por letra: ideal para autocompletar. Los **quadtrees** dividen el espacio en cuadrantes (mapas, juegos). Los **árboles B** se usan en los índices de las bases de datos.

## Diagrama: Rotación simple a la izquierda (caso derecha-derecha)

```mermaid
flowchart LR
  subgraph Antes["Antes: desbalance en 10"]
    direction TB
    A(("10")) --> B(("20"))
    B --> C(("30"))
  end
  subgraph Despues["Después"]
    direction TB
    D(("20")) --> E(("10"))
    D --> F(("30"))
  end
  Antes ==> Despues
```

## Código de ejemplo

```java
class NodoAVL { int dato, h = 1; NodoAVL izq, der; NodoAVL(int d) { dato = d; } }

class AVL {
    int h(NodoAVL n) { return n == null ? 0 : n.h; }
    int balance(NodoAVL n) { return h(n.izq) - h(n.der); }
    void actualizar(NodoAVL n) { n.h = 1 + Math.max(h(n.izq), h(n.der)); }

    NodoAVL rotarDerecha(NodoAVL y) {
        NodoAVL x = y.izq; y.izq = x.der; x.der = y;
        actualizar(y); actualizar(x); return x;
    }
    NodoAVL rotarIzquierda(NodoAVL x) {
        NodoAVL y = x.der; x.der = y.izq; y.izq = x;
        actualizar(x); actualizar(y); return y;
    }
    NodoAVL insertar(NodoAVL n, int v) {
        if (n == null) return new NodoAVL(v);
        if (v < n.dato) n.izq = insertar(n.izq, v);
        else if (v > n.dato) n.der = insertar(n.der, v);
        else return n;
        actualizar(n);
        int b = balance(n);
        if (b > 1 && v < n.izq.dato) return rotarDerecha(n);                 // II
        if (b < -1 && v > n.der.dato) return rotarIzquierda(n);              // DD
        if (b > 1) { n.izq = rotarIzquierda(n.izq); return rotarDerecha(n); }  // ID
        if (b < -1) { n.der = rotarDerecha(n.der); return rotarIzquierda(n); } // DI
        return n;
    }
}
```

## Ejemplos resueltos

### Ejemplo 1: Min-heap en arreglo

Insertar sube el elemento; extraer baja la raíz.

```java
class MinHeap {
    private int[] h = new int[16];
    private int n = 0;
    void insertar(int x) {
        if (n == h.length) h = java.util.Arrays.copyOf(h, n * 2);
        int i = n++;
        h[i] = x;
        while (i > 0 && h[(i - 1) / 2] > h[i]) {          // sube
            int p = (i - 1) / 2, t = h[p]; h[p] = h[i]; h[i] = t; i = p;
        }
    }
    int extraerMin() {
        int min = h[0];
        h[0] = h[--n];
        int i = 0;
        while (true) {                                      // baja
            int l = 2 * i + 1, r = l + 1, m = i;
            if (l < n && h[l] < h[m]) m = l;
            if (r < n && h[r] < h[m]) m = r;
            if (m == i) break;
            int t = h[m]; h[m] = h[i]; h[i] = t; i = m;
        }
        return min;
    }
}
```

Salida / resultado:

```text
insertar 5, 3, 8, 1 -> extraerMin() = 1, luego 3
```

**Por qué funciona:** las dos operaciones recorren a lo sumo la altura: O(log n).

## Ejercicios de práctica (8)

Intenta cada uno antes de abrir la solución.

### Básico

1. Calcula el factor de balance de cada nodo del ABB 30, 20, 10.

<details><summary>Ver solución</summary>

30: +2 (desbalanceado), 20: +1, 10: 0. Requiere rotación simple a la derecha.

</details>

2. ¿Cuál es la altura máxima de un AVL con 1.000 nodos (aprox.)?

<details><summary>Ver solución</summary>

Alrededor de 1,44 · log₂ 1.000 ≈ 14.

</details>

3. En un heap en arreglo, ¿dónde está el padre del índice 9?

<details><summary>Ver solución</summary>

(9 − 1) / 2 = 4.

</details>

### Intermedio

4. Inserta en AVL: 50, 40, 30, 45, 47. Indica cada rotación.

<details><summary>Ver solución</summary>

30 causa rotación simple derecha en 50; 47 causa rotación doble (izquierda-derecha) en 50.

</details>

5. Heap sort: ordena un arreglo insertando todo en un min-heap y extrayendo.

<details><summary>Ver solución</summary>

O(n log n).

</details>

6. Trie: inserta “casa”, “cama”, “cata” y dibújalo.

<details><summary>Ver solución</summary>

c → a → {s → a, m → a, t → a}: comparten el prefijo “ca”.

</details>

### Avanzado

7. Implementa un trie con insertar y listarConPrefijo para autocompletar.

<details><summary>Ver solución</summary>

Cada nodo tiene un Map<Character, Nodo> y una bandera fin; para listar, baja por el prefijo y recorre en profundidad.

</details>

8. Compara la altura de un ABB y un AVL al insertar 1 a 1.000 en orden.

<details><summary>Ver solución</summary>

ABB: 1.000. AVL: 10.

</details>

## Taller en clase

1. Inserta a mano en un AVL: 10, 20, 30, 40, 50, 25. Indica cada rotación.
2. Implementa el AVL con inserción y verifica con el laboratorio.
3. Implementa un min-heap en arreglo con insertar y extraerMinimo.
4. Implementa un trie con insertar y buscarPorPrefijo para autocompletar nombres.

## Reto de la semana

Agrega la eliminación al AVL, con rebalanceo.

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo propuesto por la docente.

## Lectura

Weiss (2013), capítulos de árboles balanceados y montículos.

## Videos y recursos

- [VisuAlgo: AVL](https://visualgo.net/es/bst)
- [VisuAlgo: montículo binario](https://visualgo.net/es/heap)
- [Buscar en YouTube: arbol AVL rotaciones explicacion](https://www.youtube.com/results?search_query=arbol+AVL+rotaciones+explicacion)
- [Buscar en YouTube: arbol AVL rotaciones paso a paso](https://www.youtube.com/results?search_query=arbol+AVL+rotaciones+paso+a+paso)
- [Buscar en YouTube: heap monticulo binario](https://www.youtube.com/results?search_query=heap+monticulo+binario)

## Código en este repositorio

- [ArbolesAVLRotaciones](../../ArbolesAVLRotaciones)
- [ArbolesAVL1GUI](../../ArbolesAVL1GUI)
- [ArbolBinario9](../../ArbolBinario9)
- [ArbolBinario10](../../ArbolBinario10)
- [ArbolBinario11](../../ArbolBinario11)
- [ArbolBinario12](../../ArbolBinario12)
