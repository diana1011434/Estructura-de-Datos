# Semana 11: Árboles: conceptos y recorridos

**Estructuras de Datos** · TIC42627 · Ing. Diana Carolina Arias Sosa

> Estructuras jerárquicas: raíz, hijos, hojas, altura y las cuatro formas de recorrer un árbol binario.

**Parcial 2 · Entrega 2 del proyecto**

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Estructura-de-Datos/#semana-11

## Objetivos

- Usar la terminología de árboles: raíz, nodo interno, hoja, nivel, altura, grado.
- Implementar un árbol binario y sus recorridos preorden, inorden, postorden y por niveles.
- Demostrar lo aprendido en el parcial 2 y en la entrega 2 del proyecto.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | Árboles en todas partes: carpetas, organigramas, el DOM, expresiones |
| 35 min | Terminología; árbol binario; recorridos recursivos y por niveles |
| 55 min | Laboratorio: recorridos |
| 15 min | Repaso para el parcial |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 15 min | Repaso dirigido: dudas de los temas del corte |
| 90 min | Parcial individual escrito y en computador |
| 15 min | Cierre: qué venía en el parcial y cómo se califica |

## Explicación

### Terminología

**Raíz**: nodo sin padre. **Hoja**: nodo sin hijos. **Nivel**: distancia a la raíz. **Altura**: el nivel más profundo. En un árbol **binario** cada nodo tiene a lo sumo dos hijos: izquierdo y derecho.

### Recorridos en profundidad

**Preorden**: raíz, izquierdo, derecho (copiar un árbol). **Inorden**: izquierdo, raíz, derecho (en un ABB da los datos ordenados). **Postorden**: izquierdo, derecho, raíz (borrar, calcular tamaños de carpetas).

### Recorrido por niveles

Usa una **cola**: se encola la raíz y, al sacar cada nodo, se encolan sus hijos. Es un BFS.

### Árbol de expresión

Las hojas son operandos y los nodos internos operadores. El postorden da la notación postfija; el inorden, la infija.

## Código de ejemplo

```java
class Nodo {
    int dato; Nodo izq, der;
    Nodo(int d) { dato = d; }
}

class Recorridos {
    static void preorden(Nodo n)  { if (n == null) return; System.out.print(n.dato + " "); preorden(n.izq); preorden(n.der); }
    static void inorden(Nodo n)   { if (n == null) return; inorden(n.izq); System.out.print(n.dato + " "); inorden(n.der); }
    static void postorden(Nodo n) { if (n == null) return; postorden(n.izq); postorden(n.der); System.out.print(n.dato + " "); }

    static void porNiveles(Nodo raiz) {
        java.util.Queue<Nodo> q = new java.util.ArrayDeque<>();
        if (raiz != null) q.add(raiz);
        while (!q.isEmpty()) {
            Nodo n = q.poll();
            System.out.print(n.dato + " ");
            if (n.izq != null) q.add(n.izq);
            if (n.der != null) q.add(n.der);
        }
    }
    static int altura(Nodo n) { return n == null ? 0 : 1 + Math.max(altura(n.izq), altura(n.der)); }
    static int contarHojas(Nodo n) {
        if (n == null) return 0;
        if (n.izq == null && n.der == null) return 1;
        return contarHojas(n.izq) + contarHojas(n.der);
    }
}
```

## Taller en clase

1. Dibuja el árbol de la expresión `(3 + 4) * (5 - 2)` y escribe sus tres recorridos.
2. Implementa los cuatro recorridos, `altura`, `contarNodos` y `contarHojas`.
3. Reconstruye a mano un árbol binario a partir de su preorden y su inorden.
4. Usa el laboratorio para verificar tus recorridos.

## Reto de la semana

Escribe un método que diga si dos árboles binarios son idénticos (misma forma y mismos datos).

## Evidencia de aprendizaje

Parcial del segundo corte. Segunda entrega del proyecto (sustentación en la sesión 2).

## Lectura

Weiss (2013), capítulo de árboles.

## Videos y recursos

- [VisuAlgo: árbol binario de búsqueda](https://visualgo.net/es/bst)
- [Buscar en YouTube: recorridos arboles binarios preorden inorden postorden](https://www.youtube.com/results?search_query=recorridos+arboles+binarios+preorden+inorden+postorden)

## Código en este repositorio

- [ArbolBinario1](../../ArbolBinario1)
- [ArbolBinario2](../../ArbolBinario2)
- [ArbolBinario3](../../ArbolBinario3)
- [Recorridos](../../Recorridos)
