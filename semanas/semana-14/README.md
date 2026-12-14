# Semana 14: Tablas hash

**Estructuras de Datos** · TIC42627 · Ing. Diana Carolina Arias Sosa

> Búsqueda en tiempo constante: funciones hash, colisiones y factor de carga.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Estructura-de-Datos/#semana-14

## Objetivos

- Explicar tablas de acceso directo y tablas hash.
- Diseñar funciones hash y resolver colisiones por encadenamiento y direccionamiento abierto.
- Usar `HashMap` y `HashSet` y entender `hashCode` y `equals`.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | ¿Cómo encuentra el celular un contacto entre miles al instante? |
| 40 min | Acceso directo, función hash, colisiones, factor de carga |
| 50 min | Laboratorio: tabla hash |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso |
| 35 min | HashMap, HashSet; hashCode y equals |
| 60 min | Taller: contar palabras de un libro |
| 15 min | Quiz |

## ¿Dónde se usa esto?

- **Inicio de sesión:** Las contraseñas se guardan como hash (no en texto plano) y se buscan en tablas hash por usuario.
- **Caché:** Los navegadores y servidores guardan respuestas en tablas hash para no volver a pedirlas.
- **Detectar duplicados:** Saber si un correo ya está registrado entre millones es O(1) con un HashSet.

## Programa completo en Java: Tabla hash con encadenamiento

Un diccionario de términos guardado en una tabla hash con encadenamiento: cada casilla es una lista enlazada. Se ve el valor hash de cada clave, las colisiones y el factor de carga; cuando supera 0,75 la tabla se agranda y se reinsertan todas las claves (rehash).

![Tabla hash con encadenamiento](../../java/semana-14/TablaHashVisual.png)

Código: [TablaHashVisual.java](../../java/semana-14/TablaHashVisual.java)

Para ejecutarlo: `java TablaHashVisual.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Implementa la versión con direccionamiento abierto y sondeo lineal, y compara las colisiones.
2. Cambia la función hash por la suma de los caracteres y muestra por qué produce más colisiones.
3. Cuenta palabras de un texto (frecuencia de cada palabra) con tu tabla.
4. Agrega un método que muestre la longitud de la cadena más larga.

## Explicación

### Idea

Una **función hash** convierte la clave en un índice del arreglo: `h(k) = k mod m`. Si no hay colisiones, insertar y buscar cuestan O(1).

### Colisiones

Dos claves con el mismo índice. **Encadenamiento**: cada casilla es una lista. **Direccionamiento abierto**: se busca otra casilla (sondeo lineal, cuadrático o doble hash).

### Factor de carga

α = n/m. Si crece mucho, las colisiones aumentan. `HashMap` duplica la tabla cuando α supera 0.75 (rehashing). Un m primo distribuye mejor.

### hashCode y equals

Si dos objetos son `equals`, deben tener el mismo `hashCode`. Si sobrescribes uno, sobrescribe el otro; si no, el `HashMap` no encontrará tus objetos.

## Diagrama: Tabla hash con encadenamiento (m = 7, h(k) = k mod 7)

14 y 21 chocan en la casilla 0; se encadenan en una lista.

```mermaid
flowchart LR
  T0["0"] --> N14["14"] --> N21["21"]
  T1["1"]
  T2["2"] --> N9["9"]
  T3["3"] --> N10["10"] --> N3["3"]
  T4["4"]
  T5["5"] --> N12["12"]
  T6["6"]
```

## Código de ejemplo

```java
import java.util.*;

public class Frecuencias {
    record Estudiante(String codigo, String nombre) {}   // record genera equals y hashCode

    public static void main(String[] args) {
        String texto = "el que lee mucho y anda mucho ve mucho y sabe mucho";
        Map<String, Integer> frec = new HashMap<>();
        for (String p : texto.split(" "))
            frec.merge(p, 1, Integer::sum);           // O(1) promedio por palabra
        System.out.println(frec.get("mucho"));        // 4

        Map<String, Estudiante> porCodigo = new HashMap<>();
        porCodigo.put("2027101", new Estudiante("2027101", "Laura"));
        porCodigo.put("2027102", new Estudiante("2027102", "Andrés"));
        System.out.println(porCodigo.get("2027102").nombre());

        Set<String> vistos = new HashSet<>();
        for (String p : texto.split(" "))
            if (!vistos.add(p)) System.out.println("Repetida: " + p);
    }
}
```

## Ejemplos resueltos

### Ejemplo 1: Tabla hash propia con encadenamiento

put y get en O(1) promedio.

```java
public class TablaHash<K, V> {
    private static class Entrada<K, V> {
        final K k; V v; Entrada<K, V> sig;
        Entrada(K k, V v, Entrada<K, V> s) { this.k = k; this.v = v; sig = s; }
    }
    private Entrada<K, V>[] t = new Entrada[11];
    private int n = 0;
    private int idx(K k) { return (k.hashCode() & 0x7fffffff) % t.length; }

    public void put(K k, V v) {
        for (Entrada<K, V> e = t[idx(k)]; e != null; e = e.sig)
            if (e.k.equals(k)) { e.v = v; return; }
        t[idx(k)] = new Entrada<>(k, v, t[idx(k)]);
        if (++n > t.length * 0.75) rehash();
    }
    public V get(K k) {
        for (Entrada<K, V> e = t[idx(k)]; e != null; e = e.sig)
            if (e.k.equals(k)) return e.v;
        return null;
    }
    private void rehash() {
        Entrada<K, V>[] viejo = t;
        t = new Entrada[viejo.length * 2 + 1];
        n = 0;
        for (Entrada<K, V> e : viejo) for (; e != null; e = e.sig) put(e.k, e.v);
    }
}
```

**Por qué funciona:** & 0x7fffffff evita índices negativos; el rehash mantiene el factor de carga bajo 0.75.

## Ejercicios de práctica (8)

Intenta cada uno antes de abrir la solución.

### Básico

1. Inserta 12, 25, 38, 7, 20 con h(k) = k mod 13 y encadenamiento.

<details><summary>Ver solución</summary>

12→12, 25→12, 38→12, 7→7, 20→7: dos cadenas.

</details>

2. Mismas claves con sondeo lineal.

<details><summary>Ver solución</summary>

12→12, 25→0, 38→1, 7→7, 20→8.

</details>

3. ¿Por qué conviene que el tamaño de la tabla sea primo?

<details><summary>Ver solución</summary>

Distribuye mejor las claves con patrones (múltiplos).

</details>

### Intermedio

4. Cuenta la frecuencia de cada palabra de un texto y muestra las 5 más comunes.

<details><summary>Ver solución</summary>

HashMap + ordenar las entradas por valor.

</details>

5. Encuentra el primer carácter que no se repite en una cadena en O(n).

<details><summary>Ver solución</summary>

Dos pasadas: contar con un mapa y luego buscar el primero con conteo 1.

</details>

6. Agrupa palabras que son anagramas entre sí.

<details><summary>Ver solución</summary>

Clave: la palabra con sus letras ordenadas; valor: lista de palabras.

</details>

### Avanzado

7. Implementa remove en la TablaHash del ejemplo.

<details><summary>Ver solución</summary>

Recorre la cadena guardando el anterior; si es la cabeza, mueve t[i] al siguiente.

</details>

8. Implementa una caché LRU de capacidad k con LinkedHashMap.

<details><summary>Ver solución</summary>

`new LinkedHashMap<>(16, 0.75f, true) { protected boolean removeEldestEntry(…) { return size() > k; } }`

</details>

## Taller en clase

1. Inserta a mano las claves 15, 26, 37, 8, 19, 30 en una tabla de tamaño 11 con encadenamiento y con sondeo lineal.
2. Implementa `TablaHash<K,V>` con encadenamiento, `put`, `get`, `remove` y rehashing.
3. Cuenta la frecuencia de las palabras de un texto largo con `HashMap` y muestra las 10 más frecuentes.
4. Crea una clase `Producto` sin `hashCode`, úsala como clave y observa el problema; luego corrígelo.

## Reto de la semana

Detecta en O(n) si dos palabras son anagramas usando un mapa de frecuencias.

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo propuesto por la docente.

## Lectura

Weiss (2013), capítulo de tablas hash.

## Videos y recursos

- [VisuAlgo: tabla hash](https://visualgo.net/es/hashtable)
- [Buscar en YouTube: tablas hash colisiones explicacion](https://www.youtube.com/results?search_query=tablas+hash+colisiones+explicacion)
- [Buscar en YouTube: tablas hash colisiones encadenamiento](https://www.youtube.com/results?search_query=tablas+hash+colisiones+encadenamiento)
- [Buscar en YouTube: hashmap java como funciona](https://www.youtube.com/results?search_query=hashmap+java+como+funciona)

## Código en este repositorio

- [TablasHash](../../TablasHash)
- [TablaHashTareas](../../TablaHashTareas)
- [TablasHashPrioridad](../../TablasHashPrioridad)
- [TablasHashTriageHasMap](../../TablasHashTriageHasMap)
