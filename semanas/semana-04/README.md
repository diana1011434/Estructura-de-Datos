# Semana 4: Arreglos estáticos, dinámicos y búsqueda

**Estructuras de Datos** · TIC42627 · Ing. Diana Carolina Arias Sosa

> Arreglos, ArrayList y su costo; búsqueda lineal y binaria.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Estructura-de-Datos/#semana-4

## Objetivos

- Analizar el costo de las operaciones en arreglos estáticos y dinámicos.
- Implementar un arreglo dinámico que crece al duplicarse.
- Implementar y comparar búsqueda lineal y binaria.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | ¿Qué pasa por dentro cuando ArrayList “crece”? |
| 40 min | Arreglo estático vs. dinámico; costo amortizado |
| 50 min | Taller: implementar MiArrayList |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso |
| 35 min | Búsqueda lineal y binaria; análisis |
| 60 min | Laboratorio y taller de búsqueda |
| 15 min | Quiz |

## ¿Dónde se usa esto?

- **ArrayList por dentro:** Cada vez que agregas a una lista en Java, por debajo hay un arreglo que se duplica cuando se llena.
- **Buscar en un diccionario:** No lees el diccionario desde la A: lo abres por la mitad y descartas. Eso es búsqueda binaria.

## Programa completo en Java: Arreglo dinámico y búsqueda binaria

Un arreglo dinámico ordenado hecho a mano: cuando se llena se duplica su capacidad y se copian los elementos, como hace ArrayList. Se muestra la memoria reservada, el número de copias y el costo amortizado. Incluye la búsqueda binaria animada con lo, hi y mid.

![Arreglo dinámico y búsqueda binaria](../../java/semana-04/ArregloDinamico.png)

Código: [ArregloDinamico.java](../../java/semana-04/ArregloDinamico.java)

Para ejecutarlo: `java ArregloDinamico.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Cambia el crecimiento de ×2 a +10 casillas e inserta 1000 elementos: compara el total de copias.
2. Haz que el arreglo se reduzca a la mitad cuando quede ocupado a menos de un cuarto.
3. Usa búsqueda binaria también para encontrar la posición de inserción.
4. Hazlo genérico: ArregloOrdenado>.

## Explicación

### Arreglo estático

Tamaño fijo, elementos contiguos en memoria. Acceso por índice en O(1). Insertar o eliminar en medio es O(n) porque hay que desplazar elementos.

### Arreglo dinámico

Como `ArrayList`: cuando se llena, crea uno del doble de tamaño y copia. Esa copia es O(n), pero ocurre pocas veces: agregar al final cuesta O(1) **amortizado**.

### Búsqueda lineal

Funciona en cualquier arreglo. O(n) en el peor caso.

### Búsqueda binaria

Exige el arreglo **ordenado**. Compara con el elemento central y descarta la mitad. O(log n): en un millón de datos, máximo 20 comparaciones.

## Diagrama: Búsqueda binaria de 23

```mermaid
flowchart TD
  A["[2, 5, 8, 12, 16, 23, 38, 56, 72, 91]<br>mid = 16"] -- "23 > 16" --> B["[23, 38, 56, 72, 91]<br>mid = 56"]
  B -- "23 < 56" --> C["[23, 38]<br>mid = 23"]
  C -- "encontrado" --> D(["posición 5 en 3 comparaciones"])
```

## Diagrama: Arreglo dinámico que se duplica

```mermaid
flowchart LR
  A["capacidad 4: lleno"] -->|"agregar"| B["nuevo arreglo de 8"]
  B -->|"copiar 4 elementos: O(n)"| C["agregar el quinto: O(1)"]
```

## Código de ejemplo

```java
public class MiArrayList<T> {
    private Object[] datos = new Object[4];
    private int n = 0;

    public void agregar(T x) {                    // O(1) amortizado
        if (n == datos.length) {
            Object[] nuevo = new Object[datos.length * 2];
            System.arraycopy(datos, 0, nuevo, 0, n);  // O(n), pero rara vez
            datos = nuevo;
        }
        datos[n++] = x;
    }
    @SuppressWarnings("unchecked")
    public T obtener(int i) {                     // O(1)
        if (i < 0 || i >= n) throw new IndexOutOfBoundsException(i);
        return (T) datos[i];
    }
    public void insertar(int pos, T x) {          // O(n): desplaza
        agregar(null);
        for (int i = n - 1; i > pos; i--) datos[i] = datos[i - 1];
        datos[pos] = x;
    }
    public int tamanio() { return n; }
}
```

## Ejemplos resueltos

### Ejemplo 1: Búsqueda binaria iterativa

Devuelve la posición o −1.

```java
static int binaria(int[] a, int x) {
    int ini = 0, fin = a.length - 1;
    while (ini <= fin) {
        int mid = ini + (fin - ini) / 2;     // evita desbordamiento
        if (a[mid] == x) return mid;
        if (a[mid] < x) ini = mid + 1; else fin = mid - 1;
    }
    return -1;
}
```

Salida / resultado:

```text
binaria({2,5,8,12,16,23,38,56,72,91}, 23) = 5
```

**Por qué funciona:** cada vuelta descarta la mitad: O(log n).

## Ejercicios de práctica (8)

Intenta cada uno antes de abrir la solución.

### Básico

1. ¿Cuántas comparaciones máximo hace la búsqueda binaria con 1.000 datos?

<details><summary>Ver solución</summary>

10.

</details>

2. ¿Qué devuelve tu búsqueda si el arreglo no está ordenado?

<details><summary>Ver solución</summary>

Un resultado incorrecto: la binaria exige orden.

</details>

3. Costo de insertar al final de un arreglo con espacio libre y en la posición 0.

<details><summary>Ver solución</summary>

O(1) y O(n).

</details>

### Intermedio

4. Búsqueda binaria recursiva.

<details><summary>Ver solución</summary>

Mismo esquema con parámetros ini y fin (ver semana 15 de Programación).

</details>

5. Encuentra la primera posición de un valor repetido con búsqueda binaria.

<details><summary>Ver solución</summary>

Al encontrarlo, guarda la posición y sigue buscando a la izquierda (fin = mid − 1).

</details>

6. Implementa eliminar(int pos) en MiArrayList.

<details><summary>Ver solución</summary>

Desplaza a la izquierda desde pos y decrementa n; pon null en la última posición.

</details>

### Avanzado

7. Busca en una matriz ordenada por filas y columnas en O(filas + columnas).

<details><summary>Ver solución</summary>

Empieza en la esquina superior derecha: si es mayor, ve a la izquierda; si es menor, baja.

</details>

8. Encuentra la raíz cuadrada entera de n con búsqueda binaria.

<details><summary>Ver solución</summary>

Busca el mayor m con m² ≤ n entre 0 y n.

</details>

## Taller en clase

1. Implementa `MiArrayList` con `agregar`, `obtener`, `insertar`, `eliminar` y `tamanio`.
2. Cuenta cuántas copias se hacen al agregar 1.000 elementos empezando con capacidad 4.
3. Implementa la búsqueda binaria iterativa y la recursiva.
4. Compara con el laboratorio las comparaciones de lineal y binaria para 20 y 40 elementos.

## Reto de la semana

Busca en un arreglo ordenado la **primera** aparición de un valor repetido usando búsqueda binaria modificada.

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo propuesto por la docente.

## Lectura

Weiss (2013), capítulos de listas y búsqueda.

## Videos y recursos

- [VisuAlgo: arreglos y búsqueda](https://visualgo.net/es/array)
- [Buscar en YouTube: busqueda binaria explicacion](https://www.youtube.com/results?search_query=busqueda+binaria+explicacion)
- [Buscar en YouTube: busqueda binaria explicacion visual](https://www.youtube.com/results?search_query=busqueda+binaria+explicacion+visual)
- [Buscar en YouTube: arraylist como funciona por dentro](https://www.youtube.com/results?search_query=arraylist+como+funciona+por+dentro)

## Código en este repositorio

- [ArregloUnidimensional](../../ArregloUnidimensional)
- [Búsqueda Lineal](../../Búsqueda%20Lineal)
- [Busqueda Binaria](../../Busqueda%20Binaria)
- [Matrices](../../Matrices)
