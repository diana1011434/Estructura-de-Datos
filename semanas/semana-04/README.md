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

## Explicación

### Arreglo estático

Tamaño fijo, elementos contiguos en memoria. Acceso por índice en O(1). Insertar o eliminar en medio es O(n) porque hay que desplazar elementos.

### Arreglo dinámico

Como `ArrayList`: cuando se llena, crea uno del doble de tamaño y copia. Esa copia es O(n), pero ocurre pocas veces: agregar al final cuesta O(1) **amortizado**.

### Búsqueda lineal

Funciona en cualquier arreglo. O(n) en el peor caso.

### Búsqueda binaria

Exige el arreglo **ordenado**. Compara con el elemento central y descarta la mitad. O(log n): en un millón de datos, máximo 20 comparaciones.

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

## Código en este repositorio

- [ArregloUnidimensional](../../ArregloUnidimensional)
- [Búsqueda Lineal](../../Búsqueda%20Lineal)
- [Busqueda Binaria](../../Busqueda%20Binaria)
- [Matrices](../../Matrices)
