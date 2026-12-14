# Semana 8: Pilas

**Estructuras de Datos** · TIC42627 · Ing. Diana Carolina Arias Sosa

> Último en entrar, primero en salir: implementación y aplicaciones.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Estructura-de-Datos/#semana-8

## Objetivos

- Implementar el TAD Pila con arreglo y con lista enlazada.
- Aplicar pilas a la verificación de paréntesis y la evaluación de expresiones.
- Relacionar la pila con la recursión y el “deshacer”.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | Ctrl+Z, el botón atrás y la pila de platos |
| 40 min | TAD Pila; implementación con arreglo y con nodos |
| 50 min | Laboratorio: pila, paréntesis y postfija |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso |
| 35 min | Notación infija y postfija; algoritmo de conversión |
| 60 min | Taller: calculadora con pilas |
| 15 min | Quiz |

## ¿Dónde se usa esto?

- **Deshacer (Ctrl+Z):** Cada acción se apila; deshacer saca la última.
- **Compiladores:** Verifican que los paréntesis, llaves y corchetes del código estén balanceados con una pila.
- **La pila de llamadas:** Cada vez que un método llama a otro, la JVM apila un marco; un StackOverflowError es literalmente una pila llena.

## Material de clase

- [Pilas y colas en Java](../../material/semana-08/pilas-y-colas.pdf) (PDF, 0.1 MB)

## Programa completo en Java: Calculadora con pilas

Escribe una expresión aritmética: con una pila hecha a mano el programa revisa que los paréntesis estén balanceados, la convierte de infija a postfija y la evalúa. Cada push y pop queda en la tabla, y se dibuja el estado de la pila.

![Calculadora con pilas](../../java/semana-08/CalculadoraPila.png)

Código: [CalculadoraPila.java](../../java/semana-08/CalculadoraPila.java)

Para ejecutarlo: `java CalculadoraPila.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Agrega el operador de potencia ^, que es asociativo por la derecha.
2. Agrega corchetes y llaves al revisar el balanceo.
3. Implementa deshacer y rehacer para la caja de texto con dos pilas.
4. Convierte también a notación prefija.

## Explicación

### LIFO

Last In, First Out. Operaciones: `push` (apilar), `pop` (desapilar), `peek` (ver la cima) e `isEmpty`. Todas O(1).

### Implementaciones

Con arreglo: un índice `tope`; si se llena, se duplica. Con lista enlazada: se inserta y se saca siempre por la cabeza. En Java: `Deque<T> pila = new ArrayDeque<>()` (preferible a la antigua `Stack`).

### Paréntesis balanceados

Se recorre la expresión: cada símbolo que abre se apila; cada uno que cierra debe coincidir con la cima. Al final la pila debe quedar vacía.

### Postfija

En notación postfija (`5 3 + 2 *`) no hacen falta paréntesis. Se evalúa con una pila: los números se apilan y cada operador saca dos operandos y apila el resultado.

## Diagrama: Evaluar 5 3 + 2 * con una pila

```mermaid
flowchart LR
  A["leer 5<br>pila: 5"] --> B["leer 3<br>pila: 5 3"]
  B --> C["leer +<br>saca 3 y 5, apila 8<br>pila: 8"]
  C --> D["leer 2<br>pila: 8 2"]
  D --> E["leer *<br>saca 2 y 8, apila 16<br>pila: 16"]
```

## Código de ejemplo

```java
import java.util.ArrayDeque;
import java.util.Deque;

public class Expresiones {
    static boolean balanceada(String s) {
        Deque<Character> pila = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if ("([{".indexOf(c) >= 0) pila.push(c);
            else if (")]}".indexOf(c) >= 0) {
                if (pila.isEmpty()) return false;
                char a = pila.pop();
                if ("([{".indexOf(a) != ")]}".indexOf(c)) return false;
            }
        }
        return pila.isEmpty();
    }
    static double postfija(String expr) {
        Deque<Double> pila = new ArrayDeque<>();
        for (String t : expr.trim().split("\\s+")) {
            switch (t) {
                case "+" -> pila.push(pila.pop() + pila.pop());
                case "*" -> pila.push(pila.pop() * pila.pop());
                case "-" -> { double b = pila.pop(); pila.push(pila.pop() - b); }
                case "/" -> { double b = pila.pop(); pila.push(pila.pop() / b); }
                default -> pila.push(Double.parseDouble(t));
            }
        }
        return pila.pop();
    }
}
```

## Ejemplos resueltos

### Ejemplo 1: Pila con arreglo

Implementación propia con crecimiento.

```java
public class PilaArreglo<T> {
    private Object[] d = new Object[8];
    private int tope = 0;
    public void push(T x) {
        if (tope == d.length) d = java.util.Arrays.copyOf(d, tope * 2);
        d[tope++] = x;
    }
    @SuppressWarnings("unchecked")
    public T pop() {
        if (tope == 0) throw new RuntimeException("Pila vacía");
        T x = (T) d[--tope];
        d[tope] = null;               // evita retener el objeto
        return x;
    }
    @SuppressWarnings("unchecked")
    public T peek() { if (tope == 0) throw new RuntimeException("Pila vacía"); return (T) d[tope - 1]; }
    public boolean isEmpty() { return tope == 0; }
}
```

**Por qué funciona:** todas las operaciones trabajan en el tope: O(1).

## Ejercicios de práctica (8)

Intenta cada uno antes de abrir la solución.

### Básico

1. Secuencia: push(4), push(9), pop(), push(1), peek(). ¿Qué devuelve peek?

<details><summary>Ver solución</summary>

1.

</details>

2. Convierte a postfija: (2 + 3) × 4.

<details><summary>Ver solución</summary>

2 3 + 4 ×.

</details>

3. Evalúa la postfija 6 2 / 3 +.

<details><summary>Ver solución</summary>

6.

</details>

### Intermedio

4. Invierte una palabra usando una pila.

<details><summary>Ver solución</summary>

Apila cada carácter y luego desapila concatenando.

</details>

5. Verifica si las etiquetas HTML de un texto están balanceadas.

<details><summary>Ver solución</summary>

Apila las que abren; al encontrar una que cierra, compara con la cima.

</details>

6. Convierte un número decimal a binario con una pila.

<details><summary>Ver solución</summary>

Apila los residuos de dividir entre 2 y desapílalos.

</details>

### Avanzado

7. Algoritmo de Shunting Yard: infija a postfija con precedencia y paréntesis.

<details><summary>Ver solución</summary>

Operandos a la salida; operadores a la pila sacando antes los de mayor o igual precedencia; “(” se apila y “)” saca hasta “(”.

</details>

8. Implementa una pila que dé el mínimo en O(1).

<details><summary>Ver solución</summary>

Usa una segunda pila que guarde el mínimo actual en cada push.

</details>

## Taller en clase

1. Implementa `PilaArreglo<T>` y `PilaEnlazada<T>` con la misma interfaz.
2. Verifica paréntesis en expresiones y en código HTML (etiquetas que abren y cierran).
3. Convierte de infija a postfija con el algoritmo de la pila de operadores.
4. Implementa “deshacer” y “rehacer” para un editor con dos pilas.

## Reto de la semana

Invierte una cola usando solo una pila auxiliar.

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo propuesto por la docente.

## Lectura

Weiss (2013), capítulo de pilas y colas.

## Videos y recursos

- [VisuAlgo: pila](https://visualgo.net/es/list)
- [Buscar en YouTube: pilas estructura de datos java aplicaciones](https://www.youtube.com/results?search_query=pilas+estructura+de+datos+java+aplicaciones)
- [Buscar en YouTube: pilas estructura de datos java](https://www.youtube.com/results?search_query=pilas+estructura+de+datos+java)
- [Buscar en YouTube: notacion postfija pila](https://www.youtube.com/results?search_query=notacion+postfija+pila)

## Código en este repositorio

- [Pilas y Colas](../../Pilas%20y%20Colas)
- [Pilas y Colas Taller](../../Pilas%20y%20Colas%20Taller)
- [PilasColasGUI](../../PilasColasGUI)
