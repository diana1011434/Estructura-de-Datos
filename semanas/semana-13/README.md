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

## Explicación

### AVL

Un ABB donde, en cada nodo, la diferencia de alturas entre los subárboles (factor de balance) es −1, 0 o 1. Garantiza altura O(log n) y operaciones O(log n).

### Rotaciones

Desbalance izquierda-izquierda: rotación simple a la derecha. Derecha-derecha: simple a la izquierda. Izquierda-derecha y derecha-izquierda: rotación **doble**. Cada rotación es O(1).

### Montículo (heap)

Árbol binario completo donde cada padre es menor (min-heap) que sus hijos. Se guarda en un arreglo: hijos de i en 2i+1 y 2i+2. Base de `PriorityQueue` y del heap sort.

### Trie y otras

Un **trie** guarda palabras letra por letra: ideal para autocompletar. Los **quadtrees** dividen el espacio en cuadrantes (mapas, juegos). Los **árboles B** se usan en los índices de las bases de datos.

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

## Código en este repositorio

- [ArbolesAVLRotaciones](../../ArbolesAVLRotaciones)
- [ArbolesAVL1GUI](../../ArbolesAVL1GUI)
- [ArbolBinario9](../../ArbolBinario9)
- [ArbolBinario10](../../ArbolBinario10)
- [ArbolBinario11](../../ArbolBinario11)
- [ArbolBinario12](../../ArbolBinario12)
