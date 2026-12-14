# Semana 10: Semana de receso: repaso autónomo

**Estructuras de Datos** · TIC42627 · Ing. Diana Carolina Arias Sosa

> Semana sin clase presencial según el calendario académico. Consolida las estructuras lineales y avanza en el proyecto.

**Receso**

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Estructura-de-Datos/#semana-10

## Objetivos

- Repasar análisis de algoritmos y estructuras lineales.
- Adelantar la entrega 2 del proyecto.
- Llegar a las estructuras jerárquicas sin temas pendientes.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| Libre | Rehaz los quices de las semanas 2 a 9 |
| Libre | Completa la tabla de costos de arreglo, lista, pila y cola |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| Libre | Reunión de equipo: plan de la entrega 2 |
| Libre | Explora VisuAlgo: listas, pilas y colas |

## ¿Dónde se usa esto?

- **Escoger bien:** En el trabajo la pregunta no es “¿sé implementar una pila?” sino “¿qué estructura uso aquí?”. Esta semana practicas esa decisión.

## Explicación

### Resumen de costos

Arreglo: acceso O(1), insertar en medio O(n). Lista enlazada: insertar al inicio O(1), acceso O(n). Pila y cola: todas sus operaciones O(1). Cola de prioridad: O(log n).

### Autoevaluación

Debes poder explicar sin mirar: qué es O(n log n) y qué algoritmo lo tiene; por qué la búsqueda binaria es O(log n); cómo se elimina un nodo en una lista simple y en una doble.

## Diagrama: ¿Qué estructura lineal uso?

```mermaid
flowchart TD
  A{"¿Necesitas acceso por posición rápido?"} -- Sí --> B["Arreglo / ArrayList"]
  A -- No --> C{"¿Insertas y borras mucho en los extremos?"}
  C -- "solo un extremo, último en salir" --> D["Pila"]
  C -- "entra por uno, sale por el otro" --> E["Cola"]
  C -- "por ambos" --> F["Deque"]
  C -- "en medio, con el nodo a mano" --> G["Lista enlazada"]
  A -- "sale el más prioritario" --> H["Cola de prioridad"]
```

## Ejercicios de práctica (7)

Intenta cada uno antes de abrir la solución.

### Básico

1. ¿Qué estructura usarías para el historial de comandos de una terminal?

<details><summary>Ver solución</summary>

Pila (o lista doble si también vas hacia adelante).

</details>

2. ¿Y para los mensajes pendientes por enviar en orden?

<details><summary>Ver solución</summary>

Cola.

</details>

3. ¿Y para las 5 tareas más urgentes de una lista de 10.000?

<details><summary>Ver solución</summary>

Cola de prioridad.

</details>

### Intermedio

4. Tabla de costos: acceso, insertar al inicio, insertar al final y buscar para arreglo, ArrayList, lista enlazada, pila y cola.

<details><summary>Ver solución</summary>

Arreglo: O(1), O(n), O(1)*, O(n). Lista enlazada: O(n), O(1), O(1) con cola, O(n). Pila y cola: O(1) en sus extremos.

</details>

5. Implementa un Deque con lista doble (insertar y sacar por ambos extremos).

<details><summary>Ver solución</summary>

Cuatro métodos O(1) usando cabeza y cola.

</details>

### Avanzado

6. Simulador de cajero de supermercado con cola normal y cola preferencial (prioridad). Atiende 1 preferencial por cada 3 normales.

<details><summary>Ver solución</summary>

Dos colas y un contador que alterna.

</details>

7. Evalúa expresiones infijas completas con dos pilas (operandos y operadores).

<details><summary>Ver solución</summary>

Shunting Yard + evaluación postfija en un solo recorrido.

</details>

## Taller en clase

1. Haz una tabla con todas las estructuras vistas y el costo de cada operación.
2. Resuelve dos retos de semanas anteriores que no hayas terminado.
3. Revisa el código del proyecto con la rúbrica.

## Evidencia de aprendizaje

No hay evaluación esta semana.

## Trabajo autónomo

Dedica al menos 4 horas: 2 a repasar y 2 al proyecto.

## Videos y recursos

- [VisuAlgo](https://visualgo.net/es)
- [Big-O Cheat Sheet](https://www.bigocheatsheet.com/)
- [Buscar en YouTube: pilas colas listas cuando usar cada una](https://www.youtube.com/results?search_query=pilas+colas+listas+cuando+usar+cada+una)
