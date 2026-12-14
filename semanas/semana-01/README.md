# Semana 1: Presentación del curso y tipos abstractos de datos

**Estructuras de Datos** · TIC42627 · Ing. Diana Carolina Arias Sosa

> Por qué importan las estructuras de datos, repaso de Java y POO, y el concepto de TAD.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Estructura-de-Datos/#semana-1

## Objetivos

- Conocer la metodología, la evaluación y el proyecto del curso.
- Repasar clases, objetos, referencias y genéricos en Java.
- Definir tipo abstracto de datos (TAD) y separar interfaz de implementación.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 20 min | Presentación del curso y del proyecto |
| 35 min | ¿Por qué Waze, Google y Spotify dependen de estructuras de datos? |
| 50 min | Diagnóstico: repaso de POO en Java |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso |
| 40 min | TAD: operaciones y especificación; genéricos  |
| 55 min | Taller: TAD Conjunto con un arreglo |
| 15 min | Quiz |

## Explicación

### Estructura de datos

Una forma de organizar datos en memoria para usarlos eficientemente. La elección correcta puede hacer que un programa responda en milisegundos en lugar de horas.

### Tipo abstracto de datos

Un TAD define **qué** operaciones ofrece (y qué hace cada una) sin decir **cómo** se implementa. Ejemplo: el TAD Pila ofrece push, pop, peek e isEmpty; se puede implementar con arreglo o con lista enlazada.

### Interfaz e implementación

En Java el TAD se expresa con una `interface` y cada implementación con una clase. Quien usa la estructura depende de la interfaz, no de los detalles.

### Genéricos

`class Caja<T>` permite que una estructura guarde cualquier tipo de objeto con seguridad de tipos: `Caja<String>`, `Caja<Estudiante>`.

## Código de ejemplo

```java
public interface Conjunto<T> {
    boolean agregar(T x);     // false si ya estaba
    boolean contiene(T x);
    boolean eliminar(T x);
    int tamanio();
}

public class ConjuntoArreglo<T> implements Conjunto<T> {
    private Object[] datos = new Object[10];
    private int n = 0;

    public boolean agregar(T x) {
        if (contiene(x)) return false;
        if (n == datos.length) datos = java.util.Arrays.copyOf(datos, n * 2);
        datos[n++] = x;
        return true;
    }
    public boolean contiene(T x) {
        for (int i = 0; i < n; i++) if (datos[i].equals(x)) return true;
        return false;
    }
    public boolean eliminar(T x) {
        for (int i = 0; i < n; i++)
            if (datos[i].equals(x)) { datos[i] = datos[--n]; datos[n] = null; return true; }
        return false;
    }
    public int tamanio() { return n; }
}
```

## Taller en clase

1. Escribe la especificación (operaciones, entradas, salidas, precondiciones) del TAD Fracción.
2. Implementa `ConjuntoArreglo` y pruébalo con `String` y con `Integer`.
3. Agrega la operación `union(Conjunto otro)`.
4. Explica por qué el usuario de `Conjunto` no necesita saber que por dentro hay un arreglo.

## Reto de la semana

Implementa el mismo TAD Conjunto con un `ArrayList` y compara el código.

## Evidencia de aprendizaje

Taller de diagnóstico subido al aula virtual.

## Trabajo autónomo

Verifica que tienes JDK 21 y NetBeans o Eclipse funcionando. Repasa clases, herencia e interfaces.

## Videos y recursos

- [VisuAlgo: visualizaciones de estructuras de datos](https://visualgo.net/es)
- [Buscar en YouTube: tipo abstracto de datos explicacion](https://www.youtube.com/results?search_query=tipo+abstracto+de+datos+explicacion)

## Código en este repositorio

- [TallerPOO](../../TallerPOO)
- [POO Banco Virtual](../../POO%20Banco%20Virtual)
- [POO Gestión de Estudiantes](../../POO%20Gestión%20de%20Estudiantes)
