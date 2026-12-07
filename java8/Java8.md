## 1. Stream API
The Stream API (java.util.stream) lets you process sequences of elements declaratively in a pipeline rather than writing manual loops.

Pipeline structure: Every stream pipeline has a source (like a Collection, array, or generator), zero or more intermediate operations (filter, map, sorted, distinct, limit, skip, flatMap), and one terminal operation (collect, forEach, reduce, count, toList, findFirst, anyMatch).

Lazy pull execution: Intermediate operations do not run immediately when chained; they build up a plan and only pull elements on demand when a terminal operation runs.

Single-use rule: A stream does not store elements-once a terminal operation consumes it, that stream instance cannot be reused.

## 2. Collectors
Collectors (java.util.stream.Collectors) is a utility class providing Collector implementations passed to .collect(...) to perform mutable reductions-accumulating elements into containers or summaries.

Collections & strings: toList(), toSet(), toMap(...), toCollection(...), and joining(delimiter, prefix, suffix) turn stream elements into collections, maps, or formatted strings.

Grouping & partitioning: groupingBy(classifier) buckets elements by any key function into a Map<K, List<T>>, while partitioningBy(predicate) splits them into true and false buckets (Map<Boolean, List<T>>).

Downstream & numeric collectors: Collectors like counting(), mapping(...), averagingInt(...), summingInt(...), and summarizingInt(...) can work on their own or as downstream collectors inside groupingBy / partitioningBy to aggregate each group.

## 3. Optional
Optional<T> (java.util.Optional) is a container object that either holds a non-null value or is empty, designed to make absent results explicit in APIs.

Safe creation: Use Optional.of(value) when non-null is guaranteed, Optional.ofNullable(value) when a value might be null, and Optional.empty() for no value.

Chaining & fallbacks: Methods like map(...), flatMap(...), and filter(...) transform or guard values cleanly, while orElse(...), orElseGet(...), orElseThrow(...), and ifPresent(...) handle missing values without raw null checks.

Key habits: Prefer orElseGet(...) over orElse(...) when computing or creating a fallback is costly, avoid calling .get() without checking, and mainly use Optional as a return type rather than for fields or method parameters.

## 4. Date and Time API (java.time)
The java.time API replaces legacy Date, Calendar, and SimpleDateFormat with immutable, thread-safe classes designed around clear domain concepts.

Local vs. zoned vs. machine time: LocalDate holds a date (YYYY-MM-DD), LocalTime holds a time-of-day, LocalDateTime combines both without a time zone, ZonedDateTime adds time zone and daylight-saving rules, and Instant represents a UTC machine timestamp.

Amounts of time & formatting: Period measures calendar differences (years, months, days), Duration measures time-based differences (hours, minutes, seconds, nanoseconds), and DateTimeFormatter safely formats and parses date-time strings.

Immutability: Operations like .plusDays(...) or .withZoneSameInstant(...) return a new object instead of mutating existing instances.

## 5. CompletableFuture
CompletableFuture<T> (java.util.concurrent.CompletableFuture) supports asynchronous, non-blocking task pipelines and explicit completion beyond basic Future.

Starting async tasks: supplyAsync(...) runs a Supplier and returns a value asynchronously, while runAsync(...) runs a Runnable with no return value-using ForkJoinPool.commonPool() by default or a custom Executor you supply.

Chaining & combining stages: thenApply(...) transforms a completed result, thenCompose(...) chains another CompletableFuture, thenCombine(...) merges results from two futures, and allOf(...) / anyOf(...) coordinate multiple futures.

Error handling & waiting: exceptionally(...) and handle(...) catch or recover from failures in the pipeline, while .join() or .get() retrieves the final result when needed.