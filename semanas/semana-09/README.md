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

## ¿Dónde se usa esto?

- **Impresoras y servidores:** Los trabajos de impresión y las peticiones a un servidor web se atienden en cola.
- **Urgencias:** El triage es una cola de prioridad: se atiende primero al más grave, no al que llegó primero.

## Programa completo en Java: Simulador de filas de un banco

Los clientes llegan al azar y esperan en una cola circular (arreglo con frente y fin que dan la vuelta); los preferenciales van en otra cola y se atienden primero. Tres cajas atienden en paralelo y se mide la espera promedio y los clientes rechazados cuando la cola está llena.

![Simulador de filas de un banco](../../java/semana-09/SimuladorBanco.png)

Código: [SimuladorBanco.java](../../java/semana-09/SimuladorBanco.java)

Para ejecutarlo: `java SimuladorBanco.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Reemplaza las dos colas por una PriorityQueue con prioridad por tipo de cliente y hora de llegada.
2. Agrega o quita cajas durante la simulación y observa la espera promedio.
3. Registra en una gráfica el tamaño de la cola a lo largo del tiempo.
4. Implementa la cola con una lista enlazada para que no tenga capacidad máxima.

## Explicación

### FIFO

First In, First Out. Operaciones: `encolar` (offer/add), `desencolar` (poll), `frente` (peek). Todas O(1) con una buena implementación.

### Cola circular

En un arreglo, los índices frente y final avanzan con `(i + 1) % N`: al llegar al final vuelven a 0 y reutilizan el espacio liberado.

### Deque

Doble cola: se inserta y se saca por ambos extremos. `ArrayDeque` sirve como pila y como cola.

### Cola de prioridad

Sale primero el elemento de mayor prioridad, no el más antiguo. `PriorityQueue` usa internamente un montículo (heap): insertar y sacar cuestan O(log n).

## Diagrama: Cola circular de 6 posiciones

```mermaid
flowchart LR
  subgraph Q["frente = 2, final = 5"]
    direction LR
    p0["[0] vacío"] --- p1["[1] vacío"] --- p2["[2] Ana"] --- p3["[3] Luis"] --- p4["[4] Sofía"] --- p5["[5] vacío"]
  end
  p5 -. "(5 + 1) % 6 = 0" .-> p0
```

## Diagrama: Montículo mínimo (cola de prioridad)

El de mayor prioridad (menor número) siempre está en la raíz.

```mermaid
flowchart TD
  A["1 Valentina"] --> B["2 Jorge"]
  A --> C["3 Camilo"]
  B --> D["4 Luisa"]
  B --> E["5 Pedro"]
```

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

## Ejemplos resueltos

### Ejemplo 1: Cola circular

Frente y final avanzan con módulo.

```java
public class ColaCircular<T> {
    private final Object[] d;
    private int frente = 0, n = 0;
    public ColaCircular(int cap) { d = new Object[cap]; }
    public void encolar(T x) {
        if (n == d.length) throw new IllegalStateException("Cola llena");
        d[(frente + n) % d.length] = x;
        n++;
    }
    @SuppressWarnings("unchecked")
    public T desencolar() {
        if (n == 0) throw new IllegalStateException("Cola vacía");
        T x = (T) d[frente];
        d[frente] = null;
        frente = (frente + 1) % d.length;
        n--;
        return x;
    }
}
```

**Por qué funciona:** el final se calcula como (frente + n) % capacidad: el espacio liberado al inicio se reutiliza.

## Ejercicios de práctica (8)

Intenta cada uno antes de abrir la solución.

### Básico

1. Secuencia: encolar A, B, C; desencolar; encolar D. ¿Quién está al frente?

<details><summary>Ver solución</summary>

B.

</details>

2. En una cola circular de tamaño 5 con frente = 3 y n = 4, ¿en qué índice se encola el siguiente?

<details><summary>Ver solución</summary>

(3 + 4) % 5 = 2.

</details>

3. ¿Qué sale primero de una PriorityQueue con 7, 2, 9?

<details><summary>Ver solución</summary>

2.

</details>

### Intermedio

4. Simula una fila de banco: clientes llegan cada 1–3 minutos y cada atención dura 2–5. Calcula la espera promedio.

<details><summary>Ver solución</summary>

Usa una cola de tiempos de llegada y un reloj simulado.

</details>

5. Implementa una cola con dos pilas.

<details><summary>Ver solución</summary>

Encolar en la pila A; para desencolar, si B está vacía pasa todo de A a B y saca de B.

</details>

6. PriorityQueue de pacientes por triage y, si empatan, por hora de llegada.

<details><summary>Ver solución</summary>

`Comparator.comparingInt(Paciente::triage).thenComparing(Paciente::llegada)`

</details>

### Avanzado

7. Implementa un min-heap en arreglo con insertar (subir) y extraerMin (bajar).

<details><summary>Ver solución</summary>

Hijos de i en 2i+1 y 2i+2; padre en (i−1)/2.

</details>

8. Usa una cola de prioridad para obtener los 10 productos más vendidos de una lista de un millón sin ordenarla toda.

<details><summary>Ver solución</summary>

Min-heap de tamaño 10: si llega uno mayor que la raíz, reemplázala. O(n log 10).

</details>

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
- [Buscar en YouTube: colas circulares estructura de datos](https://www.youtube.com/results?search_query=colas+circulares+estructura+de+datos)
- [Buscar en YouTube: cola de prioridad heap explicacion](https://www.youtube.com/results?search_query=cola+de+prioridad+heap+explicacion)

## Código en este repositorio

- [Pilas y Colas](../../Pilas%20y%20Colas)
- [PilasColasGUI](../../PilasColasGUI)
- [TablasHashPrioridad](../../TablasHashPrioridad)
