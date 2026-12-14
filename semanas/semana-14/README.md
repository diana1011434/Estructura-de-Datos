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

## Explicación

### Idea

Una **función hash** convierte la clave en un índice del arreglo: `h(k) = k mod m`. Si no hay colisiones, insertar y buscar cuestan O(1).

### Colisiones

Dos claves con el mismo índice. **Encadenamiento**: cada casilla es una lista. **Direccionamiento abierto**: se busca otra casilla (sondeo lineal, cuadrático o doble hash).

### Factor de carga

α = n/m. Si crece mucho, las colisiones aumentan. `HashMap` duplica la tabla cuando α supera 0.75 (rehashing). Un m primo distribuye mejor.

### hashCode y equals

Si dos objetos son `equals`, deben tener el mismo `hashCode`. Si sobrescribes uno, sobrescribe el otro; si no, el `HashMap` no encontrará tus objetos.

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

## Código en este repositorio

- [TablasHash](../../TablasHash)
- [TablaHashTareas](../../TablaHashTareas)
- [TablasHashPrioridad](../../TablasHashPrioridad)
- [TablasHashTriageHasMap](../../TablasHashTriageHasMap)
