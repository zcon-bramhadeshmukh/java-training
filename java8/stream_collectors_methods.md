# Java `Stream` & `Collectors` Methods Reference

A complete breakdown of how all the `Stream` and `Collectors` methods practiced in `src/ExStream.java` and
`ExCollectors.java` work under the hood.

---

## Part 1: `Stream` Methods (`src/ExStream.java`)

### 1. Stream Creation Methods (Source Operations)

* **`Collection.stream()`**
    * **Type:** Source operation
    * **How it works:** Creates a sequential `Stream` backed by the elements of the collection (`list`) without
      modifying the original collection. Elements are pulled lazily only when a terminal operation runs.
* **`Stream.iterate(seed, UnaryOperator<T>)`**
    * **Type:** Infinite source operation
    * **How it works:** Starts with `seed` (e.g., `2`) and generates each subsequent element by applying the function
      (`n -> n + 2`) to the previous element. Because it is unbounded, it must be paired with a short-circuiting
      operation like `.limit(n)`.
* **`Stream.generate(Supplier<T>)`**
    * **Type:** Infinite source operation
    * **How it works:** Produces an unordered, infinite stream where each element is generated on demand by invoking the
      `Supplier` (e.g., `Math::random`). Requires `.limit(n)` or another short-circuiting terminal operation to
      terminate.
* **`Stream.of(T... values)`**
    * **Type:** Finite source operation
    * **How it works:** Creates a sequential ordered stream containing the exact fixed elements passed as arguments
      (`1, 2, 3, 4, 5`).
* **`Stream.empty()`**
    * **Type:** Finite source operation
    * **How it works:** Creates an empty sequential stream containing zero elements-useful as a safe fallback instead of
      returning `null`.
* **`Stream.concat(Stream<? extends T> a, Stream<? extends T> b)`**
    * **Type:** Static stream-combining operation
    * **How it works:** Creates a lazily concatenated stream consisting of all elements of the first stream followed by
      all elements of the second stream. Both input streams must be unconsumed (`IllegalStateException` is thrown if
      either was already operated upon).

---

### 2. Intermediate Operations (Lazy Pipeline Transformations)

* **`filter(Predicate<? super T> predicate)`**
    * **Type:** Stateless intermediate operation
    * **How it works:** Tests each incoming element against the boolean condition (`Predicate`). Elements returning
      `true` pass downstream; elements returning `false` are discarded.
* **`map(Function<? super T, ? extends R> mapper)`**
    * **Type:** Stateless intermediate operation
    * **How it works:** Applies a 1-to-1 transformation function to each element (`i -> i * i`), producing a new stream
      of the mapped results.
* **`flatMap(Function<? super T, ? extends Stream<? extends R>> mapper)`**
    * **Type:** Stateless intermediate operation
    * **How it works:** Maps each element to a `Stream` (1-to-many or 1-to-0) and **flattens** all resulting streams
      into a single continuous stream (`Stream.of(i, i * 10)` turns 8 numbers into 16 flattened elements).
* **`flatMapToInt(Function<? super T, ? extends IntStream> mapper)`**
    * **Type:** Stateless primitive-specialized intermediate operation
    * **How it works:** Maps each element to an `IntStream` and flattens them into a single primitive `IntStream`
      -avoiding `Integer` boxing overhead and unlocking primitive terminal operations like `.sum()` and `.average()`. *(
      Variants: `flatMapToLong`, `flatMapToDouble`.)*
* **`distinct()`**
    * **Type:** Stateful intermediate operation
    * **How it works:** Filters out duplicate elements using `Object.equals()` and `hashCode()`, preserving encounter
      order for sequential streams.
* **`sorted()`**
    * **Type:** Stateful intermediate operation
    * **How it works:** Buffers elements and sorts them in natural ascending order (requiring elements to implement
      `Comparable`, such as `Integer`). *(An overloaded `sorted(Comparator)` accepts custom sort rules.)*
* **`limit(long maxSize)`**
    * **Type:** Short-circuiting stateful intermediate operation
    * **How it works:** Allows at most `maxSize` elements to pass downstream. Once `maxSize` elements have been emitted,
      it stops pulling any further elements from upstream.
* **`skip(long n)`**
    * **Type:** Stateful intermediate operation
    * **How it works:** Discards the first `n` elements of the stream and passes all remaining elements downstream. If
      the stream has fewer than `n` elements, an empty stream is produced.
* **`peek(Consumer<? super T> action)`**
    * **Type:** Stateless intermediate operation
    * **How it works:** Executes a side-effect action on each element as it flows through the pipeline without modifying
      the stream elements-primarily intended for debugging/logging pipeline stages.

---

### 3. Terminal Operations (Trigger Execution & Close Stream)

* **`forEach(Consumer<? super T> action)`**
    * **Type:** Terminal operation
    * **How it works:** Consumes every element reaching the end of the pipeline and executes the given `Consumer`
      (`System.out::println`). Does not guarantee encounter order in parallel streams.
* **`toList()`** *(Introduced in Java 16; in Java 8 use `.collect(Collectors.toList())`)*
    * **Type:** Terminal operation
    * **How it works:** Gathers all stream elements into an unmodifiable `List<T>` and closes the stream.
* **`reduce(T identity, BinaryOperator<T> accumulator)`**
    * **Type:** Terminal reduction operation
    * **How it works:** Folds all stream elements into a single summary value starting from `identity` (`0` for
      addition, `1` for multiplication) and repeatedly applying `accumulator` (`(a, b) -> a + b`). Returns `identity` if
      the stream is empty.
* **`count()`**
    * **Type:** Terminal reduction operation
    * **How it works:** Counts the total number of elements reaching the end of the stream and returns the result as a
      `long`.
* **`min(Comparator<? super T> comparator)`**
    * **Type:** Terminal reduction operation
    * **How it works:** Finds the smallest element according to `comparator` (`Integer::compare`) and returns it wrapped
      in an `Optional<T>` (empty if the stream is empty).
* **`max(Comparator<? super T> comparator)`**
    * **Type:** Terminal reduction operation
    * **How it works:** Finds the largest element according to `comparator` (`Integer::compare`) and returns it wrapped
      in an `Optional<T>` (empty if the stream is empty).
* **`anyMatch(Predicate<? super T> predicate)`**
    * **Type:** Short-circuiting terminal operation
    * **How it works:** Evaluates elements lazily and immediately returns `true` as soon as **at least one** element
      matches the predicate (stopping early); returns `false` if none match or the stream is empty.
* **`allMatch(Predicate<? super T> predicate)`**
    * **Type:** Short-circuiting terminal operation
    * **How it works:** Returns `true` only if **every** element matches the predicate. Short-circuits and returns
      `false` immediately upon finding the first non-matching element (returns `true` on an empty stream).
* **`noneMatch(Predicate<? super T> predicate)`**
    * **Type:** Short-circuiting terminal operation
    * **How it works:** Returns `true` if **zero** elements match the predicate. Short-circuits and returns `false`
      immediately upon finding the first matching element (returns `true` on an empty stream).
* **`findFirst()`**
    * **Type:** Short-circuiting terminal operation
    * **How it works:** Stops processing as soon as the **first** element in encounter order reaches the end and returns
      it inside an `Optional<T>` (`Optional.empty()` if empty).
* **`findAny()`**
    * **Type:** Short-circuiting terminal operation
    * **How it works:** Returns an `Optional<T>` containing *any* element encountered-behaves like `findFirst()` on
      sequential streams, but allows parallel streams to return whichever thread finds an element first without ordering
      overhead.

---

## Part 2: `Collectors` Methods (`src/ExCollectors.java`)

Used inside `stream.collect(...)` to perform mutable reductions and build collections, maps, strings, or summary
statistics:

### 1. Collection & Map Builders

* **`Collectors.toList()`**
    * **How it works:** Accumulates stream elements into a `List<T>` (in standard JDK implementations, a mutable
      `ArrayList`) preserving encounter order.
* **`Collectors.toUnmodifiableList()`** *(Introduced in Java 10)*
    * **How it works:** Accumulates stream elements into a `List<T>` that rejects structural modifications (`add`,
      `remove`, `set` throw `UnsupportedOperationException`) and disallows `null` elements. *(Variants:
      `toUnmodifiableSet()`, `toUnmodifiableMap()`.)*
* **`Collectors.toSet()`**
    * **How it works:** Accumulates unique stream elements into a `Set<T>` (typically a `HashSet`), automatically
      deduplicating via `equals()` and `hashCode()`.
* **`Collectors.toCollection(Supplier<C> collectionFactory)`**
    * **How it works:** Collects elements into a specific `Collection` type created by your supplier (e.g.,
      `TreeSet::new`, which stores unique elements in sorted order).
* **`Collectors.toMap(Function<T, K> keyMapper, Function<T, V> valueMapper)`**
    * **How it works:** Builds a `Map<K, V>` by applying `keyMapper` and `valueMapper` to each element. Throws
      `IllegalStateException` if duplicate keys are encountered unless a 3rd merge-function argument is provided.

---

### 2. Grouping, Partitioning & Downstream Adapters

* **`Collectors.groupingBy(Function<? super T, ? extends K> classifier)`**
    * **How it works:** Groups elements by the key returned by `classifier` (`s -> s.length()`), producing a
      `Map<K, List<T>>`. Can also accept a second **downstream collector** (e.g., `Collectors.counting()`) to aggregate
      each group's list into another result.
* **`Collectors.partitioningBy(Predicate<? super T> predicate)`**
    * **How it works:** A specialized boolean form of `groupingBy` that splits elements into a `Map<Boolean, List<T>>`
      with exactly two keys: `true` (matching elements) and `false` (non-matching elements).
* **`Collectors.mapping(Function<? super T, ? extends U> mapper, Collector<? super U, A, R> downstream)`**
    * **How it works:** Transforms each element using `mapper` (`s -> s.toUpperCase()`) before passing the mapped value
      into `downstream` (`Collectors.toList()`). Especially useful as a downstream collector inside `groupingBy(...)`.

---

### 3. Aggregations, Strings & Numeric Summaries

* **`Collectors.counting()`**
    * **How it works:** Counts the number of input elements and returns a `Long` (`0L` if empty)-most commonly used as a
      downstream collector inside `groupingBy(...)`.
* **`Collectors.joining(CharSequence delimiter)`**
    * **How it works:** Concatenates `CharSequence` / `String` elements in encounter order separated by `delimiter`
      (`", "`). *(Overloads: `joining()` with no delimiter, and `joining(delimiter, prefix, suffix)`.)*
* **`Collectors.reducing(T identity, BinaryOperator<T> op)`**
    * **How it works:** Performs a reduction starting from `identity` (`""`) using `op` (`(s1, s2) -> s1 + s2`),
      primarily intended for multi-level reductions inside `groupingBy` or `partitioningBy`.
* **`Collectors.summarizingInt(ToIntFunction<? super T> mapper)`**
    * **How it works:** Maps each element to an `int` (`s -> s.length()`) and computes **count, sum, min, average, and
      max** in a single pass, returning an `IntSummaryStatistics` object. *(Variants: `summarizingLong`,
      `summarizingDouble`.)*
* **`Collectors.averagingInt(ToIntFunction<? super T> mapper)`**
    * **How it works:** Maps each element to an `int` (`String::length`) and returns the arithmetic mean as a `Double`
      (`0.0` if the stream is empty). *(Variants: `averagingLong`, `averagingDouble`.)*