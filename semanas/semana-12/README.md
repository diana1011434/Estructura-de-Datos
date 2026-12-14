# Semana 12: Árboles binarios de búsqueda

**Estructuras de Datos** · TIC42627 · Ing. Diana Carolina Arias Sosa

> Ordenar mientras se inserta: búsqueda, inserción y eliminación en un ABB.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Estructura-de-Datos/#semana-12

## Objetivos

- Implementar inserción y búsqueda en un ABB.
- Implementar los tres casos de eliminación.
- Analizar por qué un ABB puede degenerar en una lista.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 20 min | Socialización del parcial 2 |
| 35 min | Propiedad del ABB; buscar e insertar |
| 50 min | Laboratorio: ABB |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso |
| 40 min | Eliminar: hoja, un hijo, dos hijos (sucesor) |
| 55 min | Taller: diccionario con ABB |
| 15 min | Quiz |

## Explicación

### Propiedad

En cada nodo, todo lo del subárbol izquierdo es **menor** y todo lo del derecho es **mayor**. Por eso el recorrido inorden entrega los datos ordenados.

### Buscar e insertar

Se compara con la raíz y se baja a la izquierda o a la derecha. Cuesta O(h), donde h es la altura. Si el árbol está balanceado, h ≈ log₂ n.

### Eliminar

Hoja: se quita. Un hijo: el hijo ocupa su lugar. Dos hijos: se reemplaza por su **sucesor inorden** (el menor del subárbol derecho) y se elimina el sucesor.

### Degeneración

Si los datos llegan ordenados (1, 2, 3, 4…), cada nodo queda a la derecha del anterior: la altura es n y las operaciones cuestan O(n). Pruébalo en el laboratorio con “secuencia ordenada”.

## Código de ejemplo

```java
public class ABB {
    private Nodo raiz;

    public void insertar(int x) { raiz = insertar(raiz, x); }
    private Nodo insertar(Nodo n, int x) {
        if (n == null) return new Nodo(x);
        if (x < n.dato) n.izq = insertar(n.izq, x);
        else if (x > n.dato) n.der = insertar(n.der, x);
        return n;                                   // repetidos se ignoran
    }
    public boolean buscar(int x) {
        Nodo n = raiz;
        while (n != null && n.dato != x) n = x < n.dato ? n.izq : n.der;
        return n != null;
    }
    public void eliminar(int x) { raiz = eliminar(raiz, x); }
    private Nodo eliminar(Nodo n, int x) {
        if (n == null) return null;
        if (x < n.dato) n.izq = eliminar(n.izq, x);
        else if (x > n.dato) n.der = eliminar(n.der, x);
        else {
            if (n.izq == null) return n.der;           // hoja o un hijo
            if (n.der == null) return n.izq;
            Nodo s = n.der;                            // dos hijos: sucesor
            while (s.izq != null) s = s.izq;
            n.dato = s.dato;
            n.der = eliminar(n.der, s.dato);
        }
        return n;
    }
}
```

## Taller en clase

1. Inserta a mano 50, 30, 70, 20, 40, 60, 80, 35 y dibuja el ABB. Luego elimina 30 y 50.
2. Implementa el ABB con insertar, buscar, eliminar, mínimo, máximo e inorden.
3. Diccionario español–inglés con un ABB de palabras (`String` y `compareTo`).
4. Inserta 1.000 números aleatorios y 1.000 ordenados; compara las alturas resultantes.

## Reto de la semana

Escribe un método que verifique si un árbol binario cualquiera cumple la propiedad de ABB.

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo. Supletorios del parcial 2 para quienes tengan permiso.

## Lectura

Weiss (2013), capítulo de árboles.

## Videos y recursos

- [VisuAlgo: ABB](https://visualgo.net/es/bst)
- [Buscar en YouTube: arbol binario de busqueda eliminar nodo java](https://www.youtube.com/results?search_query=arbol+binario+de+busqueda+eliminar+nodo+java)

## Código en este repositorio

- [ArbolBinario4](../../ArbolBinario4)
- [ArbolBinario5](../../ArbolBinario5)
- [ArbolBinario6](../../ArbolBinario6)
- [Arbolbinario7](../../Arbolbinario7)
- [Arbolbinario8](../../Arbolbinario8)
