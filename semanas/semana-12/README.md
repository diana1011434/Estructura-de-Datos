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

## ¿Dónde se usa esto?

- **Autocompletar y diccionarios:** Un ABB mantiene las palabras ordenadas y permite buscar, insertar y listar en orden.
- **TreeMap de Java:** `TreeMap` y `TreeSet` son árboles de búsqueda balanceados: mantienen las claves ordenadas.

## Material de clase

- [Árboles binarios de búsqueda y AVL](../../material/semana-12/abb-y-avl.pdf) (PDF, 0.6 MB)

## Programa completo en Java: Árbol binario de búsqueda

Inserta, busca y elimina claves en un ABB implementado desde cero. La búsqueda resalta el camino recorrido; la eliminación cubre los tres casos (hoja, un hijo y dos hijos con el sucesor). El recorrido inorden muestra que las claves salen ordenadas.

![Árbol binario de búsqueda](../../java/semana-12/ArbolBusquedaVisual.png)

Código: [ArbolBusquedaVisual.java](../../java/semana-12/ArbolBusquedaVisual.java)

Para ejecutarlo: `java ArbolBusquedaVisual.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Agrega mínimo, máximo, sucesor y predecesor de una clave.
2. Cuenta cuántas claves hay en un rango [a, b] sin recorrer todo el árbol.
3. Inserta 1, 2, 3… 15 en orden y explica por qué la altura es 15.
4. Verifica si un árbol cualquiera cumple la propiedad de ABB.

## Explicación

### Propiedad

En cada nodo, todo lo del subárbol izquierdo es **menor** y todo lo del derecho es **mayor**. Por eso el recorrido inorden entrega los datos ordenados.

### Buscar e insertar

Se compara con la raíz y se baja a la izquierda o a la derecha. Cuesta O(h), donde h es la altura. Si el árbol está balanceado, h ≈ log₂ n.

### Eliminar

Hoja: se quita. Un hijo: el hijo ocupa su lugar. Dos hijos: se reemplaza por su **sucesor inorden** (el menor del subárbol derecho) y se elimina el sucesor.

### Degeneración

Si los datos llegan ordenados (1, 2, 3, 4…), cada nodo queda a la derecha del anterior: la altura es n y las operaciones cuestan O(n). Pruébalo en el laboratorio con “secuencia ordenada”.

## Diagrama: ABB después de insertar 50, 30, 70, 20, 40, 60, 80

Buscar 60: 60 > 50 → derecha; 60 < 70 → izquierda; encontrado en 3 pasos.

```mermaid
flowchart TD
  A(("50")) --> B(("30"))
  A --> C(("70"))
  B --> D(("20"))
  B --> E(("40"))
  C --> F(("60"))
  C --> G(("80"))
```

## Diagrama: ABB degenerado al insertar 1, 2, 3, 4

Con datos ordenados el ABB se vuelve una lista: O(n).

```mermaid
flowchart TD
  A(("1")) --> B(("2")) --> C(("3")) --> D(("4"))
```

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

## Ejemplos resueltos

### Ejemplo 1: Altura y validación de ABB

Comprueba que un árbol cumpla la propiedad de ABB usando rangos.

```java
static boolean esABB(Nodo n, long min, long max) {
    if (n == null) return true;
    if (n.dato <= min || n.dato >= max) return false;
    return esABB(n.izq, min, n.dato) && esABB(n.der, n.dato, max);
}
// esABB(raiz, Long.MIN_VALUE, Long.MAX_VALUE)
```

**Por qué funciona:** no basta comparar con los hijos: todo el subárbol izquierdo debe ser menor que el ancestro.

## Ejercicios de práctica (8)

Intenta cada uno antes de abrir la solución.

### Básico

1. Inserta 15, 10, 20, 8, 12, 25 en un ABB y dibújalo.

<details><summary>Ver solución</summary>

15 raíz; 10 y 20 hijos; 8 y 12 hijos de 10; 25 hijo derecho de 20.

</details>

2. ¿Dónde está el mínimo de un ABB?

<details><summary>Ver solución</summary>

En el nodo más a la izquierda.

</details>

3. En el ABB anterior elimina 10 (dos hijos). ¿Quién lo reemplaza?

<details><summary>Ver solución</summary>

Su sucesor inorden: 12.

</details>

### Intermedio

4. Método que cuente los nodos con valor entre a y b.

<details><summary>Ver solución</summary>

Recorre podando: si el nodo es menor que a, solo ve a la derecha; si es mayor que b, solo a la izquierda.

</details>

5. Encuentra el k-ésimo menor elemento de un ABB.

<details><summary>Ver solución</summary>

Inorden con un contador; al llegar a k devuelve el dato.

</details>

6. Diccionario español–inglés con TreeMap; muestra todas las palabras en orden.

<details><summary>Ver solución</summary>

`TreeMap<String,String> d = new TreeMap<>(); for (var e : d.entrySet()) …`

</details>

### Avanzado

7. Ancestro común más cercano de dos valores en un ABB.

<details><summary>Ver solución</summary>

Si ambos son menores que el nodo, baja a la izquierda; si ambos son mayores, a la derecha; si no, ese nodo es el ancestro.

</details>

8. Convierte un arreglo ordenado en un ABB balanceado.

<details><summary>Ver solución</summary>

La raíz es el elemento del medio; repite con cada mitad.

</details>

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
- [Buscar en YouTube: arbol binario de busqueda insertar eliminar](https://www.youtube.com/results?search_query=arbol+binario+de+busqueda+insertar+eliminar)
- [Buscar en YouTube: treemap java](https://www.youtube.com/results?search_query=treemap+java)

## Código en este repositorio

- [ArbolBinario4](../../ArbolBinario4)
- [ArbolBinario5](../../ArbolBinario5)
- [ArbolBinario6](../../ArbolBinario6)
- [Arbolbinario7](../../Arbolbinario7)
- [Arbolbinario8](../../Arbolbinario8)
