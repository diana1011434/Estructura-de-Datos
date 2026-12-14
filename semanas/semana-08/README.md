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

## Explicación

### LIFO

Last In, First Out. Operaciones: `push` (apilar), `pop` (desapilar), `peek` (ver la cima) e `isEmpty`. Todas O(1).

### Implementaciones

Con arreglo: un índice `tope`; si se llena, se duplica. Con lista enlazada: se inserta y se saca siempre por la cabeza. En Java: `Deque<T> pila = new ArrayDeque<>()` (preferible a la antigua `Stack`).

### Paréntesis balanceados

Se recorre la expresión: cada símbolo que abre se apila; cada uno que cierra debe coincidir con la cima. Al final la pila debe quedar vacía.

### Postfija

En notación postfija (`5 3 + 2 *`) no hacen falta paréntesis. Se evalúa con una pila: los números se apilan y cada operador saca dos operandos y apila el resultado.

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

## Código en este repositorio

- [Pilas y Colas](../../Pilas%20y%20Colas)
- [Pilas y Colas Taller](../../Pilas%20y%20Colas%20Taller)
- [PilasColasGUI](../../PilasColasGUI)
