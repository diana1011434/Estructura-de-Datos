# Semana 16: Problemas clásicos de grafos y cierre del proyecto

**Estructuras de Datos** · TIC42627 · Ing. Diana Carolina Arias Sosa

> Camino más corto con Dijkstra, árbol de expansión mínima y entrega final del proyecto.

**Entrega 3 del proyecto**

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Estructura-de-Datos/#semana-16

## Objetivos

- Aplicar Dijkstra para el camino más corto en grafos ponderados.
- Construir un árbol de expansión mínima con Prim o Kruskal.
- Integrar las estructuras del curso en el proyecto final.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | ¿Cómo decide Waze la ruta? |
| 35 min | Dijkstra con cola de prioridad; Prim y Kruskal |
| 55 min | Laboratorio: Dijkstra y Prim paso a paso |
| 15 min | Indicaciones de la sustentación |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 100 min | Sustentación de la entrega 3 del proyecto por equipos |
| 20 min | Retroalimentación y supletorios |

## Explicación

### Dijkstra

Encuentra el camino más corto desde un origen a todos los vértices cuando los pesos son **no negativos**. Usa una cola de prioridad: O((V + E) log V).

### Árbol de expansión mínima

Conecta todos los vértices con el menor costo total y sin ciclos. **Prim** crece desde un vértice tomando la arista más barata que sale del árbol; **Kruskal** ordena todas las aristas y las agrega si no forman ciclo.

### Otros problemas

Orden topológico (prerrequisitos), Floyd-Warshall (todos los pares), flujo máximo (redes), coloreo (horarios sin cruces).

## Código de ejemplo

```java
record Arista(String destino, int peso) {}

Map<String, Integer> dijkstra(Map<String, List<Arista>> g, String origen) {
    Map<String, Integer> dist = new HashMap<>();
    for (String v : g.keySet()) dist.put(v, Integer.MAX_VALUE);
    dist.put(origen, 0);
    PriorityQueue<Map.Entry<String, Integer>> pq =
            new PriorityQueue<>(Map.Entry.comparingByValue());
    pq.add(Map.entry(origen, 0));
    while (!pq.isEmpty()) {
        var actual = pq.poll();
        String u = actual.getKey();
        if (actual.getValue() > dist.get(u)) continue;       // entrada vieja
        for (Arista e : g.get(u)) {
            int nueva = dist.get(u) + e.peso();
            if (nueva < dist.get(e.destino())) {
                dist.put(e.destino(), nueva);
                pq.add(Map.entry(e.destino(), nueva));
            }
        }
    }
    return dist;
}
```

## Taller en clase

1. Aplica Dijkstra a mano desde A en el grafo del laboratorio y compara.
2. Implementa Dijkstra y reconstruye el camino (no solo la distancia).
3. Calcula el árbol de expansión mínima con Prim y con Kruskal; ¿dan el mismo costo?
4. Revisa tu proyecto con la rúbrica y corrige lo que falte.

## Reto de la semana

Ordena topológicamente las materias de tu plan de estudios según sus prerrequisitos.

## Evidencia de aprendizaje

Tercera entrega del proyecto de auto-estudio con sustentación. Supletorios para quienes tengan permiso.

## Lectura

Weiss (2013), capítulo de grafos.

## Videos y recursos

- [VisuAlgo: caminos más cortos](https://visualgo.net/es/sssp)
- [VisuAlgo: árbol de expansión mínima](https://visualgo.net/es/mst)
- [Buscar en YouTube: algoritmo de dijkstra explicacion](https://www.youtube.com/results?search_query=algoritmo+de+dijkstra+explicacion)

## Código en este repositorio

- [GrafosSistemaAvanzadodeGrafos](../../GrafosSistemaAvanzadodeGrafos)
- [Grafos](../../Grafos)
