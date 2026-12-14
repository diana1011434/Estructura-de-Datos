# Semana 7: Listas doblemente enlazadas y circulares

**Estructuras de Datos** · TIC42627 · Ing. Diana Carolina Arias Sosa

> Variantes de la lista enlazada y la clase LinkedList de Java.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Estructura-de-Datos/#semana-7

## Objetivos

- Implementar una lista doblemente enlazada.
- Reconocer usos de las listas circulares.
- Usar `LinkedList` e `Iterator` del JDK.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | El historial del navegador: atrás y adelante |
| 40 min | Lista doble: anterior y siguiente; insertar y eliminar |
| 50 min | Laboratorio de listas dobles y circulares |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso |
| 35 min | Listas circulares; LinkedList, ListIterator |
| 60 min | Taller: lista de reproducción de música |
| 15 min | Quiz |

## Explicación

### Lista doble

Cada nodo tiene referencia al **anterior** y al **siguiente**. Permite recorrer en ambos sentidos y eliminar un nodo en O(1) si ya tienes su referencia. Cuesta más memoria.

### Lista circular

El último nodo apunta de nuevo al primero. Útil para turnos rotativos (juegos por turnos, planificación round-robin del sistema operativo, listas de reproducción en repetición).

### Nodos centinela

Un nodo vacío al inicio y otro al final simplifican el código: ya no hay casos especiales para lista vacía o extremos.

### LinkedList de Java

Es una lista doblemente enlazada. `addFirst`, `addLast`, `removeFirst` son O(1); `get(i)` es O(n). Para recorrer y eliminar a la vez, usa un `Iterator`.

## Código de ejemplo

```java
public class ListaReproduccion {
    private static class Nodo {
        String cancion; Nodo ant, sig;
        Nodo(String c) { cancion = c; }
    }
    private Nodo actual;

    public void agregar(String c) {           // lista circular doble
        Nodo n = new Nodo(c);
        if (actual == null) { n.ant = n.sig = n; actual = n; return; }
        Nodo ultimo = actual.ant;
        ultimo.sig = n; n.ant = ultimo;
        n.sig = actual; actual.ant = n;
    }
    public String siguiente() { actual = actual.sig; return actual.cancion; }
    public String anterior()  { actual = actual.ant; return actual.cancion; }
    public void eliminarActual() {            // O(1)
        if (actual.sig == actual) { actual = null; return; }
        actual.ant.sig = actual.sig;
        actual.sig.ant = actual.ant;
        actual = actual.sig;
    }
}
```

## Taller en clase

1. Implementa una lista doblemente enlazada con insertar al inicio, al final, eliminar y recorrer en ambos sentidos.
2. Completa la lista de reproducción circular con un modo “aleatorio”.
3. Resuelve el problema de Josefo con una lista circular: n personas en círculo, se elimina cada k-ésima.
4. Recorre un `LinkedList` y elimina los pares con un `Iterator`.

## Reto de la semana

Implementa un editor de texto mínimo con cursor usando una lista doble de caracteres: insertar, borrar, mover a izquierda y derecha.

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo propuesto por la docente.

## Lectura

Weiss (2013), capítulo de listas.

## Videos y recursos

- [VisuAlgo: lista doblemente enlazada](https://visualgo.net/es/list)
- [Buscar en YouTube: lista doblemente enlazada circular java](https://www.youtube.com/results?search_query=lista+doblemente+enlazada+circular+java)

## Código en este repositorio

- [Listas](../../Listas)
- [Pilas y Colas](../../Pilas%20y%20Colas)
