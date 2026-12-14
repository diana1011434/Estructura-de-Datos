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

## Explicación

### Conceptos

Un grafo G = (V, E) tiene vértices y aristas. Puede ser **dirigido** (calles de un solo sentido) o no, y **ponderado** (cada arista tiene un costo: distancia, tiempo).

### Representación

**Matriz de adyacencia**: V×V, consulta de arista en O(1), memoria O(V²). **Lista de adyacencia**: cada vértice guarda sus vecinos, memoria O(V + E); mejor para grafos dispersos.

### BFS

Búsqueda en anchura con una **cola**: visita por capas. En un grafo sin pesos encuentra el camino con menos aristas. O(V + E).

### DFS

Búsqueda en profundidad con recursión o **pila**: va lo más lejos posible y retrocede. Sirve para detectar ciclos, componentes conexas y orden topológico. O(V + E).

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

## Código en este repositorio

- [Grafos](../../Grafos)
- [GrafosSistemaAvanzadodeGrafos](../../GrafosSistemaAvanzadodeGrafos)
