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

## ¿Dónde se usa esto?

- **Google Maps:** Guarda las calles como un grafo y usa colas de prioridad para encontrar la ruta más corta en milisegundos.
- **Tu celular:** Los contactos se buscan con estructuras ordenadas; el historial de “atrás” es una pila; las notificaciones, una cola.
- **Bases de datos:** Los índices de una base de datos son árboles B: por eso una consulta entre millones de filas responde al instante.

## Material de clase

- [Presentación del curso](../../material/semana-01/presentacion-del-curso.pdf) (PDF, 5.1 MB)
- [Tabla de estructuras de datos](../../material/semana-01/tabla-de-estructuras.pdf) (PDF, 0.3 MB)
- [Libro: estructuras de datos y algoritmos en Java (avance)](../../material/semana-01/libro-estructuras.pdf) (PDF, 3.9 MB)
- [Descargar Java (JDK 21 LTS, Eclipse Temurin)](https://adoptium.net/es/temurin/releases/?version=21) (enlace oficial)
- [Descargar Eclipse IDE for Java Developers](https://www.eclipse.org/downloads/packages/) (enlace oficial)
- [Descargar Apache NetBeans](https://netbeans.apache.org/front/main/download/) (enlace oficial)
- [VisuAlgo: animaciones de estructuras de datos](https://visualgo.net/es) (enlace oficial)

## Programa completo en Java: El TAD Fracción

Un tipo abstracto de datos completo: los datos de la fracción quedan ocultos (private) y solo se usan con sus operaciones. El invariante —denominador positivo y fracción simplificada— se garantiza en el constructor. Las fracciones y el resultado se dibujan como tortas.

![El TAD Fracción](../../java/semana-01/TADFraccion.png)

Código: [TADFraccion.java](../../java/semana-01/TADFraccion.java)

Para ejecutarlo: `java TADFraccion.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Agrega las operaciones comparar(otra) y equals, respetando el invariante.
2. Agrega potencia(n) con exponentes negativos.
3. Crea el TAD Polinomio con sumar, multiplicar y evaluar(x).
4. Escribe la especificación del TAD (nombre, operaciones, precondiciones y poscondiciones) antes de programarlo.

## Explicación

### Estructura de datos

Una forma de organizar datos en memoria para usarlos eficientemente. La elección correcta puede hacer que un programa responda en milisegundos en lugar de horas.

### Tipo abstracto de datos

Un TAD define **qué** operaciones ofrece (y qué hace cada una) sin decir **cómo** se implementa. Ejemplo: el TAD Pila ofrece push, pop, peek e isEmpty; se puede implementar con arreglo o con lista enlazada.

### Interfaz e implementación

En Java el TAD se expresa con una `interface` y cada implementación con una clase. Quien usa la estructura depende de la interfaz, no de los detalles.

### Genéricos

`class Caja<T>` permite que una estructura guarde cualquier tipo de objeto con seguridad de tipos: `Caja<String>`, `Caja<Estudiante>`.

## Diagrama: Mapa de estructuras del curso

Cada familia resuelve un tipo de problema distinto.

```mermaid
flowchart TD
  E["Estructuras de datos"] --> L["Lineales"]
  E --> J["Jerárquicas"]
  E --> H["Hash"]
  E --> G["Grafos"]
  L --> A["Arreglos"]
  L --> LE["Listas enlazadas"]
  L --> P["Pilas"]
  L --> C["Colas"]
  J --> AB["Árboles binarios"]
  J --> ABB["ABB y AVL"]
  J --> HP["Montículos"]
```

## Diagrama: TAD: interfaz e implementaciones

```mermaid
classDiagram
  class Pila~T~ {
    <<interface>>
    +push(T x) void
    +pop() T
    +peek() T
    +isEmpty() boolean
  }
  class PilaArreglo~T~
  class PilaEnlazada~T~
  Pila <|.. PilaArreglo
  Pila <|.. PilaEnlazada
```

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

## Ejemplos resueltos

### Ejemplo 1: El mismo TAD, dos implementaciones

Quien usa la pila no sabe si por dentro hay un arreglo o nodos.

```java
Pila<String> historial = new PilaArreglo<>();   // o new PilaEnlazada<>()
historial.push("inicio");
historial.push("semana-3");
historial.push("semana-4");
System.out.println("Atrás -> " + historial.pop());   // semana-4
System.out.println("Ahora en " + historial.peek());  // semana-3
```

Salida / resultado:

```text
Atrás -> semana-4
Ahora en semana-3
```

**Por qué funciona:** el código del cliente depende de la interfaz Pila, no de la clase concreta.

## Ejercicios de práctica (8)

Intenta cada uno antes de abrir la solución.

### Básico

1. ¿Qué es un tipo abstracto de datos?

<details><summary>Ver solución</summary>

Un tipo definido por sus operaciones y su comportamiento, independiente de cómo se implemente.

</details>

2. Da un ejemplo de la vida real de una pila, una cola y un árbol.

<details><summary>Ver solución</summary>

Pila de platos; fila del banco; organigrama de una empresa.

</details>

3. ¿Qué ventaja tiene usar genéricos `<T>`?

<details><summary>Ver solución</summary>

Una sola implementación sirve para cualquier tipo, y el compilador verifica los tipos.

</details>

### Intermedio

4. Especifica el TAD Cola: operaciones, parámetros, retorno y qué pasa si está vacía.

<details><summary>Ver solución</summary>

encolar(T), desencolar(): T (excepción si vacía), frente(): T, estaVacia(): boolean, tamanio(): int.

</details>

5. Implementa la clase genérica `Par<A, B>` con getters y toString.

<details><summary>Ver solución</summary>

`class Par<A,B> { private final A a; private final B b; … }`

</details>

6. Clase Estudiante con equals y hashCode según el código (lo necesitarás en las tablas hash).

<details><summary>Ver solución</summary>

`Objects.equals(codigo, o.codigo)` y `Objects.hash(codigo)`.

</details>

### Avanzado

7. Implementa el TAD Conjunto con un arreglo ordenado y búsqueda binaria en contiene().

<details><summary>Ver solución</summary>

agregar inserta en la posición correcta desplazando; contiene usa Arrays.binarySearch.

</details>

8. Escribe una interfaz genérica Coleccion<T> con agregar, eliminar, contiene y tamanio, e impleméntala dos veces.

<details><summary>Ver solución</summary>

Una con arreglo y otra con ArrayList; un mismo main debe funcionar con ambas.

</details>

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
- [Buscar en YouTube: que son las estructuras de datos](https://www.youtube.com/results?search_query=que+son+las+estructuras+de+datos)
- [Buscar en YouTube: tipos abstractos de datos java genericos](https://www.youtube.com/results?search_query=tipos+abstractos+de+datos+java+genericos)

## Código en este repositorio

- [TallerPOO](../../TallerPOO)
- [POO Banco Virtual](../../POO%20Banco%20Virtual)
- [POO Gestión de Estudiantes](../../POO%20Gestión%20de%20Estudiantes)
