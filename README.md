# Java 8 Features — Hands-On Learning Path

A chapter-by-chapter collection of small, runnable Java programs that walk through the features introduced in **Java 8**: lambdas, functional interfaces, method references, the Streams API, `Optional`, the new Date/Time API, and the Java 8 additions to the Collections Framework.

Every example is a single, self-contained class with a `main` method — open it, run it, read the output, tweak it.

---

## Table of Contents

- [What You'll Learn](#what-youll-learn)
- [Project Structure](#project-structure)
- [Chapters](#chapters)
- [Getting Started](#getting-started)
- [Recommended Learning Order](#recommended-learning-order)
- [Quick Reference Cheat Sheet](#quick-reference-cheat-sheet)

---

## What You'll Learn

| Area | Topics |
|------|--------|
| **Functional programming** | Lambda syntax, effectively-final capture, `@FunctionalInterface`, `Predicate` / `Function` / `Consumer` / `Supplier`, chaining with `and`, `or`, `negate`, `andThen`, `compose` |
| **Method references** | Static, bound instance, unbound instance, and constructor references |
| **Interfaces** | `default` and `static` methods, resolving the diamond problem |
| **Collections** | `List`, `Set`, `Map`, `Queue`, `Deque`, `PriorityQueue`, iteration styles, `Comparable` vs `Comparator` |
| **Java 8 collection APIs** | `forEach`, `removeIf`, `replaceAll`, `getOrDefault`, `putIfAbsent`, `merge`, `computeIfAbsent`, `computeIfPresent` |
| **Streams** | Creating streams, laziness, intermediate vs terminal operations, `flatMap`, `reduce`, `Collectors` (`groupingBy`, `partitioningBy`, `joining`, `toMap`), primitive streams, parallel streams |
| **Optional** | Avoiding `null`, `orElse`, `orElseGet`, `orElseThrow`, `ifPresent`, `map` |
| **Date & Time** | `LocalDate`, `LocalDateTime`, `Period`, `Duration`, `ChronoUnit` |
| **Misc. additions** | `String.join`, `StringJoiner`, `Base64`, `Arrays.parallelSort` |

---

## Project Structure

```
Java_8/
├── Chapter01_Whats_New_in_Java_8/
│   └── BeforeAfter/BeforeAfter.java
├── Chapter02_Lambda_Expressions/
│   ├── LambdaBasics/LambdaBasics.java
│   └── LambdaCapture/LambdaCapture.java
├── ...
├── Chapter24_Mini_Project_Employee_Analytics/
│   └── EmployeeAnalytics/EmployeeAnalytics.java
└── Chapter26_Practice_Exercises_with_Solutions/
    └── Solutions/Solutions.java
```

- Each **chapter** folder is an IntelliJ IDEA module.
- Each **sub-folder** inside a chapter is a source root containing one example class (default package — no `package` declaration).
- Compiled output goes to `out/`.

---

## Chapters

### Part 1 — Functional Foundations

| # | Chapter | Examples | What it covers |
|---|---------|----------|----------------|
| 01 | [What's New in Java 8](Chapter01_Whats_New_in_Java_8) | `BeforeAfter` | Same task three ways: anonymous inner class → lambda → stream pipeline |
| 02 | [Lambda Expressions](Chapter02_Lambda_Expressions) | `LambdaBasics`, `LambdaCapture` | Lambda syntax (zero/one/two params, block bodies); capturing *effectively final* variables |
| 03 | [Functional Interfaces](Chapter03_Functional_Interfaces) | `FunctionalDemo` | Writing your own `@FunctionalInterface` and passing behaviour as a parameter |
| 04 | [Built-in Functional Interfaces](Chapter04_Built_in_Functional_Interfaces) | `BuiltInFI`, `ChainingDemo` | `Predicate`, `Function`, `Consumer`, `Supplier`, `BiFunction`; composing with `andThen` vs `compose` |
| 05 | [Method References](Chapter05_Method_References) | `MethodRefDemo` | The four kinds of method references (`Class::static`, `obj::method`, `Class::instance`, `Class::new`) |
| 06 | [Default & Static Methods in Interfaces](Chapter06_Default_Static_Methods_in_Interfaces) | `DefaultStaticDemo`, `DiamondDemo` | Evolving interfaces without breaking implementors; resolving conflicting defaults |

### Part 2 — Collections Framework (with Java 8 Enhancements)

| # | Chapter | Examples | What it covers |
|---|---------|----------|----------------|
| 07 | [Collections Framework Overview](Chapter07_Collections_Framework_Overview) | `CollectionsTour` | A quick tour of the main collection types |
| 08 | [List: ArrayList & LinkedList](Chapter08_List_ArrayList_LinkedList) | `ListDemo`, `LinkedListDemo` | List operations plus Java 8's `removeIf`, `replaceAll`, `sort` |
| 09 | [Set: HashSet, LinkedHashSet, TreeSet](Chapter09_Set_HashSet_LinkedHashSet_TreeSet) | `SetDemo`, `SetOperations` | Ordering behaviour, duplicates, union / intersection / difference |
| 10 | [Map: HashMap, LinkedHashMap, TreeMap](Chapter10_Map_HashMap_LinkedHashMap_TreeMap) | `MapDemo`, `MapTypes` | Map basics, `entrySet()` iteration, ordering differences |
| 11 | [Queue, Deque & PriorityQueue](Chapter11_Queue_Deque_PriorityQueue) | `QueueDemo` | FIFO queues, deques, min-heap and max-heap via `Comparator` |
| 12 | [Iterating Collections](Chapter12_Iterating_Collections) | `IterationDemo`, `ForEachJava8` | Indexed loop, for-each, `Iterator` (safe removal), `forEach` with lambdas / `BiConsumer` |
| 13 | [Sorting: Comparable & Comparator](Chapter13_Sorting_Comparable_Comparator) | `ComparableDemo`, `ComparatorDemo` | Natural ordering vs `Comparator.comparing(...).thenComparing(...).reversed()` |
| 14 | [Java 8 Map Enhancements](Chapter14_Java_8_Map_Enhancements) | `MapJava8`, `MapCounting` | `getOrDefault`, `putIfAbsent`, `computeIfPresent`, `replaceAll`, counting with `merge`, grouping with `computeIfAbsent` |

### Part 3 — Streams API

| # | Chapter | Examples | What it covers |
|---|---------|----------|----------------|
| 15 | [Introduction to Streams](Chapter15_Introduction_to_Streams) | `StreamIntro`, `CreateStreams`, `LazyDemo` | Loops vs pipelines; creating streams (collections, arrays, `Stream.of`, `iterate`, `generate`); laziness and single-use streams |
| 16 | [Intermediate Operations](Chapter16_Intermediate_Operations) | `IntermediateOps`, `FlatMapDemo` | `filter`, `map`, `distinct`, `sorted`, `peek`, `limit`, `skip`; flattening with `flatMap` |
| 17 | [Terminal Operations](Chapter17_Terminal_Operations) | `TerminalOps` | `count`, `min`/`max`, `reduce`, `anyMatch`/`allMatch`/`noneMatch`, `findFirst` |
| 18 | [Collectors](Chapter18_Collectors) | `CollectorsBasic`, `GroupingDemo` | `toList`, `toSet`, `toMap`, `joining`, `groupingBy`, `partitioningBy`, downstream collectors |
| 19 | [Primitive Streams](Chapter19_Primitive_Streams) | `PrimitiveStreams` | `IntStream.range` vs `rangeClosed`, avoiding boxing overhead, `summaryStatistics` |
| 20 | [Parallel Streams](Chapter20_Parallel_Streams) | `ParallelDemo` | `parallelStream()`, ordering with `forEach` vs `forEachOrdered` |

### Part 4 — Other Java 8 APIs

| # | Chapter | Examples | What it covers |
|---|---------|----------|----------------|
| 21 | [Optional](Chapter21_Optional) | `OptionalDemo` | Returning `Optional` instead of `null`; `orElse`, `orElseGet`, `orElseThrow`, `ifPresent`, `map` |
| 22 | [Date & Time API](Chapter22_Date_Time_API) | `DateTimeDemo`, `PeriodDurationDemo` | Immutable `java.time` types; `Period`, `Duration`, `ChronoUnit.between` |
| 23 | [Other Useful Additions](Chapter23_Other_Useful_Additions) | `OtherFeatures` | `String.join`, `StringJoiner`, `Base64` encode/decode, `Arrays.parallelSort` |

### Part 5 — Putting It All Together

| # | Chapter | Examples | What it covers |
|---|---------|----------|----------------|
| 24 | [Mini Project: Employee Analytics](Chapter24_Mini_Project_Employee_Analytics) | `EmployeeAnalytics` | Real-world style queries on an employee list: filter + sort, highest paid, total payroll, average salary per department, top-N, largest department |
| 26 | [Practice Exercises with Solutions](Chapter26_Practice_Exercises_with_Solutions) | `Solutions` | 10 classic stream interview-style questions (second-highest number, character frequency, group words by length, and more) |

> **Tip:** Try solving the Chapter 26 questions yourself before reading `Solutions.java`.

---

## Getting Started

### Prerequisites

- **JDK 8 or newer** (the IntelliJ project is configured with JDK 22, but all examples use Java 8 APIs only)
- Optional: **IntelliJ IDEA** (Community or Ultimate)

### Option 1 — IntelliJ IDEA

1. Clone the repository:
   ```bash
   git clone <repository-url>
   ```
2. Open the `Java_8` folder in IntelliJ IDEA (**File → Open**).
3. Make sure a JDK is set under **File → Project Structure → Project → SDK**.
4. Open any example class and click the green ▶ next to `main`.

### Option 2 — Command line

From the repository root, compile and run any example:

```bash
javac -d out Chapter15_Introduction_to_Streams/StreamIntro/StreamIntro.java
java -cp out StreamIntro
```

On **JDK 11+** you can skip the compile step and run the source file directly:

```bash
java Chapter24_Mini_Project_Employee_Analytics/EmployeeAnalytics/EmployeeAnalytics.java
```

---

## Recommended Learning Order

```
Lambdas (02) ─► Functional Interfaces (03, 04) ─► Method References (05) ─► Default Methods (06)
        │
        ▼
Collections (07 – 14) ─► Streams (15 – 20) ─► Optional (21) ─► Date/Time (22) ─► Extras (23)
        │
        ▼
Mini Project (24) ─► Practice Exercises (26)
```

Already comfortable with collections? Skip chapters 07–13 and go straight from 06 to 14.

---

## Quick Reference Cheat Sheet

```java
// Lambda
Comparator<String> byLength = (a, b) -> a.length() - b.length();

// Method reference
list.forEach(System.out::println);

// Stream pipeline
List<String> result = names.stream()
        .filter(n -> n.startsWith("A"))
        .map(String::toUpperCase)
        .sorted()
        .collect(Collectors.toList());

// Grouping
Map<String, Long> countByDept = emps.stream()
        .collect(Collectors.groupingBy(Employee::getDept, Collectors.counting()));

// Counting with Map.merge
freq.merge(word, 1, Integer::sum);

// Optional
String name = findUser(id).map(User::getName).orElse("Unknown");

// Date/Time
long days = ChronoUnit.DAYS.between(LocalDate.of(2024, 1, 1), LocalDate.now());
```

---

## Contributing

Found a mistake or want to add an example? Pull requests are welcome:

1. Fork the repo and create a branch (`git checkout -b feature/new-example`).
2. Add your example as a self-contained class with a `main` method inside the relevant chapter.
3. Keep examples short and focused on a single idea.
4. Open a pull request describing what the example teaches.

---

Happy learning! ⭐ If this repo helps you, consider giving it a star.
