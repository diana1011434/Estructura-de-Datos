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

## ¿Dónde se usa esto?

- **Navegador web:** Atrás y adelante entre páginas: una lista doblemente enlazada.
- **Turnos rotativos:** Los juegos por turnos y la planificación round-robin del procesador usan listas circulares.

## Programa completo en Java: Reproductor de música con lista doble circular

Una lista de reproducción implementada como lista doblemente enlazada circular: cada canción conoce la anterior y la siguiente, y la última se enlaza con la primera, así que nunca se llega a null. Avanza, retrocede, agrega canciones, elimina la actual y salta al azar.

![Reproductor de música con lista doble circular](../../java/semana-07/ReproductorCircular.png)

Código: [ReproductorCircular.java](../../java/semana-07/ReproductorCircular.java)

Para ejecutarlo: `java ReproductorCircular.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Agrega el modo "repetir una" y el modo aleatorio sin repetir canciones hasta completar la vuelta.
2. Permite mover la canción actual una posición antes o después cambiando solo referencias.
3. Calcula la duración total recorriendo la lista una sola vez sin dar vueltas infinitas.
4. Guarda y carga la lista desde un archivo de texto.

## Explicación

### Lista doble

Cada nodo tiene referencia al **anterior** y al **siguiente**. Permite recorrer en ambos sentidos y eliminar un nodo en O(1) si ya tienes su referencia. Cuesta más memoria.

### Lista circular

El último nodo apunta de nuevo al primero. Útil para turnos rotativos (juegos por turnos, planificación round-robin del sistema operativo, listas de reproducción en repetición).

### Nodos centinela

Un nodo vacío al inicio y otro al final simplifican el código: ya no hay casos especiales para lista vacía o extremos.

### LinkedList de Java

Es una lista doblemente enlazada. `addFirst`, `addLast`, `removeFirst` son O(1); `get(i)` es O(n). Para recorrer y eliminar a la vez, usa un `Iterator`.

## Diagrama: Lista doblemente enlazada

```mermaid
flowchart LR
  N1(["null"]) --- A["• | Ana | •"]
  A <--> B["• | Luis | •"]
  B <--> C["• | Sofía | •"]
  C --- N2(["null"])
```

## Diagrama: Lista circular

```mermaid
flowchart LR
  A["Jugador 1"] --> B["Jugador 2"] --> C["Jugador 3"] --> D["Jugador 4"] --> A
```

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

## Ejemplos resueltos

### Ejemplo 1: Problema de Josefo

n personas en círculo; se elimina cada k-ésima. ¿Quién queda?

```java
static int josefo(int n, int k) {
    LinkedList<Integer> c = new LinkedList<>();
    for (int i = 1; i <= n; i++) c.add(i);
    int pos = 0;
    while (c.size() > 1) {
        pos = (pos + k - 1) % c.size();
        c.remove(pos);
    }
    return c.getFirst();
}
```

Salida / resultado:

```text
josefo(7, 3) = 4
```

**Por qué funciona:** el módulo hace que la posición dé la vuelta, simulando el círculo.

## Ejercicios de práctica (7)

Intenta cada uno antes de abrir la solución.

### Básico

1. ¿Cuántas referencias tiene cada nodo en una lista doble?

<details><summary>Ver solución</summary>

Dos: anterior y siguiente.

</details>

2. En una lista circular de un solo nodo, ¿a dónde apunta su siguiente?

<details><summary>Ver solución</summary>

A sí mismo.

</details>

### Intermedio

3. Inserta un nodo después de uno dado en una lista doble (cuatro enlaces).

<details><summary>Ver solución</summary>

nuevo.ant = n; nuevo.sig = n.sig; si n.sig no es null, n.sig.ant = nuevo; n.sig = nuevo.

</details>

4. Recorre una lista doble del final al inicio.

<details><summary>Ver solución</summary>

Empieza en la cola y sigue las referencias ant.

</details>

5. Recorre una lista circular una sola vez sin entrar en ciclo infinito.

<details><summary>Ver solución</summary>

do { … n = n.sig; } while (n != inicio);

</details>

### Avanzado

6. Implementa un historial de navegador con atrás, adelante y visitar (visitar borra el “adelante”).

<details><summary>Ver solución</summary>

Lista doble con referencia a la página actual; visitar corta los nodos siguientes.

</details>

7. Implementa una lista doble con nodos centinela y compara la longitud del código con la versión sin centinelas.

<details><summary>Ver solución</summary>

Los centinelas eliminan los casos especiales de lista vacía y extremos.

</details>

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
- [Buscar en YouTube: lista doblemente enlazada java](https://www.youtube.com/results?search_query=lista+doblemente+enlazada+java)
- [Buscar en YouTube: lista circular java](https://www.youtube.com/results?search_query=lista+circular+java)

## Código en este repositorio

- [Listas](../../Listas)
- [Pilas y Colas](../../Pilas%20y%20Colas)
