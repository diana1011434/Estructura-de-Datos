# Semana 9: Colas, colas circulares y colas de prioridad

**Estructuras de Datos** · TIC42627 · Ing. Diana Carolina Arias Sosa

> Primero en entrar, primero en salir, y cuando la urgencia manda.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Estructura-de-Datos/#semana-9

## Objetivos

- Implementar el TAD Cola con arreglo circular y con lista enlazada.
- Usar `Queue`, `Deque` y `PriorityQueue`.
- Simular sistemas de atención con colas.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | La fila del banco y el triage de urgencias |
| 40 min | TAD Cola; arreglo circular con módulo |
| 50 min | Laboratorio: cola circular |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso |
| 35 min | Deque y PriorityQueue; Comparator |
| 60 min | Taller: simulación de un banco |
| 15 min | Quiz |

## Explicación

### FIFO

First In, First Out. Operaciones: `encolar` (offer/add), `desencolar` (poll), `frente` (peek). Todas O(1) con una buena implementación.

### Cola circular

En un arreglo, los índices frente y final avanzan con `(i + 1) % N`: al llegar al final vuelven a 0 y reutilizan el espacio liberado.

### Deque

Doble cola: se inserta y se saca por ambos extremos. `ArrayDeque` sirve como pila y como cola.

### Cola de prioridad

Sale primero el elemento de mayor prioridad, no el más antiguo. `PriorityQueue` usa internamente un montículo (heap): insertar y sacar cuestan O(log n).

## Código de ejemplo

```java
import java.util.*;

public class Urgencias {
    record Paciente(String nombre, int triage) {}   // 1 = más urgente

    public static void main(String[] args) {
        Queue<String> banco = new ArrayDeque<>();
        banco.offer("Ana"); banco.offer("Luis"); banco.offer("Sofía");
        System.out.println("Atiende a: " + banco.poll());   // Ana (FIFO)

        PriorityQueue<Paciente> urg = new PriorityQueue<>(
                Comparator.comparingInt(Paciente::triage));
        urg.add(new Paciente("Camilo", 3));
        urg.add(new Paciente("Valentina", 1));
        urg.add(new Paciente("Jorge", 2));
        while (!urg.isEmpty())
            System.out.println(urg.poll());   // Valentina, Jorge, Camilo
    }
}
```

## Taller en clase

1. Implementa `ColaCircular<T>` con arreglo y verifica el caso de cola llena y vacía.
2. Implementa `ColaEnlazada<T>` con referencias a frente y final.
3. Simula un banco con 3 cajeros: clientes llegan aleatoriamente; calcula el tiempo promedio de espera.
4. Sistema de triage con `PriorityQueue` y desempate por hora de llegada.

## Reto de la semana

Implementa una cola usando dos pilas. ¿Cuál es el costo amortizado de desencolar?

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo propuesto por la docente.

## Lectura

Weiss (2013), capítulos de pilas, colas y montículos.

## Videos y recursos

- [VisuAlgo: cola y montículo binario](https://visualgo.net/es/heap)
- [Buscar en YouTube: colas circulares java estructura de datos](https://www.youtube.com/results?search_query=colas+circulares+java+estructura+de+datos)

## Código en este repositorio

- [Pilas y Colas](../../Pilas%20y%20Colas)
- [PilasColasGUI](../../PilasColasGUI)
- [TablasHashPrioridad](../../TablasHashPrioridad)
