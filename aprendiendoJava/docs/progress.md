# Progreso — Java Learning Lab

> Plan completo (26 semanas, 28 sep 2026 → 28 mar 2027): `docs/roadmap.md` · **Semana actual: 5** (1 semana de atraso: en lección 04)

## ▶ TAREA EN CURSO (retomar aquí)

**Tema:** Ordenar: `Comparable` / `Comparator` (semana 4). Lección: `docs/lessons/04-ordenar-comparable-comparator.md`.
**Estado:** lección completa publicada el 2026-10-27 (teoría secciones 0 a 13 + tareas 1–6, todo ejecutado en Java 21).
2026-11-16: **tareas 5 y 6 reescritas** (v2: pasos más pequeños, tabla de archivos con "¿tiene main?", esqueletos,
tablas de predicción). Publicadas también las lecciones **05** (`05-java-moderno.md`) y **06**
(`06-excepciones-fechas.md`), solo teoría + tareas, sin empezar.
2026-11-17: el alumno decidió **saltar las tareas 5 y 6** de L04 y pasar a L05 (opinión dada: T5 es de relevancia
media —`instanceof` y ranking por valor vuelven con Streams/`groupingBy`—; T6 sí importa porque L05 T5 usa `Catalog`).
→ **siguiente:** teoría de L05 (`05-java-moderno.md`) y sus tareas 1–4. **Antes de L05 T5:** `Catalog` mínimo (ver nota
"Antes de empezar" de L05 sección 10). Las correcciones de T1–T4 de L04 quedan como deuda.

| Tarea | Archivo | Estado |
|-------|---------|--------|
| Teoría + autoevaluación | `SortPlayground` | 🔁 v1 5,5/10 (2026-11-06): 🧪 3–7 ✅; 🧪 8–9 vacíos; ❌ P8 (confunde *orden natural* con *estable*), P9 (cree que `TreeSet` "no ordena"; en sección 8 lo tenía bien); ½ en 1, 2, 5, 6, 10 (responde la mitad) |
| 1. Ordenar `String`/números/`BigDecimal`, `void`, inmutables | `SortBasics` | 🔁 v2 7/10 (2026-11-14): P1.2 al revés, 3 ✅ falsos, `e.getMessage()` |
| 2. `Product implements Comparable` (por id) | `Product`, `ComparableLab` | 🔁 v1 7/10 (2026-11-14): paso 4 = estabilidad, P2.3 NPE |
| 3. `ProductPrice/NameComparator`, `reversed`, `thenComparing`, estabilidad | `Models/comparators/*`, `ComparatorLab` | 🔁 v1 6,5/10 (2026-11-14): estabilidad con comparador equivocado, P3.3 |
| 4. Trampa `TreeSet`/`TreeMap` con empates | `TreeTrapLab` | 🔁 v1 7/10 (2026-11-16): predicciones todas ✅; ❌ P4.1 (cree que `TreeSet` usa `equals`); faltan contenido pasos 3 y 5 |
| 5. Orden por tipo (`instanceof`) + ranking de `Map` por valor | `ProductTypeComparator`, `SalesEntryComparator`, `RankingLab` | ⏸ saltada (2026-11-17, decisión del alumno); quedan esqueletos sin terminar. Reaparece: ordenar por tipo → `switch`/enum en L05; ranking de `Map` por valor → Streams |
| 6. Entregable `Catalog` (copias ordenadas no modificables) | `Models/Catalog`, `CatalogMain` | 🔁 v1 5/10 (2026-11-26, hecha completa): `sortedCopy` ✅ y foto antes=después ✅; ❌ `rank` sin `return` (Laptop→2) + sin `thenComparing` precio, ❌ `IllegalAccessException` checked → paso 8 se cae; 🟠 `addProduct` (null lanza, repetido `true`), precio sin desempate nombre, `getCheapest` por orden natural (acierta por casualidad), P6.4 |

**Lección 05 (`05-java-moderno.md`) — en curso** (notas tomadas de los bloques 🔍 de la lección):

| Tarea L05 | Archivo | Estado |
|-----------|---------|--------|
| Autoevaluación + 🧪 | `ModernPlayground` | 🔁 5/10 (2026-11-21) |
| 1. `record Money` | `Money`, `RecordLab` | 🔁 6/10 (2026-11-21) |
| 2. Inmutabilidad | `ImmutabilityLab` | 🔁 6/10 (2026-11-24) |
| 3. `enum OrderStatus` | `OrderStatus`, `EnumLab` | 🔁 7,5/10 (2026-11-24) |
| 4. `switch` + `var` | `SwitchLab` | 🔁 6,5/10 (2026-11-25) |
| 5. `Optional` en `Catalog` | `Catalog`, `OptionalLab`, `CatalogMain` | 🔁 v1 6/10 (2026-11-26): métodos `Optional` ✅; ❌ datos sin tilde → filas e/f invertidas (P5.2 contradice su salida); ❌ `CatalogMain` paso 7 ternario invertido (imprime `vacio`), paso 8 sin `isPresent`; 🟠 cree que `get()` siempre falla sin `isPresent`; `getCheapest` sigue por `id` (deuda L04 T6) |
| 6. `Order` con estado + `OrderSummary` | `Order`, `OrderSummary`, `OrderStatusLab` | pendiente · **reescrita v2 (2026-11-30)** a pedido del alumno: partes A–G, tabla "de dónde sale cada dato", ejemplo `Ticket`, tabla de errores. Había empezado `OrderSummary(Record record, String urlFoto)`: tomó "foto" literal → aclarado en la tarea |

**Lección 06 (`06-excepciones-fechas.md`) — en curso:**

| Tarea L06 | Archivo | Estado |
|-----------|---------|--------|
| Autoevaluación + 🧪 | `ExceptionPlayground`, `AgeException` | 🔁 v1 6/10 (2026-12-09): ✅ 2, 5, 8, 10; ❌ P3 (cree que sale `x` antes que `F`: confunde devolver con imprimir), P4 vacía (regla hijo-antes-que-padre = `instanceof` de L04 T5 saltada); ½ P1 (cree que `main` sigue), P6 (`super()` sin mensaje), P7 (no menciona `Caused by`), P9. 🧪 5 bug `new AgeException(18)`; 🧪 6 sin hacer; bug `AgeException` arreglado 2026-12-10 |
| 1. Stack traces + checked/unchecked + `getMessage` | `ExceptionBasics` | 🔁 v1 5,5/10 (2026-12-10): pasos 3, 5, P1.1 ✅; ❌ P1.2 al revés (checked "hereda de Runtime") → caso E "no compila" y P1.4; ❌ cree que `getMessage()` da el nombre de la excepción (leyó mal su salida `null`, P1.3); 🟠 números de línea inventados en paso 2. Autoevaluación v2 aún pendiente (solo arregló `AgeException(age)`) |

**Atraso:** hoy (2026-10-27) es la semana 5 del roadmap; vamos 1 semana atrasados (la lección 04 era del 19 oct).

### Lección 03 (`Map`): hecha en la laptop del alumno, sin subir

El 2026-10-27 el alumno dijo que terminó la lección 03 en su laptop pero no la subió a GitHub, y quiso avanzar.
**Cuando la suba:** revisar las tareas 3–6 (últimas notas: T3 7/10, T4 8/10, T5 6/10, T6 4/10 — ver tabla).

| Tarea L03 | Archivo | Último estado revisado |
|-----------|---------|------------------------|
| 0. Cerrar teoría | `MapPlayground` | pendiente |
| 1. Operaciones básicas | `MapBasics` | ✅ v1 9/10 |
| 2. Recorrer | `MapBasics` | ✅ v1 8/10 |
| 3. Acumular | `SalesCounterLab` | 🟠 v1 7/10: Parte B (falta `Pendrive x3`), escala `BigDecimal`, P3.1 |
| 4. Claves objeto `Customer` + colisión | `CustomerSpendingLab` + `Customer` | 🟠 v1 8/10: `porque` de `Objects.hash` = 62, P4.3, P4.2, `this == o` |
| 5. Orden `TreeMap` | `MapOrderLab` | 🔁 v1 6/10: paso 4 sin `TreeMap` nuevo ni `espero`, P5.2 |
| 6. `Order` con `Map<Product, OrderItem>` | `Order` + `Main` | 🔁 v1 4/10: `addItem` reemplaza en vez de acumular, `HashMap`, `getItems()` |

Conceptos de L03 que reaparecen en L04: receta de acumular (T5 Parte B), `TreeMap` por clave (T5 paso 9,
Sección 9), `unmodifiable` vs copia (T6), escala `BigDecimal` (T1 paso 7, T4 paso 4), `compareTo > 0` (sección 4).

El alumno pidió (2026-10-08) que lo trate como alguien que **no sabe** el tema: lecciones muy explicativas, con
ejemplos, para llegar a 10/10. Mantener ese nivel.

### Deuda de la lección 02 (se avanzó con estas tareas abiertas)

| Tarea | Archivo | Estado |
|-------|---------|--------|
| 0–2 | `SetBasics`, `EqualsHashCodeLab`, `Product` | ✅ / 🟡 8/10 (detalles menores) |
| 3. `hashCode` | `HashSpyLab` | ⏭ saltada; la colisión se re-explica en L03 secciones 0.3 y 7.3 |
| 4. `getClass` vs `instanceof` | `EqualityTypeLab` | 🟡 v2 7/10: mini-tareas **4.A** (ronda getClass real → `size` 2) y **4.B** (simetría, P4.2) |
| 5. `HashSet`/`LinkedHashSet`/`TreeSet` | `SetOrderLab` | 🟡 v1 7/10: paso 4 `List`, P5.3 (`HashSet` por defecto), comentario paso 5 |
| 6. `Order.getDistinctProduct()` | `Order` + `Main` | ✅ v4 8/10 (2026-10-12, ya usa `unmodifiableSet`) |

### Deuda de la lección 01 (no bloquea; parte se practica en la lección 02)

| Tarea L01 | Estado | Pendiente |
|-----------|--------|-----------|
| 1. `ListBasics` | 🟡 7/10 | `porque` de predicciones falladas (pasos 7–10), P1.3 |
| 2. `ListIteration` | 🔁 6/10 | *off-by-one* paso 2, P2.2 (sobrecarga `remove`), predicciones |
| 3. `ProductListLab` | 🔁 6/10 | ternario invertido, P3.1–P3.4 (`BigDecimal(double)`, inmutabilidad) |
| 4. `Order` | 🔁 7/10 | P4.2 (`final`), paso 13, justificar `copyOf` |
| 5. `ContainsLab` | 🟡 7/10 | P5.1/P5.2 → se cubren en la Tarea 1 de la lección 02 |

Detalle en los bloques 🔍 REVISIÓN de `docs/lessons/01-list-arraylist.md`.

---

## 2026-11-16 — Redacción L04 T5/T6 + lecciones 05 y 06 publicadas

* El alumno pidió mejorar la redacción de L04 T5 y T6 ("soy un poco lento para atender") y la teoría de los temas 5 y 6.
* L04 T5/T6 v2: mismas tareas, en pasos chicos; tabla de archivos (comparador ≠ laboratorio con `main`); esqueletos
  con firmas; tablas "¿en qué `if` entra primero?" y de `addProduct`; `getCheapest` vacío con 3 opciones explícitas.
* L05 (`record`, `enum` con reglas, `switch` moderno, `Optional`, `var`, inmutabilidad): cada sección con "🧠 En una
  frase"; trampa `BigDecimal` en record (1.5 ≠ 1.50 → `setScale`); entidad vs valor (deuda L02). Tareas: `Money`,
  inmutabilidad superficial, `OrderStatus`, `SwitchLab`, `Optional` en `Catalog`, `Order` con estado + `OrderSummary`.
* L06 (excepciones + `java.time`): usa su `Order.addItem` (try/catch que traga) como antipatrón; tareas `Inventory`
  con `InsufficientStockException`, CSV con try-with-resources, `Renewal` inmutable con `statusOn(today)`.
* Todo ejecutado en Java 21 (soluciones de referencia en el scratchpad, no en el repo).

## 2026-10-21 — Revisión Tarea 6 (L03)

### Bien hecho
* campo `Map<Product, OrderItem>`; totales con `values()`; `removeItem` usa lo que devuelve `remove` vs `null`
* `laptop2` a `"1000"`; `toString` en `Order`/`Customer` para depurar

### Errores detectados
* **concepto A otra vez:** `addItem` hace solo `put` → reemplaza la línea (Laptop x3 → x1 → laptop2 x1). No aplicó la receta de acumular
* `HashMap` en vez de la implementación con orden de inserción
* `getItems()` cambió a `Map` → modificó `Main` (rompe la restricción); `removeItem(coursePython)` en vez de `mouse`
* `try/catch` que no pueden ocurrir; `? true : false`; `getDistinctProduct()` aún con `for`
* sin FOTO ANTES/DESPUÉS ni P6.1–P6.5 (por eso no vio que el total cambió)

## 2026-10-15 — Revisión teoría L03 + tareas publicadas

### Bien hecho
* 🧪 secciones 4 y 5: **todas las predicciones correctas** (put → null/30, NPE por unboxing, orden de LinkedHashMap, suma 101)
* autoevaluación 2, 4, 9 correctas; secciones 8 y 9-1 bien

### Errores detectados
* `size`/`get` invertidos tras dos `put` a la misma clave (cree que size 2, get 1)
* 🧪 sección 6 (acumular) sin hacer; autoevaluación 5 vacía y 6 a medias → no tiene la receta de acumular
* 🧪 sección 7 usó el mismo objeto dos veces (experimento sin la variable a probar, como L01 T5); cree que `put` devuelve la clave
* autoevaluación 8 (colisión) vacía → la deuda de L02 T3 persiste → Tarea 4 Ronda 3
* `Map.of` con clave duplicada: cree que "mezcla" (lanza IAE); `imprimir(Objects o)` confunde `Objects` con `Object`
* git: `.class` de `out/production/` versionados (pendiente `git rm --cached`, con el alumno)
* Tono: en `Main` escribió "¿comprendes? ¿qué más quieres que te explique?" (frustración con la revisión de T6) → revisiones
  más cortas, valorar lo que hizo bien primero

## 2026-10-08 — Paso a la lección 03 (`Map`), solo teoría

* El alumno pide avanzar y siente sus notas "bajísimas"; pide lecciones detalladas, como para alguien que no sabe.
* Creada `docs/lessons/03-map.md`: todos los ejemplos ejecutados en Java 21 (incl. `Map.copyOf` cambia de orden entre ejecuciones).
* Tarea 6 de L02 aparece en el commit `4a871fe`, pero el alumno dice que la final está en casa → revisar cuando la suba.

## 2026-10-06 — Revisión Tarea 5 (lección 02)

* Avanzó sin hacer 4.A/4.B (siguen pendientes: ronda `getClass` real, concepto de simetría).

### Bien hecho
* `HashSet` predicho bien (5, orden impredecible); `real` + `porque` escritos en cada fallo; P5.1 y P5.2 correctas
* eligió `LinkedHashSet` para quitar duplicados conservando el orden; vio el `ClassCastException`

### Errores detectados
* **concepto:** creyó que solo `HashSet` quita duplicados (predijo 7 para `TreeSet`/`LinkedHashSet`)
* paso 4: dejó un `Set<Integer>` en vez de la `List<Integer>` pedida
* P5.3: `LinkedHashSet` por defecto "porque es el más básico" (es `HashSet`)
* paso 5: no predijo dónde falla; dice "sobrescribir métodos del TreeSet" en vez de "Product implementa Comparable"

## 2026-10-06 — Revisión Tarea 4 (lección 02)

* El alumno salta la Tarea 3 ("muchas veces no termino de entender tus tareas"). Deuda: colisión (mismo hashCode,
  distinto equals) + P3.4 → hacerla reaparecer en Tarea 5/6. Revisiones más cortas y sin ambigüedad.

### Bien hecho
* pasos 1–4 exactos con `espero` ✅; decisión `instanceof` con `equals` solo en `Product` (sin subclases que lo sobrescriban)
* P4.1: intuye bien que la simetría se rompe si una subclase sobrescribe `equals`; P4.2: id autoincremental = un solo producto

### Errores detectados
* tabla: `set.size()` con `getClass` anotado como `false` (es un `int`; real `2`) → posiblemente no ejecutó la ronda
* P4.2: no conecta el dominio con la decisión; justifica con "menos código / lo entiendo mejor"; no entendió "versión"
  (pregunta mal redactada por el mentor)
* cree que `getClass` devuelve el nombre de la clase (devuelve el objeto `Class` exacto)
* v2 (7/10): casilla `size` getClass ahora `1` (real `2`) → no ejecutó la ronda (la tarea no decía cómo) → mini-tarea 4.A con la línea exacta.
  **Concepto nuevo:** cree que "simétrico" = "da true" (dijo que getClass no es simétrico con false/false). P4.2 mejoró
  (getClass rompería comparar subclases) pero sigue "menos código" → 4.B con frases para completar.

## 2026-10-05 — Revisión Tarea 3 (lección 02)

### Bien hecho
* `hashCode` solo con `id` → Ronda 3 funciona (`set.add(B)` false, size 2); `id` final; println espía borrado
* columna 3 con predicciones; P3.3 (id mutable → objeto perdido en el cajón viejo) bien encaminada

### Errores detectados
* marcó `set.contains(D) → false ✅` cuando la salida real es `true` (repite el CRÍTICO de la Tarea 1)
* `isValidValue` con `> 0` (rechaza precio 0, cambia la regla) y sin chequeo de `null` (NPE); paso 6 sin hacer
* `hashCode` con `id.intValue()` → NPE con id null (inconsistente con su `equals`)
* P3.1: cree que `add` usa hashCode y `contains` usa equals; P3.4: no conoce la colisión
* P3.2 sin razón técnica (`BigDecimal` 2.0 vs 2.00); P2.3 (sobrecarga) sigue abierta
* v2 (7/10): `null` en `isValidValue` ✅, paso 6 ✅, fila contains(D) corregida ✅. **Nuevo error de concepto:** cree que
  `==` entre `int` compara posiciones de memoria (anotó `hashCode == hashCode` como false; real true).
  Sigue `> 0`. El alumno preguntó si es lento → se propusieron **mini-tareas de ~10 min, una por vez, con experimentos** (aplicado en v2; el alumno hizo las 5 mini-tareas → formato adoptado).
* v3 (8/10): hizo las 5 mini-tareas. ✅ `==` int vs objeto predicho bien, `>= 0`, `Objects.hash`, regla de oro escrita.
  Falta: `add(p2)`/`size` de la colisión y P3.4; volvió a leer mal una línea de la salida (`size` por `hashCode`).
  No entendía por qué `intValue()` de 4294967297 da 1 → se explicó (32 bits, cuentakilómetros).

## 2026-10-05 — Revisión Tarea 2 (lección 02)

### Bien hecho
* `equals(Object)` con `@Override`, `instanceof`, compara solo `id` con `.equals`; sin `hashCode`
* columna 2 de la tabla coincide con la ejecución real; 3 de 4 pruebas rápidas

### Errores detectados
* P2.2: describe el mecanismo del `HashSet` pero no explica por qué acepta a B (hashCode de `Object` → otro cajón);
  confunde `List.contains` (recorre con `equals`) con `HashSet.contains`
* P2.3: no distingue sobrescribir / sobrecarga (misma deuda que `remove(int)` vs `remove(Object)`)
* receta sin `this == o`; variable `res` inútil; `getId().equals` lanza NPE si el otro id es `null`
* columna 2 sin `espero`; falta la prueba reflexiva
* v2: quitó `res`, `equals` ya es seguro con `null`; pero sin `this == o` → `N.equals(N)` false (reflexiva rota).
  Dijo no entender P2.2 → se explicó (hotel/pasaporte) + mini-experimento `HashSpyLab` (println dentro de `equals`)
* v3 (8/10): `this == o` agregado, prueba reflexiva, `HashSpyLab` hecho; **P2.2 correcta** (hashCode distintos →
  equals nunca se evalúa). Pendiente: P2.3 (sobrecarga, 3 revisiones sin cambio → retomar en Tarea 3), quitar println espía

## 2026-10-02 — Paso a la lección 02 (con deuda)

* El alumno pide avanzar sin cerrar la lección 01. Se respeta; la deuda queda registrada arriba y los
  conceptos (`final`, `BigDecimal.compareTo`, valor de retorno vs efecto, `equals` de `Object`) se reutilizan
  en las tareas de la lección 02.
* Creada `docs/lessons/02-equals-hashcode-set.md` (reemplaza el diseño breve de `EqualsHashCodeLab` que estaba aquí).

## 2026-10-02 — 2.ª revisión lección 01

### Mejoró
* experimento de `ContainsLab` corregido, predicciones correctas (3 → 7)
* `OrderItem` valida `null` y cantidad (*fail fast*); detalle con `getSubTotalPrice` (DRY); encapsulación demostrada
* explicó correctamente la `ConcurrentModificationException` (iterator oculto, salta en `next()`)
* `compareTo > 0`, contador para numerar, constante fuera del bucle

### Errores detectados
* predijo que `set` inserta y devuelve el valor nuevo → cascada de predicciones falladas sin reconciliar
* *off-by-one*: `for (i < size() - 1)` no imprime el último
* ternario invertido en `findByName` (imprime "no existe!" para un producto que existe) sin notarlo
* P3.2: cree que `BigDecimal` solo acepta `String` (no conoce el problema de `double` binario)
* P2.2 (sobrecarga) y P4.2 (`final`) sin responder de nuevo; paso 13 de la Tarea 4 sin hacer
* repite `Integer sum` y `ArrayList<Integer>` como tipo declarado

## 2026-10-01 — Code review lección 01 (`List`/`ArrayList`)

### Bien hecho
* `BigDecimal`: `ZERO`, `total = total.add(...)`, constructor con String
* `Iterator` + `it.remove()`, `removeIf`, `List.copyOf` en `getItems()`, `instanceof` + cast
* `getItemCount` / `getTotalUnits` / `removeItem` con validación de índice

### Errores detectados
* ninguna predicción `// espero:` en las 5 tareas; varios sub-pasos sin hacer
* P2.1: cree que la CME se evita por `hasNext()` (no conoce el iterator oculto del for-each)
* P2.2: no identificó la sobrecarga `remove(int)` vs `remove(Object)`
* P4.2: `final` explicado de forma ambigua (no distingue referencia de contenido)
* `compareTo(...) >= 1` en vez de `> 0`
* `findByName` lanza excepción con lista vacía (excepción para un resultado normal)
* lógica de subtotal duplicada en `Main`; encapsulación no demostrada (paso 12)
* Tarea 5: agregó ambos laptops → experimento invalidado
* declaración `ArrayList<Integer> t1` (implementación en vez de interfaz); `Integer` como acumulador

### Siguiente
Rehacer las tareas 1–5 de la lección 01 → luego semana 2 (`equals`/`hashCode` + `Set`).

## 2026-09-29 — Replanificación: volver a `List`

* El alumno indica que se saltó `List`/`ArrayList` (solo introducción). Se pospone `equals/hashCode`.
* Revisión del código relacionado con listas (hallazgos que cubren las tareas de la lección 01):
  * `Order` no expone sus items → el "detalle por producto" de `Main` no se puede implementar
  * `OrderItem` sin getters, no valida `product == null`, mensaje "cannot be negative" pero rechaza 0
  * `Order`: `new ArrayList<OrderItem>()` sin diamond, lista no `final`, `new BigDecimal("0")` en vez de `ZERO`
  * `Product` sin `getId()` ni `toString()` → imprimir una `List<Product>` muestra `Laptop@1b6d3586`
  * `CollectiosPolimorfismo`: variable `listProducts` para una `List<Shippable>` (nombre engañoso)
* Entorno: en la terminal `javac` es 21 pero `java` es 11 → `UnsupportedClassVersionError`
  (ver `CLAUDE.md` → Entorno).

## 2026-09-29 — Diagnóstico inicial (a partir del código existente)

> Estado inferido de inspeccionar el código y los commits (`poo`, `update`, `collections`).
> No hubo code review previo: esto es un punto de partida, no un certificado de dominio.

### Practicado (según el código)

* clases, constructores, encapsulación básica (campos `private`, getters)
* validación en constructor con `IllegalArgumentException`
* `BigDecimal` / `BigInteger`
* herencia: `Product` → `PhysicalProduct` → `Laptop`, `PhysicalBook`, `Furnuture`
* interfaces: `Shippable`, `Downloadable`, `Renewable`, `ShippingStragy`
* enum: `RenewalStatus`
* composición: `Order` → `List<OrderItem>` → `Product`
* polimorfismo con colecciones: `List<Shippable>` (`practical/CollectiosPolimorfismo`)
* primer intento de Strategy (`ShippingStragy`, `PhysicalShipping`, `NoShipping`) — no conectado aún

### Errores detectados

* `Product.isValidValue` compara con `floatValue()` → pierde precisión y no valida `null`
* `setPrice` devuelve `false` en silencio mientras el constructor lanza excepción (inconsistencia)
* subclases redeclaran `implements Shippable` y sobrescriben sin `@Override`
* lógica duplicada en `Laptop`, `PhysicalBook`, `Furnuture` (`price + weight`, suma unidades distintas)
* dos diseños de envío en paralelo (`Shippable` vs `ShippingStragy`) sin decidir
* comentario: "heredan comportamiento" como explicación del polimorfismo con interfaces (es subtipado + dynamic dispatch)
* convenciones: paquetes en mayúscula (`Models`, `Interfaces`), typos en nombres de clases

### Pendiente

* List / ArrayList a fondo (lección 01, en curso)
* equals() / hashCode()
* Set, HashSet, LinkedHashSet, TreeSet
* Map, HashMap
* Comparable / Comparator
* records, Optional (Fase 1, sin evidencia en el código)

### Siguiente

~~Collections → `equals()` / `hashCode()`~~ → reemplazado: primero `List`/`ArrayList` (ver TAREA EN CURSO)
