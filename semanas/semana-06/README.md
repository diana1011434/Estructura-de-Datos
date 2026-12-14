# Semana 6: Listas enlazadas simples

**Estructuras de Datos** · TIC42627 · Ing. Diana Carolina Arias Sosa

> Nodos y referencias: una estructura que crece sin copiar.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Estructura-de-Datos/#semana-6

## Objetivos

- Implementar una lista enlazada simple con nodos.
- Insertar, eliminar y buscar, analizando el costo de cada operación.
- Comparar lista enlazada y arreglo dinámico.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 20 min | Socialización del parcial 1 |
| 35 min | Nodo, cabeza, recorrido; insertar al inicio y al final |
| 50 min | Laboratorio de listas |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso |
| 35 min | Eliminar, buscar, insertar en posición; casos borde |
| 60 min | Taller: implementar ListaEnlazada |
| 15 min | Quiz |

## ¿Dónde se usa esto?

- **Listas que crecen sin copiar:** Un editor de música inserta y quita canciones en medio de la lista sin mover todas las demás: una lista enlazada lo hace en O(1) si ya tienes el nodo.
- **Memoria del sistema operativo:** El sistema operativo lleva los bloques de memoria libres en listas enlazadas.

## Material de clase

- [Taller de listas enlazadas](../../material/semana-06/taller-listas-enlazadas.pdf) (PDF, 0.2 MB)

## Programa completo en Java: Lista enlazada simple

Una lista enlazada simple implementada desde cero con la clase Nodo (dato y siguiente). Inserta al inicio, al final o en una posición, elimina, busca e invierte la lista; los nodos y sus referencias se dibujan con flechas.

![Lista enlazada simple](../../java/semana-06/ListaEnlazadaVisual.png)

Código: [ListaEnlazadaVisual.java](../../java/semana-06/ListaEnlazadaVisual.java)

Para ejecutarlo: `java ListaEnlazadaVisual.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Agrega una referencia cola para que insertarFinal sea O(1).
2. Agrega eliminarDuplicados() y ordenar() (por inserción) sin crear nodos nuevos.
3. Encuentra el nodo del medio con un solo recorrido (dos punteros, uno el doble de rápido).
4. Hazla genérica: Lista, e implementa Iterable para usarla en un for-each.

## Explicación

### Nodo

Un objeto con un **dato** y una **referencia** al siguiente nodo. La lista solo guarda la referencia al primero (cabeza). El último apunta a `null`.

### Insertar

Al inicio: O(1), solo se cambia la cabeza. Al final: O(n) si hay que recorrer; O(1) si se guarda una referencia a la cola. En una posición: O(n) para llegar.

### Eliminar

Se busca el nodo **anterior** al que se va a eliminar y se hace `anterior.siguiente = anterior.siguiente.siguiente`. El recolector de basura libera el nodo saltado.

### Casos borde

Lista vacía, un solo elemento, eliminar la cabeza, eliminar el último. La mayoría de errores (`NullPointerException`) vienen de olvidar uno de ellos.

## Diagrama: Lista enlazada simple

```mermaid
flowchart LR
  H(["cabeza"]) --> A["Ana | •"] --> B["Luis | •"] --> C["Sofía | •"] --> N(["null"])
  T(["cola"]) -.-> C
```

## Diagrama: Eliminar a Luis

Se cambia la referencia del nodo anterior; el nodo saltado lo recoge el recolector de basura.

```mermaid
flowchart LR
  A["Ana | •"] -- "ahora apunta a Sofía" --> C["Sofía | •"]
  A -. "antes" .-> B["Luis | •"]
  B -.-> C
```

## Código de ejemplo

```java
public class ListaEnlazada<T> {
    private static class Nodo<T> {
        T dato; Nodo<T> sig;
        Nodo(T dato) { this.dato = dato; }
    }
    private Nodo<T> cabeza, cola;
    private int n;

    public void agregarInicio(T x) {           // O(1)
        Nodo<T> nuevo = new Nodo<>(x);
        nuevo.sig = cabeza;
        cabeza = nuevo;
        if (cola == null) cola = nuevo;
        n++;
    }
    public void agregarFinal(T x) {            // O(1) gracias a cola
        Nodo<T> nuevo = new Nodo<>(x);
        if (cabeza == null) cabeza = cola = nuevo;
        else { cola.sig = nuevo; cola = nuevo; }
        n++;
    }
    public boolean eliminar(T x) {             // O(n)
        if (cabeza == null) return false;
        if (cabeza.dato.equals(x)) { cabeza = cabeza.sig; if (cabeza == null) cola = null; n--; return true; }
        Nodo<T> aux = cabeza;
        while (aux.sig != null && !aux.sig.dato.equals(x)) aux = aux.sig;
        if (aux.sig == null) return false;
        if (aux.sig == cola) cola = aux;
        aux.sig = aux.sig.sig;
        n--;
        return true;
    }
}
```

## Ejemplos resueltos

### Ejemplo 1: Invertir una lista enlazada

Cambia el sentido de las referencias en una pasada.

```java
public void invertir() {
    Nodo<T> ant = null, act = cabeza;
    cola = cabeza;
    while (act != null) {
        Nodo<T> sig = act.sig;   // guarda el siguiente
        act.sig = ant;           // invierte el enlace
        ant = act;               // avanza
        act = sig;
    }
    cabeza = ant;
}
```

Salida / resultado:

```text
Ana -> Luis -> Sofía  ⇒  Sofía -> Luis -> Ana
```

**Por qué funciona:** tres referencias (anterior, actual, siguiente) permiten invertir sin perder el resto de la lista: O(n) tiempo, O(1) espacio.

## Ejercicios de práctica (8)

Intenta cada uno antes de abrir la solución.

### Básico

1. Dibuja la lista después de agregarInicio(3), agregarInicio(7), agregarFinal(5).

<details><summary>Ver solución</summary>

7 → 3 → 5 → null.

</details>

2. ¿Qué pasa si eliminas la cabeza y no actualizas la referencia cabeza?

<details><summary>Ver solución</summary>

La lista sigue “empezando” en el nodo eliminado: error lógico.

</details>

3. Recorre la lista e imprime cada dato.

<details><summary>Ver solución</summary>

`for (Nodo n = cabeza; n != null; n = n.sig) System.out.println(n.dato);`

</details>

### Intermedio

4. Método contar(T x) que diga cuántas veces aparece x.

<details><summary>Ver solución</summary>

Recorrido con contador y equals.

</details>

5. Método obtener(int i) que devuelva el dato de la posición i.

<details><summary>Ver solución</summary>

Avanza i veces desde la cabeza; valida 0 ≤ i < n.

</details>

6. Elimina todos los nodos con un valor dado.

<details><summary>Ver solución</summary>

Primero quita los de la cabeza en un while; luego recorre saltando los que coinciden.

</details>

### Avanzado

7. Detecta si una lista tiene un ciclo (algoritmo de la tortuga y la liebre).

<details><summary>Ver solución</summary>

Una referencia avanza de a 1 y otra de a 2; si se encuentran, hay ciclo.

</details>

8. Mezcla dos listas ordenadas en una sola ordenada sin crear nodos nuevos.

<details><summary>Ver solución</summary>

Compara las cabezas y enlaza el menor; avanza en esa lista.

</details>

## Taller en clase

1. Implementa `ListaEnlazada<T>` con agregarInicio, agregarFinal, eliminar, buscar, tamanio y toString.
2. Agrega `insertarEn(int pos, T x)` y `obtener(int pos)`.
3. Escribe `invertir()` que invierta la lista cambiando los enlaces, en O(n) y sin crear nodos nuevos.
4. Tabla comparativa de costos: arreglo dinámico vs. lista enlazada.

## Reto de la semana

Encuentra el elemento del medio de una lista en una sola pasada (dos referencias: una avanza de a uno y otra de a dos).

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo. Supletorios del parcial 1 para quienes tengan permiso.

## Lectura

Weiss (2013), capítulo de listas.

## Videos y recursos

- [VisuAlgo: lista enlazada](https://visualgo.net/es/list)
- [Buscar en YouTube: lista enlazada simple java implementacion](https://www.youtube.com/results?search_query=lista+enlazada+simple+java+implementacion)
- [Buscar en YouTube: lista enlazada simple java](https://www.youtube.com/results?search_query=lista+enlazada+simple+java)
- [Buscar en YouTube: invertir lista enlazada](https://www.youtube.com/results?search_query=invertir+lista+enlazada)

## Código en este repositorio

- [Listas](../../Listas)
- [ListasPokemon](../../ListasPokemon)
- [Pila, Cola y Listas.pdf](../../Pila,%20Cola%20y%20Listas.pdf)
