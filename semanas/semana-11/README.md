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

## ¿Dónde se usa esto?

- **Sistema de archivos:** Las carpetas de tu computador forman un árbol; el explorador lo recorre para mostrarte el contenido.
- **HTML:** Cada página web es un árbol (DOM): html contiene body, que contiene div, que contiene p…
- **Compiladores:** Las expresiones se convierten en árboles de expresión antes de calcularse.

## Material de clase

- [Árboles binarios](../../material/semana-11/arboles-binarios.pdf) (PDF, 3.8 MB)
- [Video: árboles binarios](../../material/semana-11/arboles-binarios.mp4) (video, 18.3 MB)

## Programa completo en Java: Recorridos de un árbol de expresión

Un árbol binario que representa la expresión (8 − 3) × (2 + 4 / 2) + 6. Anima los recorridos preorden, inorden, postorden y por niveles, numera el orden de visita y evalúa la expresión de forma recursiva. También calcula altura, nodos y hojas.

![Recorridos de un árbol de expresión](../../java/semana-11/RecorridosArbol.png)

Código: [RecorridosArbol.java](../../java/semana-11/RecorridosArbol.java)

Para ejecutarlo: `java RecorridosArbol.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Construye el árbol a partir de una expresión postfija escrita por el usuario (usa una pila de nodos).
2. Imprime la expresión en inorden con los paréntesis necesarios.
3. Agrega el recorrido inorden sin recursión, usando una pila.
4. Cuenta los nodos de cada nivel y muestra el nivel más ancho.

## Explicación

### Terminología

**Raíz**: nodo sin padre. **Hoja**: nodo sin hijos. **Nivel**: distancia a la raíz. **Altura**: el nivel más profundo. En un árbol **binario** cada nodo tiene a lo sumo dos hijos: izquierdo y derecho.

### Recorridos en profundidad

**Preorden**: raíz, izquierdo, derecho (copiar un árbol). **Inorden**: izquierdo, raíz, derecho (en un ABB da los datos ordenados). **Postorden**: izquierdo, derecho, raíz (borrar, calcular tamaños de carpetas).

### Recorrido por niveles

Usa una **cola**: se encola la raíz y, al sacar cada nodo, se encolan sus hijos. Es un BFS.

### Árbol de expresión

Las hojas son operandos y los nodos internos operadores. El postorden da la notación postfija; el inorden, la infija.

## Diagrama: Árbol de la expresión (3 + 4) × (5 − 2)

Preorden: × + 3 4 − 5 2 · Inorden: 3 + 4 × 5 − 2 · Postorden: 3 4 + 5 2 − ×

```mermaid
flowchart TD
  M(("×")) --> S(("+"))
  M --> R(("−"))
  S --> A(("3"))
  S --> B(("4"))
  R --> C(("5"))
  R --> D(("2"))
```

## Diagrama: Terminología

Altura 3 (contando niveles), 6 nodos, 3 hojas. B es padre de D y E, que son hermanos.

```mermaid
flowchart TD
  R["A: raíz, nivel 0"] --> B["B: nivel 1"]
  R --> C["C: nivel 1"]
  B --> D["D: hoja, nivel 2"]
  B --> E["E: hoja, nivel 2"]
  C --> F["F: hoja, nivel 2"]
```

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

## Ejemplos resueltos

### Ejemplo 1: Evaluar un árbol de expresión

Recorrido postorden: primero los hijos, luego el operador.

```java
static double evaluar(NodoExp n) {
    if (n.izq == null && n.der == null) return Double.parseDouble(n.valor);
    double a = evaluar(n.izq), b = evaluar(n.der);
    return switch (n.valor) {
        case "+" -> a + b;
        case "-" -> a - b;
        case "*" -> a * b;
        default  -> a / b;
    };
}
```

Salida / resultado:

```text
evaluar(árbol de (3 + 4) * (5 - 2)) = 21.0
```

## Ejercicios de práctica (8)

Intenta cada uno antes de abrir la solución.

### Básico

1. Escribe los tres recorridos del árbol de terminología del diagrama.

<details><summary>Ver solución</summary>

Pre: A B D E C F. In: D B E A F C. Post: D E B F C A.

</details>

2. ¿Cuántos nodos tiene como máximo un árbol binario de altura 4?

<details><summary>Ver solución</summary>

2⁴ − 1 = 15.

</details>

3. ¿Qué recorrido usarías para borrar un árbol y por qué?

<details><summary>Ver solución</summary>

Postorden: borras los hijos antes que el padre.

</details>

### Intermedio

4. Método que cuente los nodos internos (no hojas).

<details><summary>Ver solución</summary>

`if (n == null || (n.izq == null && n.der == null)) return 0; return 1 + internos(n.izq) + internos(n.der);`

</details>

5. Método que sume todos los valores de un árbol de enteros.

<details><summary>Ver solución</summary>

`return n == null ? 0 : n.dato + suma(n.izq) + suma(n.der);`

</details>

6. Imprime el árbol de lado con sangría según el nivel.

<details><summary>Ver solución</summary>

Inorden inverso (der, raíz, izq) imprimiendo nivel × 4 espacios antes del dato.

</details>

### Avanzado

7. Reconstruye el árbol a partir de preorden y inorden.

<details><summary>Ver solución</summary>

El primero del preorden es la raíz; búscalo en el inorden para separar izquierda y derecha; repite recursivamente.

</details>

8. Calcula el ancho máximo del árbol (el nivel con más nodos).

<details><summary>Ver solución</summary>

Recorrido por niveles con una cola, contando cuántos hay en cada nivel.

</details>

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
- [Buscar en YouTube: arboles binarios recorridos preorden inorden postorden](https://www.youtube.com/results?search_query=arboles+binarios+recorridos+preorden+inorden+postorden)
- [Buscar en YouTube: arbol de expresion](https://www.youtube.com/results?search_query=arbol+de+expresion)

## Código en este repositorio

- [ArbolBinario1](../../ArbolBinario1)
- [ArbolBinario2](../../ArbolBinario2)
- [ArbolBinario3](../../ArbolBinario3)
- [Recorridos](../../Recorridos)
