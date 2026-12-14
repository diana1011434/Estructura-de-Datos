# Semana 15: Grafos: conceptos, representación y recorridos

**Estructuras de Datos** · TIC42627 · Ing. Diana Carolina Arias Sosa

> Modelar redes: vértices, aristas, matriz y lista de adyacencia, BFS y DFS.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Estructura-de-Datos/#semana-15

## Objetivos

- Usar la terminología de grafos: dirigido, ponderado, grado, camino, ciclo, conexo.
- Representar grafos con matriz y lista de adyacencia.
- Implementar BFS y DFS y sus aplicaciones.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | Redes reales: TransMilenio, amistades, páginas web |
| 40 min | Conceptos y representación |
| 50 min | Laboratorio: grafo de localidades |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso |
| 35 min | BFS (cola) y DFS (pila o recursión); componentes conexas |
| 60 min | Taller: recorridos y caminos |
| 15 min | Quiz |

## ¿Dónde se usa esto?

- **Redes sociales:** Las amistades son un grafo; “personas que quizá conozcas” son vecinos de tus vecinos (BFS a distancia 2).
- **Internet:** Los routers son vértices y los cables aristas; los paquetes buscan caminos en el grafo.
- **Prerrequisitos:** El plan de estudios es un grafo dirigido: no puedes ver Estructuras sin Programación.

## Programa completo en Java: Recorridos BFS y DFS

Un grafo no dirigido con listas de adyacencia; al lado se ven su matriz y sus listas. Anima el recorrido en anchura (con cola) y en profundidad (con pila) desde el vértice que elijas, y marca el árbol de descubrimiento. Haz clic en dos vértices para crear o borrar una arista.

![Recorridos BFS y DFS](../../java/semana-15/RecorridosGrafo.png)

Código: [RecorridosGrafo.java](../../java/semana-15/RecorridosGrafo.java)

Para ejecutarlo: `java RecorridosGrafo.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Detecta si el grafo tiene ciclos.
2. Cuenta las componentes conexas después de borrar algunas aristas.
3. Con BFS, muestra la distancia en aristas desde el inicio a cada vértice.
4. Implementa DFS recursivo y compara el orden con la versión con pila.

## Explicación

### Conceptos

Un grafo G = (V, E) tiene vértices y aristas. Puede ser **dirigido** (calles de un solo sentido) o no, y **ponderado** (cada arista tiene un costo: distancia, tiempo).

### Representación

**Matriz de adyacencia**: V×V, consulta de arista en O(1), memoria O(V²). **Lista de adyacencia**: cada vértice guarda sus vecinos, memoria O(V + E); mejor para grafos dispersos.

### BFS

Búsqueda en anchura con una **cola**: visita por capas. En un grafo sin pesos encuentra el camino con menos aristas. O(V + E).

### DFS

Búsqueda en profundidad con recursión o **pila**: va lo más lejos posible y retrocede. Sirve para detectar ciclos, componentes conexas y orden topológico. O(V + E).

## Diagrama: Grafo no dirigido de localidades

BFS desde Usaquén: Usaquén, Chapinero, Engativá, Teusaquillo, Santa Fe, Kennedy.

```mermaid
flowchart LR
  U["Usaquén"] --- C["Chapinero"]
  C --- T["Teusaquillo"]
  T --- K["Kennedy"]
  C --- S["Santa Fe"]
  T --- E["Engativá"]
  E --- U
```

## Diagrama: Grafo dirigido de prerrequisitos

```mermaid
flowchart LR
  P["Programación"] --> PA["Paradigmas"]
  P --> ED["Estructuras de Datos"]
  PA --> ED
  ED --> BD["Bases de Datos"]
  ED --> AL["Análisis de Algoritmos"]
```

## Código de ejemplo

```java
import java.util.*;

public class Grafo {
    private final Map<String, List<String>> ady = new HashMap<>();

    public void agregarArista(String a, String b) {         // no dirigido
        ady.computeIfAbsent(a, k -> new ArrayList<>()).add(b);
        ady.computeIfAbsent(b, k -> new ArrayList<>()).add(a);
    }
    public List<String> bfs(String inicio) {
        List<String> orden = new ArrayList<>();
        Set<String> visitado = new HashSet<>(List.of(inicio));
        Queue<String> cola = new ArrayDeque<>(List.of(inicio));
        while (!cola.isEmpty()) {
            String v = cola.poll();
            orden.add(v);
            for (String w : ady.getOrDefault(v, List.of()))
                if (visitado.add(w)) cola.add(w);
        }
        return orden;
    }
    public void dfs(String v, Set<String> visitado, List<String> orden) {
        visitado.add(v); orden.add(v);
        for (String w : ady.getOrDefault(v, List.of()))
            if (!visitado.contains(w)) dfs(w, visitado, orden);
    }
}
```

## Ejemplos resueltos

### Ejemplo 1: Camino con menos aristas usando BFS

Guarda de dónde vino cada vértice para reconstruir el camino.

```java
static List<String> camino(Map<String, List<String>> g, String ini, String fin) {
    Map<String, String> padre = new HashMap<>();
    Queue<String> q = new ArrayDeque<>(List.of(ini));
    padre.put(ini, null);
    while (!q.isEmpty()) {
        String v = q.poll();
        if (v.equals(fin)) break;
        for (String w : g.getOrDefault(v, List.of()))
            if (!padre.containsKey(w)) { padre.put(w, v); q.add(w); }
    }
    if (!padre.containsKey(fin)) return List.of();
    LinkedList<String> c = new LinkedList<>();
    for (String v = fin; v != null; v = padre.get(v)) c.addFirst(v);
    return c;
}
```

Salida / resultado:

```text
camino(g, "Usaquén", "Kennedy") = [Usaquén, Chapinero, Teusaquillo, Kennedy]
```

**Por qué funciona:** BFS visita por capas, así que la primera vez que llega a un vértice lo hace por el camino más corto en número de aristas.

## Ejercicios de práctica (8)

Intenta cada uno antes de abrir la solución.

### Básico

1. Escribe la matriz de adyacencia del grafo de localidades.

<details><summary>Ver solución</summary>

Matriz 6 × 6 simétrica con 1 donde hay arista.

</details>

2. ¿Cuál es el grado de Chapinero?

<details><summary>Ver solución</summary>

3.

</details>

3. Recorrido DFS desde Usaquén (vecinos en orden alfabético).

<details><summary>Ver solución</summary>

Usaquén, Chapinero, Santa Fe, Teusaquillo, Engativá, Kennedy.

</details>

### Intermedio

4. Cuenta las componentes conexas de un grafo.

<details><summary>Ver solución</summary>

Para cada vértice no visitado lanza un DFS y suma 1.

</details>

5. Verifica si un grafo no dirigido tiene ciclos.

<details><summary>Ver solución</summary>

En DFS, si encuentras un vecino visitado que no es tu padre, hay ciclo.

</details>

6. Personas que quizá conozcas: vecinos de tus vecinos que no son tus amigos.

<details><summary>Ver solución</summary>

BFS hasta distancia 2 excluyendo distancia 0 y 1.

</details>

### Avanzado

7. Orden topológico de las materias (algoritmo de Kahn).

<details><summary>Ver solución</summary>

Cola con los de grado de entrada 0; al sacar uno, resta 1 a sus vecinos y encola los que lleguen a 0.

</details>

8. Verifica si un grafo es bipartito (se puede colorear con 2 colores).

<details><summary>Ver solución</summary>

BFS asignando colores alternos; si dos vecinos quedan del mismo color, no es bipartito.

</details>

## Taller en clase

1. Dibuja el grafo de 6 estaciones de TransMilenio que conozcas y escribe su matriz y su lista de adyacencia.
2. Implementa la clase `Grafo` con BFS y DFS y verifica el orden con el laboratorio.
3. Cuenta las componentes conexas de un grafo.
4. Encuentra con BFS el camino con menos transbordos entre dos estaciones.

## Reto de la semana

Detecta si un grafo dirigido tiene ciclos (por ejemplo, prerrequisitos circulares entre materias).

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo propuesto por la docente.

## Lectura

Weiss (2013), capítulo de grafos.

## Videos y recursos

- [VisuAlgo: recorridos de grafos](https://visualgo.net/es/dfsbfs)
- [Buscar en YouTube: grafos BFS DFS explicacion](https://www.youtube.com/results?search_query=grafos+BFS+DFS+explicacion)
- [Buscar en YouTube: grafos BFS DFS explicacion](https://www.youtube.com/results?search_query=grafos+BFS+DFS+explicacion)
- [Buscar en YouTube: representacion de grafos lista de adyacencia](https://www.youtube.com/results?search_query=representacion+de+grafos+lista+de+adyacencia)

## Código en este repositorio

- [Grafos](../../Grafos)
- [GrafosSistemaAvanzadodeGrafos](../../GrafosSistemaAvanzadodeGrafos)
