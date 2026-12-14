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

## ¿Dónde se usa esto?

- **Navegación GPS:** Waze y Google Maps usan variantes de Dijkstra (A*) con el tiempo de viaje como peso.
- **Redes eléctricas y de fibra:** Conectar todas las sedes de una empresa con el menor cableado es un árbol de expansión mínima.

## Programa completo en Java: Ruta más corta entre ciudades

Un mapa de ciudades de Colombia con distancias aproximadas por carretera. Elige origen y destino y el algoritmo de Dijkstra, con una cola de prioridad, encuentra la ruta más corta y llena la tabla de distancias. El botón de Prim calcula el árbol de expansión mínima para comparar los dos problemas.

![Ruta más corta entre ciudades](../../java/semana-16/RutaMasCorta.png)

Código: [RutaMasCorta.java](../../java/semana-16/RutaMasCorta.java)

Para ejecutarlo: `java RutaMasCorta.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Agrega más ciudades y tramos (Santa Marta, Pasto, Manizales…).
2. Implementa Kruskal con conjuntos disjuntos y verifica que da el mismo total que Prim.
3. Agrega el tiempo de viaje como segundo peso y permite elegir qué minimizar.
4. Implementa Floyd-Warshall y muestra la matriz de distancias entre todas las ciudades.

## Explicación

### Dijkstra

Encuentra el camino más corto desde un origen a todos los vértices cuando los pesos son **no negativos**. Usa una cola de prioridad: O((V + E) log V).

### Árbol de expansión mínima

Conecta todos los vértices con el menor costo total y sin ciclos. **Prim** crece desde un vértice tomando la arista más barata que sale del árbol; **Kruskal** ordena todas las aristas y las agrega si no forman ciclo.

### Otros problemas

Orden topológico (prerrequisitos), Floyd-Warshall (todos los pares), flujo máximo (redes), coloreo (horarios sin cruces).

## Diagrama: Grafo ponderado: Dijkstra desde A

Distancias finales: A 0, C 2, B 3, D 8, E 10.

```mermaid
flowchart LR
  A((A)) -- "4" --- B((B))
  A -- "2" --- C((C))
  C -- "1" --- B
  B -- "5" --- D((D))
  C -- "8" --- D
  C -- "10" --- E((E))
  D -- "2" --- E
```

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

## Ejemplos resueltos

### Ejemplo 1: Prim con cola de prioridad

Árbol de expansión mínima desde un vértice.

```java
record Arista(String a, String b, int w) {}
static int prim(Map<String, List<Arista>> g, String ini) {
    Set<String> en = new HashSet<>();
    PriorityQueue<Arista> pq = new PriorityQueue<>(Comparator.comparingInt(Arista::w));
    en.add(ini);
    pq.addAll(g.get(ini));
    int costo = 0;
    while (!pq.isEmpty() && en.size() < g.size()) {
        Arista e = pq.poll();
        if (en.contains(e.b())) continue;       // formaría ciclo
        en.add(e.b());
        costo += e.w();
        for (Arista s : g.get(e.b())) if (!en.contains(s.b())) pq.add(s);
    }
    return costo;
}
```

Salida / resultado:

```text
prim(grafo del diagrama, "A") = 10
```

**Por qué funciona:** Prim siempre toma la arista más barata que conecta el árbol con un vértice nuevo (algoritmo voraz).

## Ejercicios de práctica (7)

Intenta cada uno antes de abrir la solución.

### Básico

1. Aplica Dijkstra a mano en el grafo del diagrama y escribe la tabla de distancias en cada paso.

<details><summary>Ver solución</summary>

A0 → C2 → B3 → D8 → E10.

</details>

2. ¿Por qué Dijkstra no sirve con pesos negativos?

<details><summary>Ver solución</summary>

Porque supone que una vez fijada una distancia nunca mejora; un peso negativo posterior podría mejorarla.

</details>

### Intermedio

3. Calcula el árbol de expansión mínima del grafo con Kruskal.

<details><summary>Ver solución</summary>

Ordena: C-B 1, A-C 2, D-E 2, A-B 4 (ciclo, no), B-D 5. Costo 10.

</details>

4. Reconstruye el camino más corto de A a E (no solo la distancia).

<details><summary>Ver solución</summary>

Guarda el predecesor al relajar: A → C → B → D → E.

</details>

5. Implementa Union-Find para detectar ciclos en Kruskal.

<details><summary>Ver solución</summary>

find con compresión de caminos y union por rango.

</details>

### Avanzado

6. Floyd-Warshall: distancias entre todos los pares de un grafo de 5 vértices.

<details><summary>Ver solución</summary>

Tres ciclos anidados: d[i][j] = min(d[i][j], d[i][k] + d[k][j]). O(V³).

</details>

7. Modela tu barrio o tu ruta a la universidad como grafo ponderado y calcula la mejor ruta con tu implementación de Dijkstra.

<details><summary>Ver solución</summary>

Usa minutos como pesos.

</details>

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
- [Buscar en YouTube: algoritmo de dijkstra paso a paso](https://www.youtube.com/results?search_query=algoritmo+de+dijkstra+paso+a+paso)
- [Buscar en YouTube: prim kruskal arbol de expansion minima](https://www.youtube.com/results?search_query=prim+kruskal+arbol+de+expansion+minima)

## Código en este repositorio

- [GrafosSistemaAvanzadodeGrafos](../../GrafosSistemaAvanzadodeGrafos)
- [Grafos](../../Grafos)
