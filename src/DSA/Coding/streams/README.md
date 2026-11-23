# Java Streams Practice: Visual Problem Guide

This directory contains **53 distinct source-backed exercises or interview problems**. Each entry keeps the implementation in the repository as the source of truth and documents the question, examples, approach, visual state changes, complexity, exact solution code, and debugging checkpoints.

## How to study each entry

```text
question -> examples/constraints -> approach -> invariant
         -> visual dry run -> exact code -> complexity -> debugging
```

Do not start by memorizing the code. First identify what each variable or data structure represents before and after one step. Then use the source-linked implementation to compare your solution.

## Directory index

| # | Question / class | Source | Pattern |
|---:|---|---|---|
| 1 | Commonly Used Stream Methods Part2 | [`CommonlyUsedStreamMethodsPart2.java`](CommonlyUsedStreamMethodsPart2.java) | Java stream pipeline |
| 2 | Commonly Used Stream Methods Part3 | [`CommonlyUsedStreamMethodsPart3.java`](CommonlyUsedStreamMethodsPart3.java) | Java stream pipeline |
| 3 | Given a list of Employee objects, calculate the mathematical average age of male and | [`AverageAgeByGender.java`](AverageAgeByGender.java) | Java stream pipeline |
| 4 | Given a list of Person objects, fetch unique names of people older than 30, sorted | [`AvoidComplexStreams.java`](AvoidComplexStreams.java) | Java stream pipeline |
| 5 | Attempting to reuse a stream throws IllegalStateException (As shown in the video) | [`AvoidReusingStreams.java`](AvoidReusingStreams.java) | Java stream pipeline |
| 6 | Given a list of integers, calculate the mathematical average of all the numbers [00:00:00]. | [`CalculateAverage.java`](CalculateAverage.java) | Java stream pipeline |
| 7 | Given a list of Person objects, sort them alphabetically by their first name, and if | [`ChainedComparisonStream.java`](ChainedComparisonStream.java) | Java stream pipeline |
| 8 | Character Occurrence Count | [`CharacterOccurrenceCount.java`](CharacterOccurrenceCount.java) | Java stream pipeline |
| 9 | Commonly Used Stream Methods | [`CommonlyUsedStreamMethods.java`](CommonlyUsedStreamMethods.java) | Java stream pipeline |
| 10 | Given two already initialized streams, concatenate them into a single comprehensive | [`ConcatenateTwoStreams.java`](ConcatenateTwoStreams.java) | Java stream pipeline |
| 11 | Given an array of integers, return true if all its elements are distinct (unique), | [`ContainsDistinctValues.java`](ContainsDistinctValues.java) | Java stream pipeline |
| 12 | Convert a list of Person objects into a Map where the key is the city string, | [`ConvertListToMap.java`](ConvertListToMap.java) | Java stream pipeline |
| 13 | Given a list of strings, write a Java 8 Stream program to transform all string elements | [`ConvertToUppercase.java`](ConvertToUppercase.java) | Java stream pipeline |
| 14 | Given a primitive int array, print all distinct numbers that start with the digit "1" | [`DistinctNumbersStartingWithOne.java`](DistinctNumbersStartingWithOne.java) | Java stream pipeline |
| 15 | Given a list of integers, find and return a list containing only the unique (distinct) | [`DistinctOddNumbers.java`](DistinctOddNumbers.java) | Java stream pipeline |
| 16 | Given a list of employee objects containing an email string field, calculate the | [`EmployeeDomainOccurrence.java`](EmployeeDomainOccurrence.java) | Java stream pipeline |
| 17 | Given a list of strings, extract only the valid integers and return them as a list of Integers [00:00:08]. | [`ExtractIntegersFromStrings.java`](ExtractIntegersFromStrings.java) | Java stream pipeline |
| 18 | Generate the first 10 numbers of the Fibonacci Sequence using Java 8 Streams [00:00:00]. | [`FibonacciSequence.java`](FibonacciSequence.java) | Java stream pipeline |
| 19 | Filter out employees whose salary is strictly greater than 20,000, increment their | [`FilterAndModifySalary.java`](FilterAndModifySalary.java) | Java stream pipeline |
| 20 | Filter Words By Vowel Count | [`FilterWordsByVowelCount.java`](FilterWordsByVowelCount.java) | Java stream pipeline |
| 21 | Given a list of strings, write a Java 8 Stream program to find and filter out only the | [`FindStringsContainingOnlyDigits.java`](FindStringsContainingOnlyDigits.java) | Java stream pipeline |
| 22 | Given a string, find the first non-repeated character using a single stream pipeline [00:00:06]. | [`FirstNonRepeatedCharacter.java`](FirstNonRepeatedCharacter.java) | Java stream pipeline |
| 23 | Given a string, find the first repeated character using Java 8 Streams [00:00:22]. | [`FirstRepeatedCharacter.java`](FirstRepeatedCharacter.java) | Java stream pipeline |
| 24 | Group Anagrams | [`GroupAnagrams.java`](GroupAnagrams.java) | Java stream pipeline |
| 25 | Given a list of strings, group them based on their first character and return a map | [`GroupByFirstCharacterCount.java`](GroupByFirstCharacterCount.java) | Java stream pipeline |
| 26 | Given an array of strings, group the strings based on their middle character using Java 8 Streams [00:00:00]. | [`GroupByMiddleCharacter.java`](GroupByMiddleCharacter.java) | Java stream pipeline |
| 27 | Given an array of integers, group the numbers by the range bucket they belong to | [`GroupNumbersByRange.java`](GroupNumbersByRange.java) | Java stream pipeline |
| 28 | Unbounded Infinite Streams (Pitfall) | [`InfiniteStreamsBestPractices.java`](InfiniteStreamsBestPractices.java) | Java stream pipeline |
| 29 | Given two lists of integers, find the intersection by extracting only the elements | [`IntersectionOfLists.java`](IntersectionOfLists.java) | Java stream pipeline |
| 30 | Given a list of integers, write a Java 8 Stream program to find the Kth smallest element [00:00:00]. | [`KthSmallestElement.java`](KthSmallestElement.java) | Java stream pipeline |
| 31 | Demonstrate what happens when using `.map()` on a nested structure [00:00:06]. | [`MapVsFlatMap.java`](MapVsFlatMap.java) | Java stream pipeline |
| 32 | Find and print the middle character(s) of a given string using the Java 8 Stream API. | [`MiddleCharacterStream.java`](MiddleCharacterStream.java) | Java stream pipeline |
| 33 | Given an integer array, write a Java 8 Stream program to move all zeros to the | [`MoveZerosToBeginning.java`](MoveZerosToBeginning.java) | Java stream pipeline |
| 34 | Multiply Alternative Numbers | [`MultiplyAlternativeNumbers.java`](MultiplyAlternativeNumbers.java) | Java stream pipeline |
| 35 | Given an array of integers, write a Java 8 Stream program to multiply all of its | [`MultiplyArrayElements.java`](MultiplyArrayElements.java) | Java stream pipeline |
| 36 | Given an array of integers, write a Java 8 Stream program to multiply the first and | [`MultiplyMirrorElements.java`](MultiplyMirrorElements.java) | Java stream pipeline |
| 37 | Filter out and print only the names of products whose price falls below 100 [00:00:13, 00:00:44]. | [`ProductOperationsStream.java`](ProductOperationsStream.java) | Java stream pipeline |
| 38 | Rearrange Numbers | [`RearrangeNumbers.java`](RearrangeNumbers.java) | Java stream pipeline |
| 39 | Remove Duplicates Int Stream | [`RemoveDuplicatesIntStream.java`](RemoveDuplicatesIntStream.java) | Java stream pipeline |
| 40 | Given a list of strings, write a Java 8 Stream program to remove all non-numeric | [`RemoveNonNumericCharacters.java`](RemoveNonNumericCharacters.java) | Java stream pipeline |
| 41 | Second Highest Length Word | [`SecondHighestLengthWord.java`](SecondHighestLengthWord.java) | Java stream pipeline |
| 42 | Second Highest Word Length | [`SecondHighestWordLength.java`](SecondHighestWordLength.java) | Java stream pipeline |
| 43 | Separate Even Odd | [`SeparateEvenOdd.java`](SeparateEvenOdd.java) | Java stream pipeline |
| 44 | Given a list of integers, convert it to a new list containing the squares of each element | [`SquareIntegerElements.java`](SquareIntegerElements.java) | Java stream pipeline |
| 45 | Given a list of integers, convert it to a new list containing the squares of each element | [`SquareIntegersTheory.java`](SquareIntegersTheory.java) | Java stream pipeline |
| 46 | Streams cannot be reused once consumed | [`StreamReuseTheory.java`](StreamReuseTheory.java) | Java stream pipeline |
| 47 | Given a main string, print the absolute count of occurrences of a particular substring | [`SubstringCountStream.java`](SubstringCountStream.java) | Java stream pipeline |
| 48 | Given a list of integers, find the sum of all elements using Java 8 Streams [00:00:14]. | [`SumOfElements.java`](SumOfElements.java) | Java stream pipeline |
| 49 | Transform a stream of Person objects into a single combined string consisting of all | [`TransformPersonToString.java`](TransformPersonToString.java) | Java stream pipeline |
| 50 | Given two lists of integers, find the union of these two lists by combining them | [`UnionOfLists.java`](UnionOfLists.java) | Java stream pipeline |
| 51 | Given an integer array containing duplicate values, write a Java 8 Stream | [`UniqueElementsSum.java`](UniqueElementsSum.java) | Java stream pipeline |
| 52 | Given a list of strings, convert all strings to uppercase and then concatenate them | [`UppercaseAndConcatenate.java`](UppercaseAndConcatenate.java) | Java stream pipeline |
| 53 | Word Occurrence Count | [`WordOccurrenceCount.java`](WordOccurrenceCount.java) | Java stream pipeline |

---

## 1. Commonly Used Stream Methods Part2

**Class:** `CommonlyUsedStreamMethodsPart2`
**Source:** [`CommonlyUsedStreamMethodsPart2.java`](CommonlyUsedStreamMethodsPart2.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
====================================================================================
CONTEXT & SUMMARY: Commonly Used Stream Methods (Part 2)

This video focuses on structural stream truncations, debugging, and terminal
short-circuiting matching predicates using Java 8 Streams [00:00:00].
====================================================================================
------------------------------------------------------------------------------------
1. limit(long maxSize) -> Truncates the stream size to look at a maximum index range [00:00:13].
------------------------------------------------------------------------------------
------------------------------------------------------------------------------------
2. distinct() -> Pulls unique elements by processing equals() comparisons to strip duplicates [00:01:26].
------------------------------------------------------------------------------------
------------------------------------------------------------------------------------
3. skip(long n) -> Discards the first n elements of the stream snapshot pipeline [00:03:04].
------------------------------------------------------------------------------------
------------------------------------------------------------------------------------
4. peek(Consumer) -> Performs a side-effect action without altering data; perfect for debugging [00:04:44].
------------------------------------------------------------------------------------
------------------------------------------------------------------------------------
5. count() -> Terminal action aggregating total structural items currently tracked [00:06:30].
------------------------------------------------------------------------------------
------------------------------------------------------------------------------------
6. allMatch(Predicate) -> Terminal short-circuit evaluating if ALL items fulfill a predicate [00:07:30].
------------------------------------------------------------------------------------
------------------------------------------------------------------------------------
7. anyMatch(Predicate) -> Terminal short-circuit checking if AT LEAST ONE item fulfills a predicate [00:09:49].
------------------------------------------------------------------------------------
------------------------------------------------------------------------------------
8. noneMatch(Predicate) -> Terminal short-circuit validating if ZERO items fit a predicate [00:11:41].
------------------------------------------------------------------------------------
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  ["Emma", "John", "Sophia", "Oliver"]
       |
       v
+----------------------------------------------------------------+
| limit(2)                                                       |
| before: ["Emma", "John", "Sophia", "Oliver"]                 |
| after : [first n values]                                     |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| distinct()                                                     |
| before: [first n values]                                     |
| after : [first occurrence of each value]                     |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| skip(1)                                                        |
| before: [first occurrence of each value]                     |
| after : [values after first n]                               |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| map(String::toUpperCase)                                       |
| before: [values after first n]                               |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| count()                                                        |
| before: [transform(e0), transform(e1), ...]                  |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `CommonlyUsedStreamMethodsPart2.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CommonlyUsedStreamMethodsPart2 {
    public static void main(String[] args) {

        // ====================================================================================
        // CONTEXT & SUMMARY: Commonly Used Stream Methods (Part 2)
        //
        // This video focuses on structural stream truncations, debugging, and terminal
        // short-circuiting matching predicates using Java 8 Streams [00:00:00].
        // ====================================================================================

        List<String> baseNames = Arrays.asList("Emma", "John", "Sophia", "Oliver");

        // ------------------------------------------------------------------------------------
        // 1. limit(long maxSize) -> Truncates the stream size to look at a maximum index range [00:00:13].
        // ------------------------------------------------------------------------------------
        System.out.println("1. limit():");
        List<String> limited = baseNames.stream()
                .limit(2) // Truncates stream length to process only the first 2 names [00:00:45]
                .collect(Collectors.toList());
        System.out.println(limited); // Output: [Emma, John] [00:01:12]


        // ------------------------------------------------------------------------------------
        // 2. distinct() -> Pulls unique elements by processing equals() comparisons to strip duplicates [00:01:26].
        // ------------------------------------------------------------------------------------
        System.out.println("\n2. distinct():");
        List<String> duplicateNames = Arrays.asList("Emma", "John", "Emma", "Sophia"); // [00:01:45]
        List<String> unique = duplicateNames.stream()
                .distinct() // Eliminates duplicate occurrences [00:02:11]
                .collect(Collectors.toList());
        System.out.println(unique); // Output: [Emma, John, Sophia] [00:02:51]


        // ------------------------------------------------------------------------------------
        // 3. skip(long n) -> Discards the first n elements of the stream snapshot pipeline [00:03:04].
        // ------------------------------------------------------------------------------------
        System.out.println("\n3. skip():");
        List<String> skipped = baseNames.stream()
                .skip(1) // Skips past the index-0 item ("Emma") [00:03:29, 00:04:08]
                .collect(Collectors.toList());
        System.out.println(skipped); // Output: [John, Sophia, Oliver] [00:04:33]


        // ------------------------------------------------------------------------------------
        // 4. peek(Consumer) -> Performs a side-effect action without altering data; perfect for debugging [00:04:44].
        // ------------------------------------------------------------------------------------
        System.out.println("\n4. peek() (Logs items as they pass through):");
        List<String> peeked = baseNames.stream()
                .peek(name -> System.out.println("Inspecting payload element: " + name)) // Inspects stream state safely [00:04:55, 00:05:15]
                .map(String::toUpperCase)
                .collect(Collectors.toList());


        // ------------------------------------------------------------------------------------
        // 5. count() -> Terminal action aggregating total structural items currently tracked [00:06:30].
        // ------------------------------------------------------------------------------------
        System.out.println("\n5. count():");
        long structuralCount = baseNames.stream().count(); // Counts active elements [00:06:53]
        System.out.println("Total Element Count = " + structuralCount); // Output: 4 [00:07:20]


        // ------------------------------------------------------------------------------------
        // 6. allMatch(Predicate) -> Terminal short-circuit evaluating if ALL items fulfill a predicate [00:07:30].
        // ------------------------------------------------------------------------------------
        System.out.println("\n6. allMatch():");
        List<String> aNames = Arrays.asList("Amit", "Alice", "Bina"); // [00:08:03, 00:09:20]
        boolean allStartWithA = aNames.stream()
                .allMatch(name -> name.startsWith("A")); // [00:08:53]
        System.out.println("Do all names start with 'A'? " + allStartWithA); // Output: false ("Bina" fails condition) [00:09:33]


        // ------------------------------------------------------------------------------------
        // 7. anyMatch(Predicate) -> Terminal short-circuit checking if AT LEAST ONE item fulfills a predicate [00:09:49].
        // ------------------------------------------------------------------------------------
        System.out.println("\n7. anyMatch():");
        boolean anyStartWithA = aNames.stream()
                .anyMatch(name -> name.startsWith("A")); // Evaluates true if any entry fits criteria [00:10:58]
        System.out.println("Does at least one name start with 'A'? " + anyStartWithA); // Output: true


        // ------------------------------------------------------------------------------------
        // 8. noneMatch(Predicate) -> Terminal short-circuit validating if ZERO items fit a predicate [00:11:41].
        // ------------------------------------------------------------------------------------
        System.out.println("\n8. noneMatch():");
        List<String> randomNames = Arrays.asList("Victor", "Tim", "Pete"); // [00:11:20]
        boolean noneStartWithA = randomNames.stream()
                .noneMatch(name -> name.startsWith("A")); // Evaluates true because no elements match [00:12:19]
        System.out.println("Do zero names start with 'A'? " + noneStartWithA); // Output: true [00:12:53]
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 2. Commonly Used Stream Methods Part3

**Class:** `CommonlyUsedStreamMethodsPart3`
**Source:** [`CommonlyUsedStreamMethodsPart3.java`](CommonlyUsedStreamMethodsPart3.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
====================================================================================
CONTEXT & SUMMARY: Commonly Used Stream Methods (Part 3)

This video completes the "all-in-one" revision roadmap by tracking element searchers,
max/min arithmetic reduction operators, array converters, and infinite stream factories [00:00:13].
====================================================================================
------------------------------------------------------------------------------------
1. findFirst() -> Returns the absolute first element encountered inside the stream [00:00:26].
------------------------------------------------------------------------------------
------------------------------------------------------------------------------------
2. findAny() -> Returns any arbitrary element from the stream; optimized for parallel tasks [00:01:41].
------------------------------------------------------------------------------------
------------------------------------------------------------------------------------
3. max(Comparator) -> Pulls the highest value matching the evaluation of a comparator [00:02:44].
------------------------------------------------------------------------------------
------------------------------------------------------------------------------------
4. min(Comparator) -> Pulls the absolute lowest value matching the comparison indexes [00:04:25].
------------------------------------------------------------------------------------
------------------------------------------------------------------------------------
5. toArray(IntFunction) -> Accumulates stream elements into a traditional primitive/object array [00:05:17].
------------------------------------------------------------------------------------
------------------------------------------------------------------------------------
6. generate(Supplier) -> Factory that generates an infinite stream of stateless values [00:07:20].
------------------------------------------------------------------------------------
------------------------------------------------------------------------------------
7. iterate(T seed, UnaryOperator) -> Generates infinite streams following a strict state pattern [00:09:00].
------------------------------------------------------------------------------------
------------------------------------------------------------------------------------
8. Stream.of(T... values) -> Creates a custom standalone stream from sequential parameters [00:11:14].
------------------------------------------------------------------------------------
------------------------------------------------------------------------------------
9. Stream.concat(Stream, Stream) -> Appends two streams together into a single pipeline [00:12:31].
------------------------------------------------------------------------------------
------------------------------------------------------------------------------------
10. reduce(BinaryOperator) -> Accumulates elements sequentially into a single outcome value [00:13:54].
------------------------------------------------------------------------------------
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "all-in-one"

index : 0 1 2 3 4 5 6 7 8 9
value : a l l - i n - o n e
```

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  ["Harry", "Ron", "Hermione"]
       |
       v
+----------------------------------------------------------------+
| findFirst()                                                    |
| before: ["Harry", "Ron", "Hermione"]                         |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| findAny()                                                      |
| before: [terminal result / side effect]                      |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| toArray(String[]::new)                                         |
| before: [terminal result / side effect]                      |
| after : [materialized result]                                |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| limit(3)                                                       |
| before: [materialized result]                                |
| after : [first n values]                                     |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| forEach(System.out::println)                                   |
| before: [first n values]                                     |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| limit(5)                                                       |
| before: [terminal result / side effect]                      |
| after : [first n values]                                     |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| forEach(System.out::print)                                     |
| before: [first n values]                                     |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| forEach(System.out::print)                                     |
| before: [terminal result / side effect]                      |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `CommonlyUsedStreamMethodsPart3.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class CommonlyUsedStreamMethodsPart3 {
    public static void main(String[] args) {

        // ====================================================================================
        // CONTEXT & SUMMARY: Commonly Used Stream Methods (Part 3)
        //
        // This video completes the "all-in-one" revision roadmap by tracking element searchers,
        // max/min arithmetic reduction operators, array converters, and infinite stream factories [00:00:13].
        // ====================================================================================

        List<String> nameList = Arrays.asList("Harry", "Ron", "Hermione");
        List<Integer> numList = Arrays.asList(1, 2, 3, 4);

        // ------------------------------------------------------------------------------------
        // 1. findFirst() -> Returns the absolute first element encountered inside the stream [00:00:26].
        // ------------------------------------------------------------------------------------
        System.out.println("1. findFirst():");
        String first = nameList.stream().findFirst().get(); // Returns an Optional, extract with .get() [00:00:57, 00:1:33]
        System.out.println("First element: " + first); // Output: Harry


        // ------------------------------------------------------------------------------------
        // 2. findAny() -> Returns any arbitrary element from the stream; optimized for parallel tasks [00:01:41].
        // ------------------------------------------------------------------------------------
        System.out.println("\n2. findAny():");
        String any = nameList.stream().findAny().get(); // [00:02:28]
        System.out.println("Any element: " + any);


        // ------------------------------------------------------------------------------------
        // 3. max(Comparator) -> Pulls the highest value matching the evaluation of a comparator [00:02:44].
        // ------------------------------------------------------------------------------------
        System.out.println("\n3. max():");
        int maxVal = numList.stream().max(Integer::compareTo).get(); // Evaluates against comparison indexes [00:03:33, 00:04:25]
        System.out.println("Maximum value: " + maxVal); // Output: 4


        // ------------------------------------------------------------------------------------
        // 4. min(Comparator) -> Pulls the absolute lowest value matching the comparison indexes [00:04:25].
        // ------------------------------------------------------------------------------------
        System.out.println("\n4. min():");
        int minVal = numList.stream().min(Integer::compareTo).get(); // [00:05:05]
        System.out.println("Minimum value: " + minVal); // Output: 1


        // ------------------------------------------------------------------------------------
        // 5. toArray(IntFunction) -> Accumulates stream elements into a traditional primitive/object array [00:05:17].
        // ------------------------------------------------------------------------------------
        System.out.println("\n5. toArray():");
        String[] namesArray = nameList.stream()
                .toArray(String[]::new); // Uses array constructor method reference [00:06:12]
        System.out.println("Converted Array: " + Arrays.toString(namesArray));


        // ------------------------------------------------------------------------------------
        // 6. generate(Supplier) -> Factory that generates an infinite stream of stateless values [00:07:20].
        // ------------------------------------------------------------------------------------
        System.out.println("\n6. generate() (Limited):");
        Stream.generate(Math::random) // Infinite generator engine [00:08:08]
                .limit(3)             // Binds infinite sequence loop safely to avoid runaway thread crashes [00:08:29, 00:08:54]
                .forEach(System.out::println);


        // ------------------------------------------------------------------------------------
        // 7. iterate(T seed, UnaryOperator) -> Generates infinite streams following a strict state pattern [00:09:00].
        // ------------------------------------------------------------------------------------
        System.out.println("\n7. iterate() (Generates progressive multiples of 7):");
        Stream.iterate(0, n -> n + 7) // Starts at 0, adds 7 sequentially to the previous number state [00:09:54, 00:10:06]
                .limit(5)             // Binds infinite sequence loop safely [00:10:06]
                .forEach(n -> System.out.print(n + " ")); // Output: 0 7 14 21 28 [00:11:14]
        System.out.println();


        // ------------------------------------------------------------------------------------
        // 8. Stream.of(T... values) -> Creates a custom standalone stream from sequential parameters [00:11:14].
        // ------------------------------------------------------------------------------------
        System.out.println("\n8. Stream.of():");
        Stream.of("A", "B", "C").forEach(System.out::print); // Custom value list engine [00:11:53, 00:12:31]
        System.out.println();


        // ------------------------------------------------------------------------------------
        // 9. Stream.concat(Stream, Stream) -> Appends two streams together into a single pipeline [00:12:31].
        // ------------------------------------------------------------------------------------
        System.out.println("\n9. Stream.concat():");
        Stream<String> s1 = Stream.of("Part 1 ");
        Stream<String> s2 = Stream.of("Part 2");
        Stream.concat(s1, s2).forEach(System.out::print); // [00:13:26, 00:13:46]
        System.out.println();


        // ------------------------------------------------------------------------------------
        // 10. reduce(BinaryOperator) -> Accumulates elements sequentially into a single outcome value [00:13:54].
        // ------------------------------------------------------------------------------------
        System.out.println("\n10. reduce():");
        Optional<Integer> sum = numList.stream()
                .reduce((a, b) -> a + b); // Accumulates values using addition rules [00:14:18, 00:14:58]
        System.out.println("Reduced Sum Value = " + sum.get()); // Output: 10 [00:15:14]
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 3. Given a list of Employee objects, calculate the mathematical average age of male and

**Class:** `AverageAgeByGender`
**Source:** [`AverageAgeByGender.java`](AverageAgeByGender.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Mock Employee class setup referenced in the video [00:00:07, 00:01:25]
Setup initial mock employee list dataset matching the video context [00:00:25]
====================================================================================
APPROACH 1: Using Collectors.groupingBy and averagingInt (As shown in the video)

PROBLEM STATEMENT:
Given a list of Employee objects, calculate the mathematical average age of male and
female employees separately using Java 8 Streams [00:00:00, 00:00:07].

STRATEGY:
1. Group the stream dataset by gender using `Collectors.groupingBy(Employee::getGender)` [00:00:33, 00:00:57].
2. Feed the segregated groups into a downstream collector `Collectors.averagingInt(Employee::getAge)`
   to calculate the mathematical average of their ages per gender partition [00:01:03, 00:01:14].
3. This maps a clean key-value tracking layout outputting `Map<String, Double>` [00:01:48].
====================================================================================
Output logs averages: {Female=30.0, Male=35.0} [00:01:41]
====================================================================================
APPROACH 2: Optimized Binary Partitioning using Collectors.partitioningBy

PROBLEM STATEMENT:
Same aggregation goal, but structurally optimized for true/false binary classification workloads.

STRATEGY:
Since Gender in this dataset acts as a direct boolean-like split (e.g., checking `isMale`),
leverage `Collectors.partitioningBy(Predicate, Downstream)`.
Partitioning splits arrays strictly into exactly two index paths (`true` vs `false`), matching
faster lookup performance compared to generic hash-bucket groupings.
====================================================================================
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [e0, e1, e2, e3]
       |
       v
+----------------------------------------------------------------+
| no chain was detected; inspect the source expression above    |
+----------------------------------------------------------------+
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `AverageAgeByGender.java`</summary>

```java
package DSA.Coding.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AverageAgeByGender {

    // Mock Employee class setup referenced in the video [00:00:07, 00:01:25]
    static class Employee {
        private String name;
        private int age;
        private String gender;

        public Employee(String name, int age, String gender) {
            this.name = name;
            this.age = age;
            this.gender = gender;
        }

        public String getName() { return name; }
        public int getAge() { return age; }
        public String getGender() { return gender; }
    }

    public static void main(String[] args) {
        // Setup initial mock employee list dataset matching the video context [00:00:25]
        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(new Employee("Sam", 30, "Male"));
        employeeList.add(new Employee("Adam", 40, "Male"));
        employeeList.add(new Employee("Sophia", 25, "Female"));
        employeeList.add(new Employee("Emma", 35, "Female"));

        // ====================================================================================
        // APPROACH 1: Using Collectors.groupingBy and averagingInt (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Given a list of Employee objects, calculate the mathematical average age of male and
        // female employees separately using Java 8 Streams [00:00:00, 00:00:07].
        //
        // STRATEGY:
        // 1. Group the stream dataset by gender using `Collectors.groupingBy(Employee::getGender)` [00:00:33, 00:00:57].
        // 2. Feed the segregated groups into a downstream collector `Collectors.averagingInt(Employee::getAge)`
        //    to calculate the mathematical average of their ages per gender partition [00:01:03, 00:01:14].
        // 3. This maps a clean key-value tracking layout outputting `Map<String, Double>` [00:01:48].
        // ====================================================================================

        Map<String, Double> approach1Result = employeeList.stream()
                .collect(Collectors.groupingBy(
                        Employee::getGender,                // Groups instances based on Gender string property [00:00:57]
                        Collectors.averagingInt(Employee::getAge) // Computes the average age per segregated bucket [00:01:14]
                ));

        System.out.println("Approach 1 (Video groupingBy + averagingInt Logic):");
        System.out.println(approach1Result);
        // Output logs averages: {Female=30.0, Male=35.0} [00:01:41]


        // ====================================================================================
        // APPROACH 2: Optimized Binary Partitioning using Collectors.partitioningBy
        //
        // PROBLEM STATEMENT:
        // Same aggregation goal, but structurally optimized for true/false binary classification workloads.
        //
        // STRATEGY:
        // Since Gender in this dataset acts as a direct boolean-like split (e.g., checking `isMale`),
        // leverage `Collectors.partitioningBy(Predicate, Downstream)`.
        // Partitioning splits arrays strictly into exactly two index paths (`true` vs `false`), matching
        // faster lookup performance compared to generic hash-bucket groupings.
        // ====================================================================================

        Map<Boolean, Double> approach2Result = employeeList.stream()
                .collect(Collectors.partitioningBy(
                        emp -> "Male".equalsIgnoreCase(emp.getGender()), // Split criteria evaluation predicate
                        Collectors.averagingInt(Employee::getAge)         // Identical downstream calculation mapping
                ));

        System.out.println("\nApproach 2 (Alternative partitioningBy Performance Optimization):");
        System.out.println("Male Average Age (true): " + approach2Result.get(true));
        System.out.println("Female Average Age (false): " + approach2Result.get(false));
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 4. Given a list of Person objects, fetch unique names of people older than 30, sorted

**Class:** `AvoidComplexStreams`
**Source:** [`AvoidComplexStreams.java`](AvoidComplexStreams.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Mock Person class setup referenced in the video [00:00:32]
Setup input mock database with duplicate names over age 30 [00:02:35]
====================================================================================
BAD PRACTICE: Cramming too many tasks in a single stream pipeline (As shown in the video)

PROBLEM STATEMENT:
Given a list of Person objects, fetch unique names of people older than 30, sorted
alphabetically [00:00:15].

DRAWBACKS DISCUSSED:
1. Poor Readability: The code becomes cramped and visually overwhelming [00:02:52].
2. Debugging Nightmare: Hard to figure out which specific operation caused an exception [00:02:52, 00:05:48].
3. Maintenance Cost: Unnecessarily difficult to scale or refactor down the road [00:03:01].
====================================================================================
Output: [Amit, Raj] [00:02:42]
====================================================================================
GOOD PRACTICE: Split the stream pipeline into logical steps (As shown in the video)

STRATEGY:
Break the operation down logically into two focused stages [00:05:33]:
Stage 1: Filter elements by age metrics and project the targeted text properties [00:03:33].
Stage 2: Consume the text payload into a subsequent sub-pipeline to address formatting
         (distinct & sorted constraints) cleanly [00:04:36].
====================================================================================
Step A: Focus purely on retrieval and extraction [00:03:33]
Step B: Focus cleanly on deduplication and ordering modifications [00:04:36, 00:04:58]
Output: [Amit, Raj]
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [e0, e1, e2, e3]
       |
       v
+----------------------------------------------------------------+
| map(Person::getName)                                           |
| before: [e0, e1, e2, e3]                                     |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| distinct()                                                     |
| before: [transform(e0), transform(e1), ...]                  |
| after : [first occurrence of each value]                     |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| sorted()                                                       |
| before: [first occurrence of each value]                     |
| after : [same values in comparator order]                    |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| map(Person::getName)                                           |
| before: [same values in comparator order]                    |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| distinct()                                                     |
| before: [transform(e0), transform(e1), ...]                  |
| after : [first occurrence of each value]                     |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| sorted()                                                       |
| before: [first occurrence of each value]                     |
| after : [same values in comparator order]                    |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `AvoidComplexStreams.java`</summary>

```java
package DSA.Coding.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class AvoidComplexStreams {

    // Mock Person class setup referenced in the video [00:00:32]
    static class Person {
        private String name;
        private int age;

        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public String getName() { return name; }
        public int getAge() { return age; }
    }

    public static void main(String[] args) {
        // Setup input mock database with duplicate names over age 30 [00:02:35]
        List<Person> personList = new ArrayList<>();
        personList.add(new Person("Raj", 35));
        personList.add(new Person("Raj", 40)); // Duplicate name
        personList.add(new Person("Amit", 45));
        personList.add(new Person("Sam", 25)); // Under age 30

        // ====================================================================================
        // BAD PRACTICE: Cramming too many tasks in a single stream pipeline (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Given a list of Person objects, fetch unique names of people older than 30, sorted
        // alphabetically [00:00:15].
        //
        // DRAWBACKS DISCUSSED:
        // 1. Poor Readability: The code becomes cramped and visually overwhelming [00:02:52].
        // 2. Debugging Nightmare: Hard to figure out which specific operation caused an exception [00:02:52, 00:05:48].
        // 3. Maintenance Cost: Unnecessarily difficult to scale or refactor down the road [00:03:01].
        // ====================================================================================

        List<String> badPracticeResult = personList.stream()
                .filter(p -> p.getAge() > 30) // Filtering [00:01:18]
                .map(Person::getName)         // Transforming [00:01:29]
                .distinct()                   // Deduplicating [00:01:40]
                .sorted()                     // Sorting alphabetically [00:01:58]
                .collect(Collectors.toList());

        System.out.println("Approach 1 (Bad Practice - Monolithic Crammed Stream Pipeline):");
        System.out.println(badPracticeResult);
        // Output: [Amit, Raj] [00:02:42]


        // ====================================================================================
        // GOOD PRACTICE: Split the stream pipeline into logical steps (As shown in the video)
        //
        // STRATEGY:
        // Break the operation down logically into two focused stages [00:05:33]:
        // Stage 1: Filter elements by age metrics and project the targeted text properties [00:03:33].
        // Stage 2: Consume the text payload into a subsequent sub-pipeline to address formatting
        //          (distinct & sorted constraints) cleanly [00:04:36].
        // ====================================================================================

        System.out.println("\nApproach 2 (Good Practice - Split Logical Pipelines for Debugging):");

        // Step A: Focus purely on retrieval and extraction [00:03:33]
        List<String> namesOverThirty = personList.stream()
                .filter(p -> p.getAge() > 30)
                .map(Person::getName)
                .collect(Collectors.toList());

        // Step B: Focus cleanly on deduplication and ordering modifications [00:04:36, 00:04:58]
        List<String> goodPracticeResult = namesOverThirty.stream()
                .distinct()
                .sorted()
                .collect(Collectors.toList());

        System.out.println(goodPracticeResult);
        // Output: [Amit, Raj]
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 5. Attempting to reuse a stream throws IllegalStateException (As shown in the video)

**Class:** `AvoidReusingStreams`
**Source:** [`AvoidReusingStreams.java`](AvoidReusingStreams.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Example input list of names matching the video context [00:00:17]
====================================================================================
THE PROBLEM: Attempting to reuse a stream throws IllegalStateException (As shown in the video)

PROBLEM STATEMENT:
Given a list of names, find all names that start with 'A' and also print the count
of names found. Demonstrate why streams cannot be reused after consumption [00:00:17].

CORE CONCEPTS DISCUSSED:
1. Single-use Lifecycle: A Java 8 stream can only be operated upon by a terminal operation
   (e.g., forEach, count, collect) exactly once [00:00:40].
2. Exception Trigger: Attempting to call another terminal function on the same stream instance
   will fail with `IllegalStateException: stream has already been operated upon or closed` [00:00:49, 00:03:02].
====================================================================================
Create initial stream filtered for names starting with "A"
First terminal consumption: Prints matching names
Second terminal consumption: Attempting to get count on the exact same stream [00:02:33]
Triggers: "stream has already been operated upon or closed" [00:03:02]
====================================================================================
APPROACH 1: Re-creating separate streams for each task (As shown in the video)

STRATEGY:
Generate a completely fresh stream pipeline from the underlying list collection source
whenever a new terminal operation needs to execute [00:03:14, 00:03:31].
====================================================================================
Stream A: Focuses exclusively on filtering and printing names
Stream B: A brand new stream instance created from the source to compute the aggregate count [00:03:31]
Output: Count of names found: 2
====================================================================================
APPROACH 2: Single-Pipeline Collection Optimization (Alternative Best Practice)

PROBLEM STATEMENT:
Same requirements, but optimized so you don't have to duplicate filtering rules or
loop over the underlying list items multiple times, which wastes performance on large datasets.

STRATEGY:
Process a single stream to filter entries, and collect matches into an intermediate
sub-list layout. You can then print the sub-list items and query `.size()` directly
from that list, executing the pipeline efficiently.
====================================================================================
Print names from the stored results
Fetch counts directly out of memory sizing variables
Output: Count of names found: 2
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  ["Amit", "Adam", "Sam", "Peter"]
       |
       v
+----------------------------------------------------------------+
| forEach(System.out::println)                                   |
| before: ["Amit", "Adam", "Sam", "Peter"]                     |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| count()                                                        |
| before: [terminal result / side effect]                      |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| forEach(System.out::println)                                   |
| before: [terminal result / side effect]                      |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| count()                                                        |
| before: [terminal result / side effect]                      |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| forEach(System.out::println)                                   |
| before: [terminal result / side effect]                      |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `AvoidReusingStreams.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class AvoidReusingStreams {
    public static void main(String[] args) {
        // Example input list of names matching the video context [00:00:17]
        List<String> names = Arrays.asList("Amit", "Adam", "Sam", "Peter");

        // ====================================================================================
        // THE PROBLEM: Attempting to reuse a stream throws IllegalStateException (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Given a list of names, find all names that start with 'A' and also print the count
        // of names found. Demonstrate why streams cannot be reused after consumption [00:00:17].
        //
        // CORE CONCEPTS DISCUSSED:
        // 1. Single-use Lifecycle: A Java 8 stream can only be operated upon by a terminal operation
        //    (e.g., forEach, count, collect) exactly once [00:00:40].
        // 2. Exception Trigger: Attempting to call another terminal function on the same stream instance
        //    will fail with `IllegalStateException: stream has already been operated upon or closed` [00:00:49, 00:03:02].
        // ====================================================================================

        // Create initial stream filtered for names starting with "A"
        Stream<String> stream1 = names.stream().filter(name -> name.startsWith("A"));

        System.out.println("--- Bad Practice / Reused Stream Test ---");
        // First terminal consumption: Prints matching names
        stream1.forEach(System.out::println); // [00:01:37]

        try {
            // Second terminal consumption: Attempting to get count on the exact same stream [00:02:33]
            long count = stream1.count();
            System.out.println("Count: " + count);
        } catch (IllegalStateException e) {
            // Triggers: "stream has already been operated upon or closed" [00:03:02]
            System.out.println("[Exception Caught Successfully]: " + e.getMessage());
        }


        // ====================================================================================
        // APPROACH 1: Re-creating separate streams for each task (As shown in the video)
        //
        // STRATEGY:
        // Generate a completely fresh stream pipeline from the underlying list collection source
        // whenever a new terminal operation needs to execute [00:03:14, 00:03:31].
        // ====================================================================================

        System.out.println("\n--- Approach 1 (Video Best Practice - Separate Stream Instantiation) ---");

        // Stream A: Focuses exclusively on filtering and printing names
        names.stream()
                .filter(name -> name.startsWith("A"))
                .forEach(System.out::println);

        // Stream B: A brand new stream instance created from the source to compute the aggregate count [00:03:31]
        long countFromFreshStream = names.stream()
                .filter(name -> name.startsWith("A"))
                .count();

        System.out.println("Count of names found: " + countFromFreshStream);
        // Output: Count of names found: 2


        // ====================================================================================
        // APPROACH 2: Single-Pipeline Collection Optimization (Alternative Best Practice)
        //
        // PROBLEM STATEMENT:
        // Same requirements, but optimized so you don't have to duplicate filtering rules or
        // loop over the underlying list items multiple times, which wastes performance on large datasets.
        //
        // STRATEGY:
        // Process a single stream to filter entries, and collect matches into an intermediate
        // sub-list layout. You can then print the sub-list items and query `.size()` directly
        // from that list, executing the pipeline efficiently.
        // ====================================================================================

        System.out.println("\n--- Approach 2 (Alternative Single-Pass Optimization) ---");

        List<String> filteredNamesList = names.stream()
                .filter(name -> name.startsWith("A"))
                .toList(); // Intermediate collection step eliminates double streaming

        // Print names from the stored results
        filteredNamesList.forEach(System.out::println);

        // Fetch counts directly out of memory sizing variables
        System.out.println("Count of names found: " + filteredNamesList.size());
        // Output: Count of names found: 2
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 6. Given a list of integers, calculate the mathematical average of all the numbers [00:00:00].

**Class:** `CalculateAverage`
**Source:** [`CalculateAverage.java`](CalculateAverage.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Example input list of integers from the video [00:00:08]
====================================================================================
APPROACH 1: Using mapToDouble() and average() (As shown in the video)

PROBLEM STATEMENT:
Given a list of integers, calculate the mathematical average of all the numbers [00:00:00].

STRATEGY:
1. Convert the object stream to a primitive `DoubleStream` using `mapToDouble(Integer::doubleValue)` [00:00:22, 00:01:56].
2. Call the primitive terminal method `.average()`, which returns an `OptionalDouble` [00:02:15].
3. Extract the primitive double using `.orElse(0.0)` instead of a raw `.getAsDouble()` to avoid exceptions on empty lists [00:02:25].
====================================================================================
Output: 3.0 [00:02:35]
====================================================================================
APPROACH 2: Alternative using Collectors.averagingDouble() (Single-pipeline Collector)

PROBLEM STATEMENT:
Same as above, but achieved natively using the Collectors utility framework in a clean single-stage collection step.

STRATEGY:
Instead of manually shifting into a primitive stream step, pass `Collectors.averagingDouble(Integer::doubleValue)`
straight inside the `.collect()` method. It automatically aggregates sum and count variables behind the scenes.
====================================================================================
Output: 3.0
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [1, 2, 3, 4, 5]
       |
       v
+----------------------------------------------------------------+
| mapToDouble(Integer::doubleValue)                              |
| before: [1, 2, 3, 4, 5]                                      |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `CalculateAverage.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CalculateAverage {
    public static void main(String[] args) {
        // Example input list of integers from the video [00:00:08]
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);

        // ====================================================================================
        // APPROACH 1: Using mapToDouble() and average() (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Given a list of integers, calculate the mathematical average of all the numbers [00:00:00].
        //
        // STRATEGY:
        // 1. Convert the object stream to a primitive `DoubleStream` using `mapToDouble(Integer::doubleValue)` [00:00:22, 00:01:56].
        // 2. Call the primitive terminal method `.average()`, which returns an `OptionalDouble` [00:02:15].
        // 3. Extract the primitive double using `.orElse(0.0)` instead of a raw `.getAsDouble()` to avoid exceptions on empty lists [00:02:25].
        // ====================================================================================

        double approach1Result = list.stream()
                .mapToDouble(Integer::doubleValue) // Converted to primitive DoubleStream to gain math operations [00:00:34]
                .average()                         // Terminal calculation that aggregates average [00:02:15]
                .orElse(0.0);                      // Safe value extraction standard fallback logic

        System.out.println("Approach 1 (Video mapToDouble Logic):");
        System.out.println("Average = " + approach1Result);
        // Output: 3.0 [00:02:35]


        // ====================================================================================
        // APPROACH 2: Alternative using Collectors.averagingDouble() (Single-pipeline Collector)
        //
        // PROBLEM STATEMENT:
        // Same as above, but achieved natively using the Collectors utility framework in a clean single-stage collection step.
        //
        // STRATEGY:
        // Instead of manually shifting into a primitive stream step, pass `Collectors.averagingDouble(Integer::doubleValue)`
        // straight inside the `.collect()` method. It automatically aggregates sum and count variables behind the scenes.
        // ====================================================================================

        double approach2Result = list.stream()
                .collect(Collectors.averagingDouble(Integer::doubleValue)); // Directly extracts standard wrapper double average

        System.out.println("\nApproach 2 (Alternative averagingDouble Collector):");
        System.out.println("Average = " + approach2Result);
        // Output: 3.0
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 7. Given a list of Person objects, sort them alphabetically by their first name, and if

**Class:** `ChainedComparisonStream`
**Source:** [`ChainedComparisonStream.java`](ChainedComparisonStream.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Mock Person class setup referenced in the video [00:00:13]
Setup mock input list with matching first names but different last names [00:00:47, 00:01:20]
====================================================================================
APPROACH 1: Using Comparator.comparing() and thenComparing() (As shown in the video)

PROBLEM STATEMENT:
Given a list of Person objects, sort them alphabetically by their first name, and if
the first names are identical, resolve the tie by sorting by their last name [00:00:07].

STRATEGY:
1. Stream the person records using `personList.stream()`.
2. Pass a chained comparator pipeline into `.sorted()`:
   - First key level: `Comparator.comparing(Person::getFirstName)` [00:01:42].
   - Tiebreaker chain link: `.thenComparing(Person::getLastName)` [00:01:57].
3. Collect into a final ordered list via `.collect(Collectors.toList())` [00:02:19].
====================================================================================
Expected Output: [Person{Alice Smith}, Person{Bobby Adams}, Person{Bobby Smith}, Person{John Johnson}] [00:02:52]
====================================================================================
APPROACH 2: Reversed Primary Sorting Hierarchy (Alternative Scenario from Video)

PROBLEM STATEMENT:
Sort the records by last name first, then break ties using the first name [00:03:06].

STRATEGY:
Swap the ordering functions inside the comparator chain so that `Person::getLastName`
serves as the primary evaluator and `Person::getFirstName` acts as the tie-breaker [00:03:34].
====================================================================================
Expected Output: [Person{Bobby Adams}, Person{John Johnson}, Person{Alice Smith}, Person{Bobby Smith}] [00:03:15]
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [e0, e1, e2, e3]
       |
       v
+----------------------------------------------------------------+
| no chain was detected; inspect the source expression above    |
+----------------------------------------------------------------+
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `ChainedComparisonStream.java`</summary>

```java
package DSA.Coding.streams;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ChainedComparisonStream {

    // Mock Person class setup referenced in the video [00:00:13]
    static class Person {
        private String firstName;
        private String lastName;

        public Person(String firstName, String lastName) {
            this.firstName = firstName;
            this.lastName = lastName;
        }

        public String getFirstName() { return firstName; }
        public String getLastName() { return lastName; }

        @Override
        public String toString() {
            return "Person{" + firstName + " " + lastName + "}";
        }
    }

    public static void main(String[] args) {
        // Setup mock input list with matching first names but different last names [00:00:47, 00:01:20]
        List<Person> personList = new ArrayList<>();
        personList.add(new Person("John", "Johnson"));
        personList.add(new Person("Bobby", "Smith"));
        personList.add(new Person("Alice", "Smith"));
        personList.add(new Person("Bobby", "Adams"));

        // ====================================================================================
        // APPROACH 1: Using Comparator.comparing() and thenComparing() (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Given a list of Person objects, sort them alphabetically by their first name, and if
        // the first names are identical, resolve the tie by sorting by their last name [00:00:07].
        //
        // STRATEGY:
        // 1. Stream the person records using `personList.stream()`.
        // 2. Pass a chained comparator pipeline into `.sorted()`:
        //    - First key level: `Comparator.comparing(Person::getFirstName)` [00:01:42].
        //    - Tiebreaker chain link: `.thenComparing(Person::getLastName)` [00:01:57].
        // 3. Collect into a final ordered list via `.collect(Collectors.toList())` [00:02:19].
        // ====================================================================================

        List<Person> approach1Result = personList.stream()
                .sorted(Comparator.comparing(Person::getFirstName)  // Primary sort by first name [00:01:42]
                        .thenComparing(Person::getLastName))        // Secondary tie-breaker by last name [00:01:57]
                .collect(Collectors.toList());

        System.out.println("Approach 1 (Primary: First Name -> Secondary: Last Name):");
        System.out.println(approach1Result);
        // Expected Output: [Person{Alice Smith}, Person{Bobby Adams}, Person{Bobby Smith}, Person{John Johnson}] [00:02:52]


        // ====================================================================================
        // APPROACH 2: Reversed Primary Sorting Hierarchy (Alternative Scenario from Video)
        //
        // PROBLEM STATEMENT:
        // Sort the records by last name first, then break ties using the first name [00:03:06].
        //
        // STRATEGY:
        // Swap the ordering functions inside the comparator chain so that `Person::getLastName`
        // serves as the primary evaluator and `Person::getFirstName` acts as the tie-breaker [00:03:34].
        // ====================================================================================

        List<Person> approach2Result = personList.stream()
                .sorted(Comparator.comparing(Person::getLastName)   // Primary sort by last name [00:03:34]
                        .thenComparing(Person::getFirstName))       // Secondary tie-breaker by first name
                .collect(Collectors.toList());

        System.out.println("\nApproach 2 (Primary: Last Name -> Secondary: First Name):");
        System.out.println(approach2Result);
        // Expected Output: [Person{Bobby Adams}, Person{John Johnson}, Person{Alice Smith}, Person{Bobby Smith}] [00:03:15]
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 8. Character Occurrence Count

**Class:** `CharacterOccurrenceCount`
**Source:** [`CharacterOccurrenceCount.java`](CharacterOccurrenceCount.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
APPROACH 1: Using Function.identity() (Standard syntax shown in the video)
APPROACH 2: Using an Explicit Lambda Expression (Alternative equivalent variation)
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [e0, e1, e2, e3]
       |
       v
+----------------------------------------------------------------+
| no chain was detected; inspect the source expression above    |
+----------------------------------------------------------------+
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `CharacterOccurrenceCount.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CharacterOccurrenceCount {
    public static void main(String[] args) {
        String word = "communication"; // Example input word containing repeating characters ('c', 'o', 'm', 'n', 'i')

        // APPROACH 1: Using Function.identity() (Standard syntax shown in the video)
        Map<String, Long> charCountMap1 = Arrays.stream(word.split("")) // Split by empty quotes to isolate characters [00:00:26]
                .collect(Collectors.groupingBy(
                        Function.identity(),  // Key: Evaluates to the character string itself [00:00:59]
                        Collectors.counting()  // Value: Computes the occurrence frequency count [00:01:13]
                ));

        System.out.println("Output using Function.identity():");
        System.out.println(charCountMap1); // Output format: {c=2, o=2, m=2, u=1, n=2, i=2, a=1, t=1} [00:01:51]


        // APPROACH 2: Using an Explicit Lambda Expression (Alternative equivalent variation)
        Map<String, Long> charCountMap2 = Arrays.stream(word.split(""))
                .collect(Collectors.groupingBy(
                        c -> c,               // Key: Simple inline lambda returning the character element exactly [00:02:00]
                        Collectors.counting()  // Value: Computes the occurrence frequency count
                ));

        System.out.println("\nOutput using Lambda Expression:");
        System.out.println(charCountMap2);
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 9. Commonly Used Stream Methods

**Class:** `CommonlyUsedStreamMethods`
**Source:** [`CommonlyUsedStreamMethods.java`](CommonlyUsedStreamMethods.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
====================================================================================
CONTEXT & SUMMARY: Commonly Used Stream Methods (Part 1)

This video functions as an all-in-one comprehensive revision blueprint highlighting the
mechanics and implementations of core intermediate and terminal Java 8 Stream API methods [00:00:13].
====================================================================================
------------------------------------------------------------------------------------
1. stream() -> Converts a traditional Collection into a Stream pipeline sequence [00:00:28].
------------------------------------------------------------------------------------
------------------------------------------------------------------------------------
2. filter(Predicate) -> Evaluates a Boolean state filter on elements [00:01:19].
Example: Extracts only names that start with the character "A" [00:01:32].
------------------------------------------------------------------------------------
------------------------------------------------------------------------------------
3. map(Function) -> Performs a 1-to-1 conversion, transforming elements [00:02:27].
Example: Maps each String to its corresponding integer length property [00:02:52].
------------------------------------------------------------------------------------
------------------------------------------------------------------------------------
4. flatMap(Function) -> Flattens structural multi-layer collections (1-to-many) [00:04:03].
Example: Merges a nested List of Lists down into a uniform top-level stream [00:04:20].
------------------------------------------------------------------------------------
------------------------------------------------------------------------------------
5. forEach(Consumer) -> Terminal loop that performs actions on elements directly [00:07:14].
------------------------------------------------------------------------------------
------------------------------------------------------------------------------------
6. collect(Collector) -> Terminal action aggregating elements into data structures [00:08:23].
------------------------------------------------------------------------------------
------------------------------------------------------------------------------------
7. sorted() -> Re-orders the internal components following natural alphabetical layout [00:09:07].
------------------------------------------------------------------------------------
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  ["Sam", "Amit", "Adam", "Peter"]
       |
       v
+----------------------------------------------------------------+
| forEach(System.out::println)                                   |
| before: ["Sam", "Amit", "Adam", "Peter"]                     |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| map(String::length)                                            |
| before: [terminal result / side effect]                      |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| flatMap(List::stream)                                          |
| before: [transform(e0), transform(e1), ...]                  |
| after : [flattened child values]                             |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| sorted()                                                       |
| before: [flattened child values]                             |
| after : [same values in comparator order]                    |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `CommonlyUsedStreamMethods.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CommonlyUsedStreamMethods {
    public static void main(String[] args) {

        // ====================================================================================
        // CONTEXT & SUMMARY: Commonly Used Stream Methods (Part 1)
        //
        // This video functions as an all-in-one comprehensive revision blueprint highlighting the
        // mechanics and implementations of core intermediate and terminal Java 8 Stream API methods [00:00:13].
        // ====================================================================================

        List<String> names = Arrays.asList("Sam", "Amit", "Adam", "Peter");

        // ------------------------------------------------------------------------------------
        // 1. stream() -> Converts a traditional Collection into a Stream pipeline sequence [00:00:28].
        // ------------------------------------------------------------------------------------
        System.out.println("1. stream():");
        names.stream().forEach(System.out::println);


        // ------------------------------------------------------------------------------------
        // 2. filter(Predicate) -> Evaluates a Boolean state filter on elements [00:01:19].
        // Example: Extracts only names that start with the character "A" [00:01:32].
        // ------------------------------------------------------------------------------------
        System.out.println("\n2. filter():");
        List<String> filtered = names.stream()
                .filter(name -> name.startsWith("A")) // [00:01:58]
                .collect(Collectors.toList());
        System.out.println(filtered); // Output: [Amit, Adam] [00:02:15]


        // ------------------------------------------------------------------------------------
        // 3. map(Function) -> Performs a 1-to-1 conversion, transforming elements [00:02:27].
        // Example: Maps each String to its corresponding integer length property [00:02:52].
        // ------------------------------------------------------------------------------------
        System.out.println("\n3. map():");
        List<Integer> lengths = names.stream()
                .map(String::length) // [00:03:16]
                .collect(Collectors.toList());
        System.out.println(lengths); // Output: [3, 4, 4, 5] [00:03:53]


        // ------------------------------------------------------------------------------------
        // 4. flatMap(Function) -> Flattens structural multi-layer collections (1-to-many) [00:04:03].
        // Example: Merges a nested List of Lists down into a uniform top-level stream [00:04:20].
        // ------------------------------------------------------------------------------------
        System.out.println("\n4. flatMap():");
        List<List<String>> nestedNames = Arrays.asList(
                Arrays.asList("Sam", "Amit", "Adam"),
                Arrays.asList("Mike") // Nested element [00:04:52]
        );
        List<String> flattened = nestedNames.stream()
                .flatMap(List::stream) // Flattens nested arrays into a single sequential list [00:06:22]
                .collect(Collectors.toList());
        System.out.println(flattened); // Output: [Sam, Amit, Adam, Mike] [00:06:48]


        // ------------------------------------------------------------------------------------
        // 5. forEach(Consumer) -> Terminal loop that performs actions on elements directly [00:07:14].
        // ------------------------------------------------------------------------------------
        System.out.println("\n5. forEach():");
        names.stream().forEach(name -> System.out.print(name + " ")); // [00:07:57]
        System.out.println();


        // ------------------------------------------------------------------------------------
        // 6. collect(Collector) -> Terminal action aggregating elements into data structures [00:08:23].
        // ------------------------------------------------------------------------------------
        System.out.println("\n6. collect():");
        List<String> collectedList = names.stream().collect(Collectors.toList()); // [00:08:45]
        System.out.println(collectedList);


        // ------------------------------------------------------------------------------------
        // 7. sorted() -> Re-orders the internal components following natural alphabetical layout [00:09:07].
        // ------------------------------------------------------------------------------------
        System.out.println("\n7. sorted():");
        List<String> sortedNames = names.stream()
                .sorted() // [00:09:40]
                .collect(Collectors.toList());
        System.out.println(sortedNames); // Output: [Adam, Amit, Peter, Sam] [00:11:14]
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 10. Given two already initialized streams, concatenate them into a single comprehensive

**Class:** `ConcatenateTwoStreams`
**Source:** [`ConcatenateTwoStreams.java`](ConcatenateTwoStreams.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Output:
           Dark
           Narcos
           Suits
           Friends

Output:
           Java
           Python
           Go
           Rust

Creating the initial streams using the convenient static factory method Stream.of() [00:00:19, 00:00:28]
====================================================================================
APPROACH 1: Using Stream.concat() (As shown in the video)

PROBLEM STATEMENT:
Given two already initialized streams, concatenate them into a single comprehensive
stream structure using Java 8 Streams [00:00:12].

STRATEGY:
Use the static utility method `Stream.concat(a, b)`. This appends the second stream's
elements directly after the first stream's elements sequentially [00:00:50, 00:01:06].

NOTE: Terminal operations consume the stream, meaning it cannot be reused [00:01:16, 00:01:44].
====================================================================================
====================================================================================
APPROACH 2: Concatenating Multiple (> 2) Streams via Stream.flatMap (Alternative Pattern)

PROBLEM STATEMENT:
How do you cleanly concatenate three or more streams without nesting successive
`Stream.concat(Stream.concat(s1, s2), s3)` method statements together awkwardly?

STRATEGY:
Group all the target streams into an overarching `Stream.of(s1, s2, s3)` pipeline layer,
then apply `.flatMap(java.util.function.Function.identity())` to flatten them cleanly
into a single sequential execution track.
====================================================================================
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  ["Dark", "Narcos"]
       |
       v
+----------------------------------------------------------------+
| forEach(System.out::println)                                   |
| before: ["Dark", "Narcos"]                                   |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| flatMap(stream -> stream)                                      |
| before: [terminal result / side effect]                      |
| after : [flattened child values]                             |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| forEach(System.out::println)                                   |
| before: [flattened child values]                             |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `ConcatenateTwoStreams.java`</summary>

```java
package DSA.Coding.streams;

import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ConcatenateTwoStreams {
    public static void main(String[] args) {
        // Creating the initial streams using the convenient static factory method Stream.of() [00:00:19, 00:00:28]
        Stream<String> stream1 = Stream.of("Dark", "Narcos");
        Stream<String> stream2 = Stream.of("Suits", "Friends");

        // ====================================================================================
        // APPROACH 1: Using Stream.concat() (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Given two already initialized streams, concatenate them into a single comprehensive
        // stream structure using Java 8 Streams [00:00:12].
        //
        // STRATEGY:
        // Use the static utility method `Stream.concat(a, b)`. This appends the second stream's
        // elements directly after the first stream's elements sequentially [00:00:50, 00:01:06].
        //
        // NOTE: Terminal operations consume the stream, meaning it cannot be reused [00:01:16, 00:01:44].
        // ====================================================================================

        Stream<String> concatenatedStream = Stream.concat(stream1, stream2); // Merges pipelines sequentially [00:00:50]

        System.out.println("Approach 1 (Video Stream.concat terminal execution):");
        concatenatedStream.forEach(System.out::println); // Consumes stream via method reference loop [00:01:24]
        /* Output:
           Dark
           Narcos
           Suits
           Friends
        */


        // ====================================================================================
        // APPROACH 2: Concatenating Multiple (> 2) Streams via Stream.flatMap (Alternative Pattern)
        //
        // PROBLEM STATEMENT:
        // How do you cleanly concatenate three or more streams without nesting successive
        // `Stream.concat(Stream.concat(s1, s2), s3)` method statements together awkwardly?
        //
        // STRATEGY:
        // Group all the target streams into an overarching `Stream.of(s1, s2, s3)` pipeline layer,
        // then apply `.flatMap(java.util.function.Function.identity())` to flatten them cleanly
        // into a single sequential execution track.
        // ====================================================================================

        Stream<String> s1 = Stream.of("Java");
        Stream<String> s2 = Stream.of("Python");
        Stream<String> s3 = Stream.of("Go", "Rust");

        System.out.println("\nApproach 2 (Alternative Multiple-Stream FlatMap Flattening):");
        Stream.of(s1, s2, s3)
                .flatMap(stream -> stream) // Equivalent to Function.identity(), flattens all inner streams
                .collect(Collectors.toList())
                .forEach(System.out::println);
        /* Output:
           Java
           Python
           Go
           Rust
        */
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 11. Given an array of integers, return true if all its elements are distinct (unique),

**Class:** `ContainsDistinctValues`
**Source:** [`ContainsDistinctValues.java`](ContainsDistinctValues.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Setup base list from primitives using boxed() [00:00:44]
====================================================================================
APPROACH 1: Map Frequency & Short-circuiting with noneMatch (As shown in the video)

PROBLEM STATEMENT:
Given an array of integers, return true if all its elements are distinct (unique),
and false if any element is repeated [00:00:11].

STRATEGY:
1. Create a character/integer frequency map using groupingBy and counting() [00:01:32].
2. Extract only the counts/frequencies via .values() [00:03:16].
3. Open a stream over the counts and use .noneMatch(count -> count > 1) [00:03:54].
   noneMatch returns true if NO count is greater than 1, proving all elements are unique.
====================================================================================
Output: false (due to duplicate 0) [00:04:46]
====================================================================================
APPROACH 2: Alternative using Count Comparison (More Optimal Stream Pattern)

PROBLEM STATEMENT:
Same as above, but evaluated efficiently without the memory overhead of constructing an intermediate map.

STRATEGY:
1. Find the total count of elements in the stream pipeline.
2. Find the count of elements after passing through a .distinct() filter.
3. Compare both counts. If the original count equals the distinct count, then every element
   is unique (distinct), returning true. Otherwise, duplicates exist, returning false.
====================================================================================
Output: false
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [5, 0, 1, 0, 8]
       |
       v
+----------------------------------------------------------------+
| boxed()                                                        |
| before: [5, 0, 1, 0, 8]                                      |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| noneMatch(count -> count > 1)                                  |
| before: [transform(e0), transform(e1), ...]                  |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| distinct()                                                     |
| before: [terminal result / side effect]                      |
| after : [first occurrence of each value]                     |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| count()                                                        |
| before: [first occurrence of each value]                     |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `ContainsDistinctValues.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ContainsDistinctValues {
    public static void main(String[] args) {
        int[] arr = { 5, 0, 1, 0, 8 }; // Example input array (contains duplicate 0) [00:00:28]

        // Setup base list from primitives using boxed() [00:00:44]
        List<Integer> list = Arrays.stream(arr)
                .boxed()
                .collect(Collectors.toList());

        // ====================================================================================
        // APPROACH 1: Map Frequency & Short-circuiting with noneMatch (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Given an array of integers, return true if all its elements are distinct (unique),
        // and false if any element is repeated [00:00:11].
        //
        // STRATEGY:
        // 1. Create a character/integer frequency map using groupingBy and counting() [00:01:32].
        // 2. Extract only the counts/frequencies via .values() [00:03:16].
        // 3. Open a stream over the counts and use .noneMatch(count -> count > 1) [00:03:54].
        //    noneMatch returns true if NO count is greater than 1, proving all elements are unique.
        // ====================================================================================

        boolean approach1Result = list.stream()
                .collect(Collectors.groupingBy(
                        x -> x, // Map key: element itself [00:01:58]
                        Collectors.counting() // Map value: frequency count [00:02:16]
                ))
                .values() // Extract collection of counts [00:03:16]
                .stream()
                .noneMatch(count -> count > 1); // Check if no frequency exceeds 1 [00:03:54]

        System.out.println("Approach 1 (Video Frequency + noneMatch Logic):");
        System.out.println(approach1Result);
        // Output: false (due to duplicate 0) [00:04:46]


        // ====================================================================================
        // APPROACH 2: Alternative using Count Comparison (More Optimal Stream Pattern)
        //
        // PROBLEM STATEMENT:
        // Same as above, but evaluated efficiently without the memory overhead of constructing an intermediate map.
        //
        // STRATEGY:
        // 1. Find the total count of elements in the stream pipeline.
        // 2. Find the count of elements after passing through a .distinct() filter.
        // 3. Compare both counts. If the original count equals the distinct count, then every element
        //    is unique (distinct), returning true. Otherwise, duplicates exist, returning false.
        // ====================================================================================

        boolean approach2Result = list.stream().distinct().count() == list.size();

        System.out.println("\nApproach 2 (Alternative Count vs Distinct Comparison):");
        System.out.println(approach2Result);
        // Output: false
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 12. Convert a list of Person objects into a Map where the key is the city string,

**Class:** `ConvertListToMap`
**Source:** [`ConvertListToMap.java`](ConvertListToMap.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Output:
           Kolkata -> [Person{name='Sumit', age=28}]
           Pune -> [Person{name='Amit', age=24}, Person{name='Jatin', age=26}, Person{name='Alex', age=30}]
           Bangalore -> [Person{name='Pile', age=25}] [00:04:07]

Mock Person class setup referenced in the video [00:00:35]
Setup input mock list of Person objects from the video trace [00:01:19, 00:04:07]
====================================================================================
APPROACH 1: Using Collectors.groupingBy() (As shown in the video)

PROBLEM STATEMENT:
Convert a list of Person objects into a Map where the key is the city string,
and the value is a list of all Person objects residing in that city [00:00:08, 00:00:14].

STRATEGY:
1. Stream the person collection list [00:01:53].
2. Pass a method reference classifier `Person::getCity` into `Collectors.groupingBy` [00:02:14, 00:02:33].
3. This implicitly forms a `Map<String, List<Person>>` collection mapping layout [00:03:51].
====================================================================================
Print key-value pairs using BiConsumer internal map iteration [00:02:49]
====================================================================================
APPROACH 2: Unique Key Mapping using Collectors.toMap() (Alternative Target Scenario)

PROBLEM STATEMENT:
Convert the list into a unique associative Map layout (e.g., mapping Name to Age) where
each unique key strictly corresponds to a single individual value instead of a List container.

STRATEGY:
Utilize `Collectors.toMap(KeyMapper, ValueMapper)`. If overlapping keys exist, you must provide
a merge function to declare which element overrides the other to prevent IllegalStateException.
====================================================================================
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Setup input mock list of Person objects from the video trace [00:01:19, 00:04:07]
APPROACH 1: Using Collectors.groupingBy() (As shown in the video)

PROBLEM STATEMENT:
Convert a list of Person objects into a Map where the key is the city string,
and the value is a list of all Person objects residing in that city [00:00:08, 00:00:14].
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `ConvertListToMap.java`</summary>

```java
package DSA.Coding.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ConvertListToMap {

    // Mock Person class setup referenced in the video [00:00:35]
    static class Person {
        private String name;
        private String city;
        private int age;

        public Person(String name, String city, int age) {
            this.name = name;
            this.city = city;
            this.age = age;
        }

        public String getName() { return name; }
        public String getCity() { return city; }
        public int getAge() { return age; }

        @Override
        public String toString() {
            return "Person{name='" + name + "', age=" + age + "}";
        }
    }

    public static void main(String[] args) {
        // Setup input mock list of Person objects from the video trace [00:01:19, 00:04:07]
        List<Person> personList = new ArrayList<>();
        personList.add(new Person("Sumit", "Kolkata", 28));
        personList.add(new Person("Amit", "Pune", 24));
        personList.add(new Person("Jatin", "Pune", 26));
        personList.add(new Person("Alex", "Pune", 30));
        personList.add(new Person("Pile", "Bangalore", 25));

        // ====================================================================================
        // APPROACH 1: Using Collectors.groupingBy() (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Convert a list of Person objects into a Map where the key is the city string,
        // and the value is a list of all Person objects residing in that city [00:00:08, 00:00:14].
        //
        // STRATEGY:
        // 1. Stream the person collection list [00:01:53].
        // 2. Pass a method reference classifier `Person::getCity` into `Collectors.groupingBy` [00:02:14, 00:02:33].
        // 3. This implicitly forms a `Map<String, List<Person>>` collection mapping layout [00:03:51].
        // ====================================================================================

        Map<String, List<Person>> approach1Result = personList.stream()
                .collect(Collectors.groupingBy(Person::getCity)); // Groups instances using their city value [00:02:33]

        System.out.println("Approach 1 (Video groupingBy City Logic):");
        // Print key-value pairs using BiConsumer internal map iteration [00:02:49]
        approach1Result.forEach((city, people) -> System.out.println(city + " -> " + people));
        /* Output:
           Kolkata -> [Person{name='Sumit', age=28}]
           Pune -> [Person{name='Amit', age=24}, Person{name='Jatin', age=26}, Person{name='Alex', age=30}]
           Bangalore -> [Person{name='Pile', age=25}] [00:04:07]
        */


        // ====================================================================================
        // APPROACH 2: Unique Key Mapping using Collectors.toMap() (Alternative Target Scenario)
        //
        // PROBLEM STATEMENT:
        // Convert the list into a unique associative Map layout (e.g., mapping Name to Age) where
        // each unique key strictly corresponds to a single individual value instead of a List container.
        //
        // STRATEGY:
        // Utilize `Collectors.toMap(KeyMapper, ValueMapper)`. If overlapping keys exist, you must provide
        // a merge function to declare which element overrides the other to prevent IllegalStateException.
        // ====================================================================================

        Map<String, Integer> approach2Result = personList.stream()
                .collect(Collectors.toMap(
                        Person::getName, // Map Key: Person Name
                        Person::getAge,  // Map Value: Person Age
                        (existing, replacement) -> existing // Merge Function fallback rule for duplicates
                ));

        System.out.println("\nApproach 2 (Alternative toMap Unique KV Projection):");
        approach2Result.forEach((name, age) -> System.out.println(name + " is " + age + " years old"));
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 13. Given a list of strings, write a Java 8 Stream program to transform all string elements

**Class:** `ConvertToUppercase`
**Source:** [`ConvertToUppercase.java`](ConvertToUppercase.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Example input list of string elements from the video [00:00:22]
====================================================================================
APPROACH 1: Using Stream.map() and String::toUpperCase (As shown in the video)

PROBLEM STATEMENT:
Given a list of strings, write a Java 8 Stream program to transform all string elements
to uppercase [00:00:16].

STRATEGY:
Pass the method reference `String::toUpperCase` into the intermediate `.map()` function
to map and process every string element seamlessly [00:00:48, 00:01:05].
====================================================================================
Output: [DARK, NARCOS, SUITS] [00:02:15]
====================================================================================
APPROACH 2: Alternative using Locale-Specific Uppercase Processing (Video Concept)

PROBLEM STATEMENT:
Same as above, but robust for globalization frameworks. Standard formatting can yield
surprising results when applied to certain scripts (like Turkish or Azerbaijani where the
lowercase 'i' converts to a dotted uppercase 'İ' rather than a standard 'I').

STRATEGY:
Leverage the overloaded `.toUpperCase(Locale)` variation inside the map lambda method
to guarantee safe cultural/regional resource string translation standards [00:01:19, 00:01:34].
====================================================================================
Output: [DARK, NARCOS, SUITS]
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  ["dark", "narcos", "suits"]
       |
       v
+----------------------------------------------------------------+
| map(String::toUpperCase)                                       |
| before: ["dark", "narcos", "suits"]                          |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `ConvertToUppercase.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class ConvertToUppercase {
    public static void main(String[] args) {
        // Example input list of string elements from the video [00:00:22]
        List<String> list = Arrays.asList("dark", "narcos", "suits");

        // ====================================================================================
        // APPROACH 1: Using Stream.map() and String::toUpperCase (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Given a list of strings, write a Java 8 Stream program to transform all string elements
        // to uppercase [00:00:16].
        //
        // STRATEGY:
        // Pass the method reference `String::toUpperCase` into the intermediate `.map()` function
        // to map and process every string element seamlessly [00:00:48, 00:01:05].
        // ====================================================================================

        List<String> approach1Result = list.stream()
                .map(String::toUpperCase) // Transforms each item to uppercase using method reference [00:01:05]
                .collect(Collectors.toList());

        System.out.println("Approach 1 (Video String::toUpperCase Logic):");
        System.out.println(approach1Result);
        // Output: [DARK, NARCOS, SUITS] [00:02:15]


        // ====================================================================================
        // APPROACH 2: Alternative using Locale-Specific Uppercase Processing (Video Concept)
        //
        // PROBLEM STATEMENT:
        // Same as above, but robust for globalization frameworks. Standard formatting can yield
        // surprising results when applied to certain scripts (like Turkish or Azerbaijani where the
        // lowercase 'i' converts to a dotted uppercase 'İ' rather than a standard 'I').
        //
        // STRATEGY:
        // Leverage the overloaded `.toUpperCase(Locale)` variation inside the map lambda method
        // to guarantee safe cultural/regional resource string translation standards [00:01:19, 00:01:34].
        // ====================================================================================

        List<String> approach2Result = list.stream()
                .map(str -> str.toUpperCase(Locale.ENGLISH)) // Safe explicitly-defined locale conversion
                .collect(Collectors.toList());

        System.out.println("\nApproach 2 (Alternative Locale-Specific Logic):");
        System.out.println(approach2Result);
        // Output: [DARK, NARCOS, SUITS]
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 14. Given a primitive int array, print all distinct numbers that start with the digit "1"

**Class:** `DistinctNumbersStartingWithOne`
**Source:** [`DistinctNumbersStartingWithOne.java`](DistinctNumbersStartingWithOne.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Setup initial primitive input array matching the video scenario [00:00:14]
====================================================================================
APPROACH 1: Using IntStream, boxed(), and Lambda Comparator (As shown in the video)

PROBLEM STATEMENT:
Given a primitive int array, print all distinct numbers that start with the digit "1"
sorted in descending order [00:00:08].

STRATEGY:
1. Convert the primitive array into an `IntStream` using `Arrays.stream(array)` [00:01:00].
2. Eliminate duplicates using `.distinct()` [00:01:23].
3. Temporarily convert the primitive `int` to a `String` using `String.valueOf(x)` inside
   a `.filter()` operation to safely invoke `.startsWith("1")` [00:02:12, 00:02:28].
4. Box the primitive stream into an object stream using `.boxed()` (`Stream<Integer>`)
   because custom sorting and object collection requires objects rather than primitives [00:03:07, 00:03:40].
5. Sort in reverse descending order using the custom comparison calculation rule `(a, b) -> b - a` [00:03:21].
6. Terminate into a standard generic list using `.collect(Collectors.toList())` [00:03:55].
====================================================================================
Expected Output: [1643, 121, 114, 12, 11] [00:00:23]
====================================================================================
APPROACH 2: Idiomatic Comparator Strategy (Alternative Best Practice)

PROBLEM STATEMENT:
Same as above, but replacing the subtraction lambda `(a, b) -> b - a` with Java's pre-built
`Comparator.reverseOrder()`.

STRATEGY:
Using `b - a` can cause hidden numeric underflow/overflow bugs if numbers are extreme
values near `Integer.MAX_VALUE` or `Integer.MIN_VALUE`. Utilizing `Comparator.reverseOrder()`
completely circumvents integer range overflow risks and scales robustly.
====================================================================================
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [12, 114, 11, 12, 121, 56, 78, 1643, 99, 11]
       |
       v
+----------------------------------------------------------------+
| distinct()                                                     |
| before: [12, 114, 11, 12, 121, 56, 78, 1643, 99, 11]         |
| after : [first occurrence of each value]                     |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| boxed()                                                        |
| before: [first occurrence of each value]                     |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| distinct()                                                     |
| before: [transform(e0), transform(e1), ...]                  |
| after : [first occurrence of each value]                     |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| boxed()                                                        |
| before: [first occurrence of each value]                     |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `DistinctNumbersStartingWithOne.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class DistinctNumbersStartingWithOne {
    public static void main(String[] args) {
        // Setup initial primitive input array matching the video scenario [00:00:14]
        int[] array = {12, 114, 11, 12, 121, 56, 78, 1643, 99, 11};

        // ====================================================================================
        // APPROACH 1: Using IntStream, boxed(), and Lambda Comparator (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Given a primitive int array, print all distinct numbers that start with the digit "1"
        // sorted in descending order [00:00:08].
        //
        // STRATEGY:
        // 1. Convert the primitive array into an `IntStream` using `Arrays.stream(array)` [00:01:00].
        // 2. Eliminate duplicates using `.distinct()` [00:01:23].
        // 3. Temporarily convert the primitive `int` to a `String` using `String.valueOf(x)` inside
        //    a `.filter()` operation to safely invoke `.startsWith("1")` [00:02:12, 00:02:28].
        // 4. Box the primitive stream into an object stream using `.boxed()` (`Stream<Integer>`)
        //    because custom sorting and object collection requires objects rather than primitives [00:03:07, 00:03:40].
        // 5. Sort in reverse descending order using the custom comparison calculation rule `(a, b) -> b - a` [00:03:21].
        // 6. Terminate into a standard generic list using `.collect(Collectors.toList())` [00:03:55].
        // ====================================================================================

        List<Integer> approach1Result = Arrays.stream(array)
                .distinct()                                         // Removes duplicate values [00:01:23]
                .filter(x -> String.valueOf(x).startsWith("1"))      // Filters for numbers starting with "1" [00:02:28]
                .boxed()                                            // Converts IntStream to Stream<Integer> [00:03:40]
                .sorted((a, b) -> b - a)                            // Descending order calculation logic [00:03:21]
                .collect(Collectors.toList());                      // Gathers results [00:03:55]

        System.out.println("Approach 1 (Video IntStream to Boxed Descending Logic):");
        System.out.println(approach1Result);
        // Expected Output: [1643, 121, 114, 12, 11] [00:00:23]


        // ====================================================================================
        // APPROACH 2: Idiomatic Comparator Strategy (Alternative Best Practice)
        //
        // PROBLEM STATEMENT:
        // Same as above, but replacing the subtraction lambda `(a, b) -> b - a` with Java's pre-built
        // `Comparator.reverseOrder()`.
        //
        // STRATEGY:
        // Using `b - a` can cause hidden numeric underflow/overflow bugs if numbers are extreme
        // values near `Integer.MAX_VALUE` or `Integer.MIN_VALUE`. Utilizing `Comparator.reverseOrder()`
        // completely circumvents integer range overflow risks and scales robustly.
        // ====================================================================================

        List<Integer> approach2Result = Arrays.stream(array)
                .distinct()
                .filter(x -> String.valueOf(x).startsWith("1"))
                .boxed()
                .sorted(Comparator.reverseOrder())                  // Idiomatic and overflow-safe descending sorting
                .collect(Collectors.toList());

        System.out.println("\nApproach 2 (Alternative Overflow-Safe Comparator.reverseOrder()):");
        System.out.println(approach2Result);
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 15. Given a list of integers, find and return a list containing only the unique (distinct)

**Class:** `DistinctOddNumbers`
**Source:** [`DistinctOddNumbers.java`](DistinctOddNumbers.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Input list of integers containing duplicates (e.g., 9 appears twice) [00:00:13]
====================================================================================
APPROACH 1: Using .filter(), .distinct(), and Collectors.toList() (As shown in video)

PROBLEM STATEMENT:
Given a list of integers, find and return a list containing only the unique (distinct)
odd numbers [00:00:07].

STRATEGY:
1. Filter elements where `x % 2 != 0` to isolate the odd numbers [00:00:41].
2. Chain the `.distinct()` operation to remove duplicate values like the second '9' [00:01:29].
3. Accumulate the final unique odd elements into a `List` [00:00:53].
====================================================================================
Output: [1, 3, 5, 7, 9] [00:01:21]
====================================================================================
APPROACH 2: Alternative using Collectors.toSet() (More Idiomatic for Uniqueness)

PROBLEM STATEMENT:
Same as above, but optimized by leveraging the structural uniqueness properties of a Set
instead of invoking a separate, stateful `.distinct()` operator step.

STRATEGY:
Filter for odd numbers as usual, but collect directly using `Collectors.toSet()`. A `Set`
inherently enforces uniqueness, automatically handling duplicate elimination during collection.
====================================================================================
Output: [1, 3, 5, 7, 9] (Order depends on the underlying Set implementation)
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [1, 2, 3, 4, 5, 6, 7, 8, 9, 9, 10]
       |
       v
+----------------------------------------------------------------+
| filter(x -> x % 2 != 0)                                        |
| before: [1, 2, 3, 4, 5, 6, 7, 8, 9, 9, 10]                   |
| after : [e_i where predicate(e_i) = true]                    |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| distinct()                                                     |
| before: [e_i where predicate(e_i) = true]                    |
| after : [first occurrence of each value]                     |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| filter(x -> x % 2 != 0)                                        |
| before: [first occurrence of each value]                     |
| after : [e_i where predicate(e_i) = true]                    |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `DistinctOddNumbers.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class DistinctOddNumbers {
    public static void main(String[] args) {
        // Input list of integers containing duplicates (e.g., 9 appears twice) [00:00:13]
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 9, 10);

        // ====================================================================================
        // APPROACH 1: Using .filter(), .distinct(), and Collectors.toList() (As shown in video)
        //
        // PROBLEM STATEMENT:
        // Given a list of integers, find and return a list containing only the unique (distinct)
        // odd numbers [00:00:07].
        //
        // STRATEGY:
        // 1. Filter elements where `x % 2 != 0` to isolate the odd numbers [00:00:41].
        // 2. Chain the `.distinct()` operation to remove duplicate values like the second '9' [00:01:29].
        // 3. Accumulate the final unique odd elements into a `List` [00:00:53].
        // ====================================================================================

        List<Integer> approach1Result = list.stream()
                .filter(x -> x % 2 != 0)  // Isolates odd integers [00:00:41]
                .distinct()              // Truncates repeating duplicates [00:01:29]
                .collect(Collectors.toList());

        System.out.println("Approach 1 (Video Filter + Distinct Logic):");
        System.out.println(approach1Result);
        // Output: [1, 3, 5, 7, 9] [00:01:21]


        // ====================================================================================
        // APPROACH 2: Alternative using Collectors.toSet() (More Idiomatic for Uniqueness)
        //
        // PROBLEM STATEMENT:
        // Same as above, but optimized by leveraging the structural uniqueness properties of a Set
        // instead of invoking a separate, stateful `.distinct()` operator step.
        //
        // STRATEGY:
        // Filter for odd numbers as usual, but collect directly using `Collectors.toSet()`. A `Set`
        // inherently enforces uniqueness, automatically handling duplicate elimination during collection.
        // ====================================================================================

        Set<Integer> approach2Result = list.stream()
                .filter(x -> x % 2 != 0)
                .collect(Collectors.toSet()); // Automatically handles deduplication inside a Set container

        System.out.println("\nApproach 2 (Alternative Collectors.toSet Optimization):");
        System.out.println(approach2Result);
        // Output: [1, 3, 5, 7, 9] (Order depends on the underlying Set implementation)
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 16. Given a list of employee objects containing an email string field, calculate the

**Class:** `EmployeeDomainOccurrence`
**Source:** [`EmployeeDomainOccurrence.java`](EmployeeDomainOccurrence.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Mock Employee class setup referenced in the video [00:01:40]
Setup base target mock database lists from the video example [00:02:25, 00:02:40]
====================================================================================
APPROACH 1: Using Map/Substring and Grouping/Counting (As shown in the video)

PROBLEM STATEMENT:
Given a list of employee objects containing an email string field, calculate the
frequency occurrence of each distinct domain string (e.g., "@gmail.com", "@yahoo.com") [00:00:07].

STRATEGY:
1. Map over the employee stream and isolate the email field [00:04:13].
2. Extract the suffix using `substring(email.indexOf("@"))` [00:04:26, 00:04:37].
3. Apply `Collectors.groupingBy` with `Function.identity()` and `Collectors.counting()` [00:05:06, 00:05:24, 00:06:12].
====================================================================================
Grabs everything starting exactly from the index location of '@' [00:04:37]
Output: {@gmail.com=2, @yahoo.com=1} [00:05:58]
====================================================================================
APPROACH 2: Clean Clean-Cut Domain Extraction (Without the '@' Symbol Variant)

PROBLEM STATEMENT:
Same as above, but isolating strictly the clear host domain names (e.g., "gmail.com")
without including the prefix delimiter character '@'.

STRATEGY:
Instead of truncating straight at the index position of '@', use `email.indexOf("@") + 1`.
This splits the domain correctly, providing a more standard text output for grouping analytics.
====================================================================================
Output: {gmail.com=2, yahoo.com=1}
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "@gmail.com"

index : 0 1 2 3 4 5 6 7 8 9
value : @ g m a i l . c o m
```

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [e0, e1, e2, e3]
       |
       v
+----------------------------------------------------------------+
| no chain was detected; inspect the source expression above    |
+----------------------------------------------------------------+
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `EmployeeDomainOccurrence.java`</summary>

```java
package DSA.Coding.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EmployeeDomainOccurrence {

    // Mock Employee class setup referenced in the video [00:01:40]
    static class Employee {
        private String name;
        private String email;

        public Employee(String name, String email) {
            this.name = name;
            this.email = email;
        }

        public String getName() { return name; }
        public String getEmail() { return email; }
    }

    public static void main(String[] args) {
        // Setup base target mock database lists from the video example [00:02:25, 00:02:40]
        List<Employee> empList = new ArrayList<>();
        empList.add(new Employee("Sam", "sam@gmail.com"));
        empList.add(new Employee("Adam", "adam@gmail.com"));
        empList.add(new Employee("Peter", "peter@yahoo.com"));

        // ====================================================================================
        // APPROACH 1: Using Map/Substring and Grouping/Counting (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Given a list of employee objects containing an email string field, calculate the
        // frequency occurrence of each distinct domain string (e.g., "@gmail.com", "@yahoo.com") [00:00:07].
        //
        // STRATEGY:
        // 1. Map over the employee stream and isolate the email field [00:04:13].
        // 2. Extract the suffix using `substring(email.indexOf("@"))` [00:04:26, 00:04:37].
        // 3. Apply `Collectors.groupingBy` with `Function.identity()` and `Collectors.counting()` [00:05:06, 00:05:24, 00:06:12].
        // ====================================================================================

        Map<String, Long> approach1Result = empList.stream()
                .map(emp -> {
                    String email = emp.getEmail();
                    // Grabs everything starting exactly from the index location of '@' [00:04:37]
                    return email.substring(email.indexOf("@"));
                })
                .collect(Collectors.groupingBy(
                        java.util.function.Function.identity(), // Groups by the extracted domain string [00:05:24]
                        Collectors.counting()                  // Counts occurrences per domain bucket [00:06:12]
                ));

        System.out.println("Approach 1 (Video Substring + Grouping Logic):");
        System.out.println(approach1Result);
        // Output: {@gmail.com=2, @yahoo.com=1} [00:05:58]


        // ====================================================================================
        // APPROACH 2: Clean Clean-Cut Domain Extraction (Without the '@' Symbol Variant)
        //
        // PROBLEM STATEMENT:
        // Same as above, but isolating strictly the clear host domain names (e.g., "gmail.com")
        // without including the prefix delimiter character '@'.
        //
        // STRATEGY:
        // Instead of truncating straight at the index position of '@', use `email.indexOf("@") + 1`.
        // This splits the domain correctly, providing a more standard text output for grouping analytics.
        // ====================================================================================

        Map<String, Long> approach2Result = empList.stream()
                .map(emp -> {
                    String email = emp.getEmail();
                    int atIndex = email.indexOf("@");
                    return atIndex != -1 ? email.substring(atIndex + 1) : "unknown"; // Skips over the '@' symbol safely
                })
                .collect(Collectors.groupingBy(
                        java.util.function.Function.identity(),
                        Collectors.counting()
                ));

        System.out.println("\nApproach 2 (Alternative Pure Domain Name Extraction):");
        System.out.println(approach2Result);
        // Output: {gmail.com=2, yahoo.com=1}
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 17. Given a list of strings, extract only the valid integers and return them as a list of Integers [00:00:08].

**Class:** `ExtractIntegersFromStrings`
**Source:** [`ExtractIntegersFromStrings.java`](ExtractIntegersFromStrings.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
====================================================================================
APPROACH 1: Using Regex Matching (As shown in the video)

PROBLEM STATEMENT:
Given a list of strings, extract only the valid integers and return them as a list of Integers [00:00:08].

STRATEGY:
Filter out strings that do not match a fully numeric regex sequence ("\\d+").
Once filtered, map the valid numeric strings using Integer::valueOf into Integer objects [00:01:15, 00:01:37].
====================================================================================
Regex matches a sequence of one or more digits [00:01:15]
Parses the filtered string token to an Integer object [00:01:37]
Output: [1, 2, 3, 4, 5, 6] [00:00:25]
====================================================================================
APPROACH 2: Alternative using Exception-Safe Parsing Try-Catch

PROBLEM STATEMENT:
Same as above, but robust against edge cases where strings might contain large numbers
exceeding integer limits or custom formats where regex might pass but parsing fails.

STRATEGY:
Instead of matching strings upfront via regex, we map them directly inside a flatMap pipeline.
We attempt Integer.parseInt inside a helper method. If it succeeds, it yields a single-element stream.
If it throws a NumberFormatException, it catches it gracefully and yields an empty stream, ignoring the value.
====================================================================================
Output: [1, 2, 3, 4, 5, 6]
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "\\d+"

index : 0 1 2 3
value : \ \ d +
```

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  ["1", "2", "3", "apple", "4", "5", "banana", "6"]
       |
       v
+----------------------------------------------------------------+
| map(Integer::valueOf)                                          |
| before: ["1", "2", "3", "apple", "4", "5", "banana", "6"]    |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `ExtractIntegersFromStrings.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ExtractIntegersFromStrings {
    public static void main(String[] args) {
        List<String> inputList = Arrays.asList("1", "2", "3", "apple", "4", "5", "banana", "6");

        // ====================================================================================
        // APPROACH 1: Using Regex Matching (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Given a list of strings, extract only the valid integers and return them as a list of Integers [00:00:08].
        //
        // STRATEGY:
        // Filter out strings that do not match a fully numeric regex sequence ("\\d+").
        // Once filtered, map the valid numeric strings using Integer::valueOf into Integer objects [00:01:15, 00:01:37].
        // ====================================================================================

        List<Integer> approach1Result = inputList.stream()
                // Regex matches a sequence of one or more digits [00:01:15]
                .filter(str -> str.matches("\\d+"))
                // Parses the filtered string token to an Integer object [00:01:37]
                .map(Integer::valueOf)
                .collect(Collectors.toList());

        System.out.println("Approach 1 (Video Regex Logic):");
        System.out.println(approach1Result);
        // Output: [1, 2, 3, 4, 5, 6] [00:00:25]


        // ====================================================================================
        // APPROACH 2: Alternative using Exception-Safe Parsing Try-Catch
        //
        // PROBLEM STATEMENT:
        // Same as above, but robust against edge cases where strings might contain large numbers
        // exceeding integer limits or custom formats where regex might pass but parsing fails.
        //
        // STRATEGY:
        // Instead of matching strings upfront via regex, we map them directly inside a flatMap pipeline.
        // We attempt Integer.parseInt inside a helper method. If it succeeds, it yields a single-element stream.
        // If it throws a NumberFormatException, it catches it gracefully and yields an empty stream, ignoring the value.
        // ====================================================================================

        List<Integer> approach2Result = inputList.stream()
                .flatMap(str -> {
                    try {
                        return java.util.stream.Stream.of(Integer.parseInt(str));
                    } catch (NumberFormatException e) {
                        return java.util.stream.Stream.empty(); // Safely drops non-integer strings
                    }
                })
                .collect(Collectors.toList());

        System.out.println("\nApproach 2 (Alternative Exception-Safe Logic):");
        System.out.println(approach2Result);
        // Output: [1, 2, 3, 4, 5, 6]
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 18. Generate the first 10 numbers of the Fibonacci Sequence using Java 8 Streams [00:00:00].

**Class:** `FibonacciSequence`
**Source:** [`FibonacciSequence.java`](FibonacciSequence.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
====================================================================================
APPROACH 1: Using Stream.iterate() with a 2-element array state (As shown in the video)

PROBLEM STATEMENT:
Generate the first 10 numbers of the Fibonacci Sequence using Java 8 Streams [00:00:00].

STRATEGY:
1. Initialize an infinite stream of pairs using an integer array `new int[]{0, 1}`
   representing the current two numbers [00:04:12].
2. Compute the next state pair iteratively: `t -> new int[]{t[1], t[0] + t[1]}` [00:04:41].
3. Bound the infinite pipeline sequence using `.limit(10)` [00:04:59].
4. Transform the array stream to numbers using `.map(t -> t[0])` to extract the index-0
   Fibonacci element from each state snapshot [00:05:18, 00:05:57].
====================================================================================
Output: [0, 1, 1, 2, 3, 5, 8, 13, 21, 34] [00:06:27]
====================================================================================
APPROACH 2: Clean Alternative using custom record/state for Readability

PROBLEM STATEMENT:
Same as above, but avoiding magic array index pointers (`t[0]` and `t[1]`) by substituting
them with a readable state record to represent the sequence tracking snapshot logic cleanly.

STRATEGY:
Iterate over a local immutable record structure storing explicit `current` and `next` named
variables, enhancing long-term code maintainability.
====================================================================================
Output: [0, 1, 1, 2, 3, 5, 8, 13, 21, 34]
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [e0, e1, e2, e3]
       |
       v
+----------------------------------------------------------------+
| limit(10)                                                      |
| before: [e0, e1, e2, e3]                                     |
| after : [first n values]                                     |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| map(t -> t[0])                                                 |
| before: [first n values]                                     |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| limit(10)                                                      |
| before: [transform(e0), transform(e1), ...]                  |
| after : [first n values]                                     |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| map(f -> f.current)                                            |
| before: [first n values]                                     |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `FibonacciSequence.java`</summary>

```java
package DSA.Coding.streams;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FibonacciSequence {
    public static void main(String[] args) {

        // ====================================================================================
        // APPROACH 1: Using Stream.iterate() with a 2-element array state (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Generate the first 10 numbers of the Fibonacci Sequence using Java 8 Streams [00:00:00].
        //
        // STRATEGY:
        // 1. Initialize an infinite stream of pairs using an integer array `new int[]{0, 1}`
        //    representing the current two numbers [00:04:12].
        // 2. Compute the next state pair iteratively: `t -> new int[]{t[1], t[0] + t[1]}` [00:04:41].
        // 3. Bound the infinite pipeline sequence using `.limit(10)` [00:04:59].
        // 4. Transform the array stream to numbers using `.map(t -> t[0])` to extract the index-0
        //    Fibonacci element from each state snapshot [00:05:18, 00:05:57].
        // ====================================================================================

        List<Integer> approach1Result = Stream.iterate(new int[]{0, 1}, t -> new int[]{t[1], t[0] + t[1]}) // Infinite stream of pairs [00:04:12]
                .limit(10)          // Caps stream loop safely at 10 items to prevent memory runaway [00:04:59]
                .map(t -> t[0])     // Extracting the actual computed Fibonacci value out of the pair state [00:05:57]
                .collect(Collectors.toList());

        System.out.println("Approach 1 (Video Stream.iterate Pair State Logic):");
        System.out.println(approach1Result);
        // Output: [0, 1, 1, 2, 3, 5, 8, 13, 21, 34] [00:06:27]


        // ====================================================================================
        // APPROACH 2: Clean Alternative using custom record/state for Readability
        //
        // PROBLEM STATEMENT:
        // Same as above, but avoiding magic array index pointers (`t[0]` and `t[1]`) by substituting
        // them with a readable state record to represent the sequence tracking snapshot logic cleanly.
        //
        // STRATEGY:
        // Iterate over a local immutable record structure storing explicit `current` and `next` named
        // variables, enhancing long-term code maintainability.
        // ====================================================================================

        class FibState {
            final int current;
            final int next;
            FibState(int current, int next) {
                this.current = current;
                this.next = next;
            }
        }

        List<Integer> approach2Result = Stream.iterate(new FibState(0, 1), f -> new FibState(f.next, f.current + f.next))
                .limit(10)
                .map(f -> f.current)
                .collect(Collectors.toList());

        System.out.println("\nApproach 2 (Alternative Explicit Named State Object):");
        System.out.println(approach2Result);
        // Output: [0, 1, 1, 2, 3, 5, 8, 13, 21, 34]
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 19. Filter out employees whose salary is strictly greater than 20,000, increment their

**Class:** `FilterAndModifySalary`
**Source:** [`FilterAndModifySalary.java`](FilterAndModifySalary.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Mock Employee class setup referenced in the video [00:00:21]
Setup initial mock input data mentioned in the video examples [00:00:40]
====================================================================================
APPROACH 1: Using Stream.filter() and Stream.peek() (As shown in the video)

PROBLEM STATEMENT:
Filter out employees whose salary is strictly greater than 20,000, increment their
salary by 1,000, and print the resulting collection [00:00:07, 00:00:53].

STRATEGY:
1. Filter elements by salary using `.filter(e -> e.getSalary() > 20000)` [00:01:07].
2. Perform mutating side-effects on the filtered object pipeline inside an intermediate
   `.peek()` operation by calling `e.setSalary(...)` [00:01:37, 00:01:48].
3. Collect the resulting mutated stream values using `.collect(Collectors.toList())` [00:02:23].

CRITICAL WARNING:
As discussed in the video, `peek()` is an intermediate operation and is lazily evaluated [00:02:13].
It requires a terminal operation (like `collect`) to trigger execution [00:02:23]. Modifying
state inside `peek()` directly mutates the source elements in the shared list reference!
====================================================================================
Output: [Employee{name='Anil', salary=46000.0}, Employee{name='Punit', salary=61000.0}] [00:02:55]
====================================================================================
APPROACH 2: Safe Non-Mutating Stream Transformation (Alternative Best Practice)

PROBLEM STATEMENT:
Same business filtering and transformation logic, but following strict functional
programming principles where the source database items remain entirely untouched.

STRATEGY:
Instead of executing modifying mutations inside `peek()`, map filtered matching targets
into completely new instantiated `Empl` object records. This shields the original collection
records from unexpected reference alterations downstream.
====================================================================================
Resetting original pristine list database references for isolated comparison
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [e0, e1, e2, e3]
       |
       v
+----------------------------------------------------------------+
| no chain was detected; inspect the source expression above    |
+----------------------------------------------------------------+
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `FilterAndModifySalary.java`</summary>

```java
package DSA.Coding.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class FilterAndModifySalary {

    // Mock Employee class setup referenced in the video [00:00:21]
    static class Empl {
        private String name;
        private double salary;

        public Empl(String name, double salary) {
            this.name = name;
            this.salary = salary;
        }

        public String getName() { return name; }
        public double getSalary() { return salary; }
        public void setSalary(double salary) { this.salary = salary; } // [00:01:48]

        @Override
        public String toString() {
            return "Employee{name='" + name + "', salary=" + salary + "}";
        }
    }

    public static void main(String[] args) {
        // Setup initial mock input data mentioned in the video examples [00:00:40]
        List<Empl> empList = new ArrayList<>();
        empList.add(new Empl("Anil", 45000.0));
        empList.add(new Empl("Sunil", 10000.0)); // Under 20,000 threshold
        empList.add(new Empl("Punit", 60000.0));

        // ====================================================================================
        // APPROACH 1: Using Stream.filter() and Stream.peek() (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Filter out employees whose salary is strictly greater than 20,000, increment their
        // salary by 1,000, and print the resulting collection [00:00:07, 00:00:53].
        //
        // STRATEGY:
        // 1. Filter elements by salary using `.filter(e -> e.getSalary() > 20000)` [00:01:07].
        // 2. Perform mutating side-effects on the filtered object pipeline inside an intermediate
        //    `.peek()` operation by calling `e.setSalary(...)` [00:01:37, 00:01:48].
        // 3. Collect the resulting mutated stream values using `.collect(Collectors.toList())` [00:02:23].
        //
        // CRITICAL WARNING:
        // As discussed in the video, `peek()` is an intermediate operation and is lazily evaluated [00:02:13].
        // It requires a terminal operation (like `collect`) to trigger execution [00:02:23]. Modifying
        // state inside `peek()` directly mutates the source elements in the shared list reference!
        // ====================================================================================

        List<Empl> approach1Result = empList.stream()
                .filter(e -> e.getSalary() > 20000) // Filter threshold criteria [00:01:07]
                .peek(e -> e.setSalary(e.getSalary() + 1000)) // Mutates salary directly via Consumer [00:01:48]
                .collect(Collectors.toList()); // Terminal trigger execution [00:02:23]

        System.out.println("Approach 1 (Video filter() + peek() Mutating Logic):");
        System.out.println(approach1Result);
        // Output: [Employee{name='Anil', salary=46000.0}, Employee{name='Punit', salary=61000.0}] [00:02:55]


        // ====================================================================================
        // APPROACH 2: Safe Non-Mutating Stream Transformation (Alternative Best Practice)
        //
        // PROBLEM STATEMENT:
        // Same business filtering and transformation logic, but following strict functional
        // programming principles where the source database items remain entirely untouched.
        //
        // STRATEGY:
        // Instead of executing modifying mutations inside `peek()`, map filtered matching targets
        // into completely new instantiated `Empl` object records. This shields the original collection
        // records from unexpected reference alterations downstream.
        // ====================================================================================

        // Resetting original pristine list database references for isolated comparison
        List<Empl> freshEmpList = List.of(
                new Empl("Anil", 45000.0),
                new Empl("Sunil", 10000.0),
                new Empl("Punit", 60000.0)
        );

        List<Empl> approach2Result = freshEmpList.stream()
                .filter(e -> e.getSalary() > 20000)
                .map(e -> new Empl(e.getName(), e.getSalary() + 1000)) // Safe non-mutating deep clone
                .collect(Collectors.toList());

        System.out.println("\nApproach 2 (Alternative Safe Non-Mutating Mapped Implementation):");
        System.out.println("Transformed Result: " + approach2Result);
        System.out.println("Original Source Record 1 Salary Check: " + freshEmpList.get(0).getSalary()); // Stays 45000.0
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 20. Filter Words By Vowel Count

**Class:** `FilterWordsByVowelCount`
**Source:** [`FilterWordsByVowelCount.java`](FilterWordsByVowelCount.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Single pipeline approach collecting to a List as demonstrated across the playlist
Regex breakdown [00:00:56]:
[^aeiouAEIOU] matches any character that is NOT a vowel (case-insensitive).
replaceAll replaces those non-vowel characters with an empty string "".
If "streams" -> "ea" -> length is 2 [00:01:27]
Output: [streams, API, Java] (Each contains exactly 2 vowels) [00:00:22]
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "streams"

index : 0 1 2 3 4 5 6
value : s t r e a m s
```

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [e0, e1, e2, e3]
       |
       v
+----------------------------------------------------------------+
| no chain was detected; inspect the source expression above    |
+----------------------------------------------------------------+
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `FilterWordsByVowelCount.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterWordsByVowelCount {
    public static void main(String[] args) {
        String sentence = "I am learning streams API in Java"; // Example sentence
        int targetVowelCount = 2; // Target number of vowels [00:00:15]

        // Single pipeline approach collecting to a List as demonstrated across the playlist
        List<String> result = Arrays.stream(sentence.split(" "))
                .filter(word -> {
                    // Regex breakdown [00:00:56]:
                    // [^aeiouAEIOU] matches any character that is NOT a vowel (case-insensitive).
                    // replaceAll replaces those non-vowel characters with an empty string "".
                    String vowelsOnly = word.replaceAll("[^aeiouAEIOU]", "");

                    // If "streams" -> "ea" -> length is 2 [00:01:27]
                    return vowelsOnly.length() == targetVowelCount;
                })
                .collect(Collectors.toList());

        // Output: [streams, API, Java] (Each contains exactly 2 vowels) [00:00:22]
        System.out.println("Words with exactly " + targetVowelCount + " vowels: " + result);
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 21. Given a list of strings, write a Java 8 Stream program to find and filter out only the

**Class:** `FindStringsContainingOnlyDigits`
**Source:** [`FindStringsContainingOnlyDigits.java`](FindStringsContainingOnlyDigits.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Example input list containing mixed string types from the video [00:00:16]
====================================================================================
APPROACH 1: Using String.matches() with character class regex (As shown in the video)

PROBLEM STATEMENT:
Given a list of strings, write a Java 8 Stream program to find and filter out only the
strings that contain strictly numeric digits [00:00:06].

STRATEGY:
Filter the stream by checking if each string matches the regular expression `^[0-9]+$`.
The `+` quantifier handles matching scenarios with one or more continuous digits [00:01:11, 00:01:20].
====================================================================================
Output: [123, 45] [00:00:23]
====================================================================================
APPROACH 2: Using the `\\d` Regex Digit Shortcut (Mentioned as variant in the video)

PROBLEM STATEMENT:
Same as above, but substituting the explicit `[0-9]` character class for the native shortcut token syntax.

STRATEGY:
Use `str.matches("\\d+")` inside the filter. In Java regular expressions, `\\d` represents
a digit character shortcut, acting as a cleaner programmatic variation [00:01:58].
====================================================================================
Output: [123, 45]
====================================================================================
APPROACH 3: Character Code Point All-Match Rule (Robust External Alternative)

PROBLEM STATEMENT:
Same as above, but achieved natively without compiling a regex matching system for performance metrics.

STRATEGY:
For each string element, verify its emptiness, open up an underlying primitive `.chars()`
int stream of its code points, and apply `.allMatch(Character::isDigit)`.
====================================================================================
Output: [123, 45]
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  ["123", "abc", "45", "a1b2"]
       |
       v
+----------------------------------------------------------------+
| allMatch(Character::isDigit)                                   |
| before: ["123", "abc", "45", "a1b2"]                         |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `FindStringsContainingOnlyDigits.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FindStringsContainingOnlyDigits {
    public static void main(String[] args) {
        // Example input list containing mixed string types from the video [00:00:16]
        List<String> list = Arrays.asList("123", "abc", "45", "a1b2");

        // ====================================================================================
        // APPROACH 1: Using String.matches() with character class regex (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Given a list of strings, write a Java 8 Stream program to find and filter out only the
        // strings that contain strictly numeric digits [00:00:06].
        //
        // STRATEGY:
        // Filter the stream by checking if each string matches the regular expression `^[0-9]+$`.
        // The `+` quantifier handles matching scenarios with one or more continuous digits [00:01:11, 00:01:20].
        // ====================================================================================

        List<String> approach1Result = list.stream()
                .filter(str -> str.matches("[0-9]+")) // Keeps strings matching only numeric classes [00:01:11]
                .collect(Collectors.toList());

        System.out.println("Approach 1 (Video Character Class Regex Logic):");
        System.out.println(approach1Result);
        // Output: [123, 45] [00:00:23]


        // ====================================================================================
        // APPROACH 2: Using the `\\d` Regex Digit Shortcut (Mentioned as variant in the video)
        //
        // PROBLEM STATEMENT:
        // Same as above, but substituting the explicit `[0-9]` character class for the native shortcut token syntax.
        //
        // STRATEGY:
        // Use `str.matches("\\d+")` inside the filter. In Java regular expressions, `\\d` represents
        // a digit character shortcut, acting as a cleaner programmatic variation [00:01:58].
        // ====================================================================================

        List<String> approach2Result = list.stream()
                .filter(str -> str.matches("\\d+")) // Short-hand regex matching digits [00:01:58]
                .collect(Collectors.toList());

        System.out.println("\nApproach 2 (Alternative Digit Token Shortcut):");
        System.out.println(approach2Result);
        // Output: [123, 45]


        // ====================================================================================
        // APPROACH 3: Character Code Point All-Match Rule (Robust External Alternative)
        //
        // PROBLEM STATEMENT:
        // Same as above, but achieved natively without compiling a regex matching system for performance metrics.
        //
        // STRATEGY:
        // For each string element, verify its emptiness, open up an underlying primitive `.chars()`
        // int stream of its code points, and apply `.allMatch(Character::isDigit)`.
        // ====================================================================================

        List<String> approach3Result = list.stream()
                .filter(str -> !str.isEmpty() && str.chars().allMatch(Character::isDigit)) // Custom structural validation
                .collect(Collectors.toList());

        System.out.println("\nApproach 3 (Alternative Code Point Check - Non-Regex):");
        System.out.println(approach3Result);
        // Output: [123, 45]
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 22. Given a string, find the first non-repeated character using a single stream pipeline [00:00:06].

**Class:** `FirstNonRepeatedCharacter`
**Source:** [`FirstNonRepeatedCharacter.java`](FirstNonRepeatedCharacter.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
====================================================================================
APPROACH 1: Using indexOf() and lastIndexOf() matching

PROBLEM STATEMENT:
Given a string, find the first non-repeated character using a single stream pipeline [00:00:06].

STRATEGY:
For a unique character, its first occurrence index and last occurrence index in the string
will be identical (e.g., for 'h', both indices are 0). For a repeated character like 'l',
its first occurrence is at index 2 and its last occurrence is at index 9 [00:01:14, 00:03:22].
====================================================================================
====================================================================================
APPROACH 2: Using LinkedHashMap Frequency Count Collection

PROBLEM STATEMENT:
Given a string, find the first non-repeated character by explicitly tracking character
frequencies while preserving the original string insertion order [00:03:32].

STRATEGY:
Group characters using a LinkedHashMap to preserve the structural arrangement order [00:05:49].
Then, stream the entry map rows, filter for a value count of 1, and grab the first key [00:06:43, 00:07:35].
====================================================================================
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [e0, e1, e2, e3]
       |
       v
+----------------------------------------------------------------+
| findFirst()                                                    |
| before: [e0, e1, e2, e3]                                     |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| map(Map.Entry::getKey)                                         |
| before: [terminal result / side effect]                      |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| findFirst()                                                    |
| before: [transform(e0), transform(e1), ...]                  |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `FirstNonRepeatedCharacter.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class FirstNonRepeatedCharacter {
    public static void main(String[] args) {
        String input = "hello world"; // Example input string [00:00:16]

        // ====================================================================================
        // APPROACH 1: Using indexOf() and lastIndexOf() matching
        //
        // PROBLEM STATEMENT:
        // Given a string, find the first non-repeated character using a single stream pipeline [00:00:06].
        //
        // STRATEGY:
        // For a unique character, its first occurrence index and last occurrence index in the string
        // will be identical (e.g., for 'h', both indices are 0). For a repeated character like 'l',
        // its first occurrence is at index 2 and its last occurrence is at index 9 [00:01:14, 00:03:22].
        // ====================================================================================

        String result1 = Arrays.stream(input.split("")) // Split string into individual character strings [00:00:28]
                .filter(ch -> input.indexOf(ch) == input.lastIndexOf(ch)) // Keep characters whose first and last index match [00:00:40]
                .findFirst() // Grab the very first matching character that passes the filter [00:00:55]
                .orElse(""); // Safe fallback extraction instead of using a naked .get()

        System.out.println("Approach 1 Result: " + result1); // Output: h [00:01:28]


        // ====================================================================================
        // APPROACH 2: Using LinkedHashMap Frequency Count Collection
        //
        // PROBLEM STATEMENT:
        // Given a string, find the first non-repeated character by explicitly tracking character
        // frequencies while preserving the original string insertion order [00:03:32].
        //
        // STRATEGY:
        // Group characters using a LinkedHashMap to preserve the structural arrangement order [00:05:49].
        // Then, stream the entry map rows, filter for a value count of 1, and grab the first key [00:06:43, 00:07:35].
        // ====================================================================================

        Character result2 = input.chars() // IntStream of character code points [00:03:51]
                .mapToObj(c -> (char) c) // Box the primitives to Character objects [00:04:01]
                .collect(Collectors.groupingBy(
                        Function -> Function, // Key: The character itself [00:04:20]
                        LinkedHashMap::new,   // Map Factory: LinkedHashMap ensures entry insertion order is preserved [00:05:49]
                        Collectors.counting() // Value: Count total character frequency occurrences [00:04:40]
                ))
                .entrySet()
                .stream() // Open a new stream on the map entry set rows [00:06:43]
                .filter(entry -> entry.getValue() == 1) // Filter map rows for characters that appear exactly once [00:06:50]
                .map(Map.Entry::getKey) // Transform the row map item back to the isolated Character key [00:07:22]
                .findFirst() // Terminate to retrieve the first unique entry [00:07:35]
                .orElse(null);

        System.out.println("Approach 2 Result: " + result2); // Output: h [00:07:53]
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 23. Given a string, find the first repeated character using Java 8 Streams [00:00:22].

**Class:** `FirstRepeatedCharacter`
**Source:** [`FirstRepeatedCharacter.java`](FirstRepeatedCharacter.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
====================================================================================
PROBLEM STATEMENT:
Given a string, find the first repeated character using Java 8 Streams [00:00:22].

STRATEGY:
1. Convert the string to a stream of characters [00:00:33].
2. Group characters into a LinkedHashMap with their occurrence frequencies [00:01:17].
   Using a LinkedHashMap is vital to preserve the string's original encounter order [00:02:19].
3. Convert the map entries back to a stream, filter for values greater than 1 [00:03:11],
   map to get the key (the character), and grab the first one [00:03:31, 00:03:44].
====================================================================================
Output: L (Both 'l' and 'o' are repeated, but 'l' occurs first in the string) [00:02:02, 00:03:55]
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [e0, e1, e2, e3]
       |
       v
+----------------------------------------------------------------+
| map(Map.Entry::getKey)                                         |
| before: [e0, e1, e2, e3]                                     |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| findFirst()                                                    |
| before: [transform(e0), transform(e1), ...]                  |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `FirstRepeatedCharacter.java`</summary>

```java
package DSA.Coding.streams;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstRepeatedCharacter {
    public static void main(String[] args) {
        String input = "hello world"; // Example input string [00:00:22]

        // ====================================================================================
        // PROBLEM STATEMENT:
        // Given a string, find the first repeated character using Java 8 Streams [00:00:22].
        //
        // STRATEGY:
        // 1. Convert the string to a stream of characters [00:00:33].
        // 2. Group characters into a LinkedHashMap with their occurrence frequencies [00:01:17].
        //    Using a LinkedHashMap is vital to preserve the string's original encounter order [00:02:19].
        // 3. Convert the map entries back to a stream, filter for values greater than 1 [00:03:11],
        //    map to get the key (the character), and grab the first one [00:03:31, 00:03:44].
        // ====================================================================================

        Character firstRepeated = input.chars() // Instream of primitive character values [00:00:33]
                .mapToObj(c -> (char) c) // Box primitives to Character objects [00:00:46]
                .collect(Collectors.groupingBy(
                        Function.identity(),   // Key: The character itself [00:01:09]
                        LinkedHashMap::new,    // Map Factory: LinkedHashMap maintains the original insertion order [00:02:19]
                        Collectors.counting()  // Value: Counts character frequencies [00:01:17]
                )) // Returns a LinkedHashMap<Character, Long> [00:01:28]
                .entrySet()
                .stream() // Streams the entry sets of the collected map [00:03:03]
                .filter(entry -> entry.getValue() > 1) // Keeps characters appearing more than once (repeated) [00:03:11]
                .map(Map.Entry::getKey) // Extract the Character key from the filtered map entry rows [00:03:31]
                .findFirst() // Terminate the stream to fetch the first entry passing the criteria [00:03:44]
                .orElse(null); // Safe fallback extraction structure

        // Output: L (Both 'l' and 'o' are repeated, but 'l' occurs first in the string) [00:02:02, 00:03:55]
        System.out.println("First repeated character: " + firstRepeated);
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 24. Group Anagrams

**Class:** `GroupAnagrams`
**Source:** [`GroupAnagrams.java`](GroupAnagrams.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Print the final result
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  ["pan", "nap", "Pat", "tap", "team", "meet", "tree"]
       |
       v
+----------------------------------------------------------------+
| sorted()                                                       |
| before: ["pan", "nap", "Pat", "tap", "team", "meet", "tree"] |
| after : [same values in comparator order]                    |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `GroupAnagrams.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class GroupAnagrams {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("pan", "nap", "Pat", "tap", "team", "meet", "tree");

        Collection<List<String>> groupedAnagrams = list.stream()
            .collect(Collectors.groupingBy(
                word -> Arrays.stream(word.toLowerCase().split(""))
                              .sorted()
                              .collect(Collectors.joining())
            ))
            .values(); // Extracting values to match the collection-based result

        // Print the final result
        System.out.println(groupedAnagrams);
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 25. Given a list of strings, group them based on their first character and return a map

**Class:** `GroupByFirstCharacterCount`
**Source:** [`GroupByFirstCharacterCount.java`](GroupByFirstCharacterCount.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Example input list containing words from the video context [00:00:42, 00:00:51]
====================================================================================
APPROACH 1: Using charAt(0) and Collectors.counting() (As shown in the video)

PROBLEM STATEMENT:
Given a list of strings, group them based on their first character and return a map
with the frequency count of strings belonging to each character bucket [00:00:00].

STRATEGY:
1. Convert the input list to a stream [00:01:05].
2. Use `Collectors.groupingBy` with `str -> str.charAt(0)` to set the classification key
   as the primitive character at index 0 [00:01:15, 00:01:27].
3. Pass `Collectors.counting()` as the downstream collector to aggregate total occurrences [00:01:33].
====================================================================================
Output format: {a=3, b=2, c=1} [00:00:42, 00:00:51]
====================================================================================
APPROACH 2: Handling Empty Strings Safely (Robust External Alternative)

PROBLEM STATEMENT:
Same as above, but built safely to prevent `StringIndexOutOfBoundsException`. If the input
list contains an empty string `""`, invoking `.charAt(0)` directly will crash the pipeline.

STRATEGY:
Filter out empty or null strings using an explicit `.filter()` validation stage before
attempting to extract indices, or conditionally map to a fallback category value.
====================================================================================
Output: {a=1, b=2}
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  ["apple", "apricot", "avocado", "banana", "blueberry", "c...]
       |
       v
+----------------------------------------------------------------+
| no chain was detected; inspect the source expression above    |
+----------------------------------------------------------------+
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `GroupByFirstCharacterCount.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupByFirstCharacterCount {
    public static void main(String[] args) {
        // Example input list containing words from the video context [00:00:42, 00:00:51]
        List<String> list = Arrays.asList("apple", "apricot", "avocado", "banana", "blueberry", "cherry");

        // ====================================================================================
        // APPROACH 1: Using charAt(0) and Collectors.counting() (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Given a list of strings, group them based on their first character and return a map
        // with the frequency count of strings belonging to each character bucket [00:00:00].
        //
        // STRATEGY:
        // 1. Convert the input list to a stream [00:01:05].
        // 2. Use `Collectors.groupingBy` with `str -> str.charAt(0)` to set the classification key
        //    as the primitive character at index 0 [00:01:15, 00:01:27].
        // 3. Pass `Collectors.counting()` as the downstream collector to aggregate total occurrences [00:01:33].
        // ====================================================================================

        Map<Character, Long> approach1Result = list.stream()
                .collect(Collectors.groupingBy(
                        str -> str.charAt(0),    // Extract the character at the 0th index as the Map key [00:01:27]
                        Collectors.counting()    // Secondary collector computes the frequency counts [00:01:33]
                ));

        System.out.println("Approach 1 (Video charAt(0) Grouping Logic):");
        System.out.println(approach1Result);
        // Output format: {a=3, b=2, c=1} [00:00:42, 00:00:51]


        // ====================================================================================
        // APPROACH 2: Handling Empty Strings Safely (Robust External Alternative)
        //
        // PROBLEM STATEMENT:
        // Same as above, but built safely to prevent `StringIndexOutOfBoundsException`. If the input
        // list contains an empty string `""`, invoking `.charAt(0)` directly will crash the pipeline.
        //
        // STRATEGY:
        // Filter out empty or null strings using an explicit `.filter()` validation stage before
        // attempting to extract indices, or conditionally map to a fallback category value.
        // ====================================================================================

        List<String> listWithEmptyStrings = Arrays.asList("apple", "", "banana", null, "blueberry");

        Map<Character, Long> approach2Result = listWithEmptyStrings.stream()
                .filter(str -> str != null && !str.isEmpty()) // Skips nulls and empty strings safely
                .collect(Collectors.groupingBy(
                        str -> str.charAt(0),
                        Collectors.counting()
                ));

        System.out.println("\nApproach 2 (Alternative Safe Empty/Null String Filtering):");
        System.out.println(approach2Result);
        // Output: {a=1, b=2}
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 26. Given an array of strings, group the strings based on their middle character using Java 8 Streams [00:00:00].

**Class:** `GroupByMiddleCharacter`
**Source:** [`GroupByMiddleCharacter.java`](GroupByMiddleCharacter.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
====================================================================================
APPROACH 1: Hardcoded Substring Tracking for 3-Letter Words (As shown in the video)

PROBLEM STATEMENT:
Given an array of strings, group the strings based on their middle character using Java 8 Streams [00:00:00].

STRATEGY:
Use a static `substring(1, 2)` invocation on each string elements. This assumes 3-character strings,
where index 1 is strictly the center character [00:01:18, 00:01:53].
====================================================================================
Output: {h=[jhj, aha], w=[ewe, kwk]} (Throws error on "j" if processed, assuming 3 chars) [00:00:31]
====================================================================================
APPROACH 2: Dynamic Midpoint Calculation (Robust External Alternative)

PROBLEM STATEMENT:
Same as above, but generalized to support strings of varying lengths dynamically
(e.g., handles "j", "ewe", or longer strings perfectly without IndexOutOfBoundsException).

STRATEGY:
For each string, calculate the midpoint dynamically using `length() / 2`.
Extract that single targeted character as a `String` key using `String.valueOf(str.charAt(mid))`.
====================================================================================
Output: {j=[j], h=[jhj, aha], w=[ewe, kwk]}
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "ewe"

index : 0 1 2
value : e w e
```

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [arr]
       |
       v
+----------------------------------------------------------------+
| no chain was detected; inspect the source expression above    |
+----------------------------------------------------------------+
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `GroupByMiddleCharacter.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class GroupByMiddleCharacter {
    public static void main(String[] args) {
        String[] arr = { "ewe", "kwk", "jhj", "aha", "j" }; // Example input string array [00:00:24]

        // ====================================================================================
        // APPROACH 1: Hardcoded Substring Tracking for 3-Letter Words (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Given an array of strings, group the strings based on their middle character using Java 8 Streams [00:00:00].
        //
        // STRATEGY:
        // Use a static `substring(1, 2)` invocation on each string elements. This assumes 3-character strings,
        // where index 1 is strictly the center character [00:01:18, 00:01:53].
        // ====================================================================================

        Map<String, List<String>> approach1Result = Stream.of(arr) // Creates a stream from the array [00:00:53]
                .collect(Collectors.groupingBy(
                        str -> str.substring(1, 2), // Extracts the middle character assuming string length is 3 [00:01:18]
                        Collectors.toList()
                ));

        System.out.println("Approach 1 (Video Hardcoded Substring Logic):");
        System.out.println(approach1Result);
        // Output: {h=[jhj, aha], w=[ewe, kwk]} (Throws error on "j" if processed, assuming 3 chars) [00:00:31]


        // ====================================================================================
        // APPROACH 2: Dynamic Midpoint Calculation (Robust External Alternative)
        //
        // PROBLEM STATEMENT:
        // Same as above, but generalized to support strings of varying lengths dynamically
        // (e.g., handles "j", "ewe", or longer strings perfectly without IndexOutOfBoundsException).
        //
        // STRATEGY:
        // For each string, calculate the midpoint dynamically using `length() / 2`.
        // Extract that single targeted character as a `String` key using `String.valueOf(str.charAt(mid))`.
        // ====================================================================================

        Map<String, List<String>> approach2Result = Arrays.stream(arr)
                .collect(Collectors.groupingBy(
                        str -> {
                            if (str == null || str.isEmpty()) return "";
                            int mid = str.length() / 2; // Dynamically computes middle index (e.g., 3/2 = 1, 1/2 = 0)
                            return String.valueOf(str.charAt(mid)); // Safely grabs character at mid index
                        },
                        Collectors.toList()
                ));

        System.out.println("\nApproach 2 (Alternative Dynamic Length Logic):");
        System.out.println(approach2Result);
        // Output: {j=[j], h=[jhj, aha], w=[ewe, kwk]}
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 27. Given an array of integers, group the numbers by the range bucket they belong to

**Class:** `GroupNumbersByRange`
**Source:** [`GroupNumbersByRange.java`](GroupNumbersByRange.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
====================================================================================
APPROACH 1: Using Integer Math Truncation (As shown in the video)

PROBLEM STATEMENT:
Given an array of integers, group the numbers by the range bucket they belong to
(e.g., 0-9 bucket grouped under key 0, 10-19 bucket grouped under key 10, etc.) [00:00:08].

STRATEGY:
Leverage integer truncation division. For example, 14 / 10 = 1.
Then multiply by 10 to get the floor boundary key: 1 * 10 = 10 [00:01:46].
A LinkedHashMap is used to keep the output buckets in their encounter order [00:05:48].
====================================================================================
Output: {0=[2, 3], 10=[10, 14], 20=[24, 20], 40=[40, 44], 50=[50, 54]} [00:05:24]
====================================================================================
APPROACH 2: Alternative using TreeMap (Sorted Custom Range Keys)

PROBLEM STATEMENT:
Same as above, but dynamic, sorted, and explicitly mapping to descriptive string ranges
(like "0-9", "10-19") instead of single floor integer multipliers.

STRATEGY:
Instead of hardcoding a raw math formula, we calculate the bucket ranges explicitly and
collect them into a TreeMap. TreeMap guarantees that keys are sorted numerically/alphabetically
regardless of the element input order in the source array.
====================================================================================
Output: {"0-9"=[2, 3], "10-19"=[10, 14], "20-29"=[20, 24], "40-49"=[40, 44], "50-59"=[50, 54]}
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [2, 3, 10, 14, 20, 24, 40, 44, 50, 54]
       |
       v
+----------------------------------------------------------------+
| boxed()                                                        |
| before: [2, 3, 10, 14, 20, 24, 40, 44, 50, 54]               |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| boxed()                                                        |
| before: [transform(e0), transform(e1), ...]                  |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `GroupNumbersByRange.java`</summary>

```java
package DSA.Coding.streams;

import java.util.*;
import java.util.stream.Collectors;

public class GroupNumbersByRange {
    public static void main(String[] args) {
        int[] arr = {2, 3, 10, 14, 20, 24, 40, 44, 50, 54};

        // ====================================================================================
        // APPROACH 1: Using Integer Math Truncation (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Given an array of integers, group the numbers by the range bucket they belong to
        // (e.g., 0-9 bucket grouped under key 0, 10-19 bucket grouped under key 10, etc.) [00:00:08].
        //
        // STRATEGY:
        // Leverage integer truncation division. For example, 14 / 10 = 1.
        // Then multiply by 10 to get the floor boundary key: 1 * 10 = 10 [00:01:46].
        // A LinkedHashMap is used to keep the output buckets in their encounter order [00:05:48].
        // ====================================================================================

        List<Integer> list = Arrays.stream(arr)
                .boxed() // Converts primitive IntStream to Stream<Integer> [00:02:43]
                .collect(Collectors.toList());

        Map<Integer, List<Integer>> approach1Result = list.stream()
                .collect(Collectors.groupingBy(
                        num -> (num / 10) * 10, // Key Classifier logic: (num / 10) * 10 [00:03:47]
                        LinkedHashMap::new,     // Map Factory: Preserves range insertion order [00:05:48]
                        Collectors.toList()     // Downstream collector to accumulate numbers [00:03:59]
                ));

        System.out.println("Approach 1 (Video Logic):");
        System.out.println(approach1Result);
        // Output: {0=[2, 3], 10=[10, 14], 20=[24, 20], 40=[40, 44], 50=[50, 54]} [00:05:24]


        // ====================================================================================
        // APPROACH 2: Alternative using TreeMap (Sorted Custom Range Keys)
        //
        // PROBLEM STATEMENT:
        // Same as above, but dynamic, sorted, and explicitly mapping to descriptive string ranges
        // (like "0-9", "10-19") instead of single floor integer multipliers.
        //
        // STRATEGY:
        // Instead of hardcoding a raw math formula, we calculate the bucket ranges explicitly and
        // collect them into a TreeMap. TreeMap guarantees that keys are sorted numerically/alphabetically
        // regardless of the element input order in the source array.
        // ====================================================================================

        Map<String, List<Integer>> approach2Result = Arrays.stream(arr)
                .boxed()
                .collect(Collectors.groupingBy(
                        num -> {
                            int floorRange = (num / 10) * 10;
                            int ceilingRange = floorRange + 9;
                            return floorRange + "-" + ceilingRange; // Dynamic string key (e.g., "10-19")
                        },
                        TreeMap::new, // Map Factory: Automatically keeps range keys sorted naturally
                        Collectors.toList()
                ));

        System.out.println("\nApproach 2 (Alternative Descriptive Sorted Ranges):");
        System.out.println(approach2Result);
        // Output: {"0-9"=[2, 3], "10-19"=[10, 14], "20-29"=[20, 24], "40-49"=[40, 44], "50-59"=[50, 54]}
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 28. Unbounded Infinite Streams (Pitfall)

**Class:** `InfiniteStreamsBestPractices`
**Source:** [`InfiniteStreamsBestPractices.java`](InfiniteStreamsBestPractices.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
====================================================================================
THE PROBLEM: Unbounded Infinite Streams (Pitfall)

CORE CONCEPTS DISCUSSED:
1. Missing Short-circuiting: Methods like `Stream.iterate` and `Stream.generate` create
   infinite pipelines. Invoking a non-short-circuiting terminal operator (like `forEach`)
   without a limit results in an infinite loop that will crash the application [00:01:19, 00:01:41].
2. Performance Overhead: Boxing primitives into wrapper objects (`Integer`) within long loops
   creates massive memory overhead [00:02:24].
====================================================================================
Stream.iterate(1, x -> x + 1).forEach(System.out::println);
WARNING: Running the line above creates a runaway infinite sequence loop! [00:01:19]
====================================================================================
APPROACH 1: Bounded Primitive IntStream (As shown in the video)

STRATEGY:
1. Swap the object wrapper `Stream.iterate` out for primitive `IntStream.iterate` to eliminate
   boxing/unboxing overhead for better performance and less memory stress [00:02:24].
2. Explicitly bind the terminal bounds by inserting a `.limit(10)` intermediate operation
   to safely intercept and stop the infinite generation cycle [00:01:34, 00:03:13].
====================================================================================
====================================================================================
PROBLEM: Misusing `Stream.iterate` for Stateless Values (Pitfall)

CONCEPT:
`Stream.iterate` requires each step to depend heavily on the previous element's computed values [00:04:41].
Using it to return stateless independent data like `Math.random()` ignores the seed parameter
and is structurally incorrect [00:04:25].
====================================================================================
====================================================================================
APPROACH 2: `Stream.generate` for Stateless Data (As shown in the video)

STRATEGY:
When generating unstructured, stateless sequence flows (e.g., random values, constant strings,
UUID tokens), use `Stream.generate(Supplier)` instead of `iterate` [00:05:17].
It consumes a stateless supplier rather than updating an internal accumulator seed [00:05:30].
====================================================================================
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [e0, e1, e2, e3]
       |
       v
+----------------------------------------------------------------+
| limit(10)                                                      |
| before: [e0, e1, e2, e3]                                     |
| after : [first n values]                                     |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| forEach(System.out::println)                                   |
| before: [first n values]                                     |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| limit(5)                                                       |
| before: [terminal result / side effect]                      |
| after : [first n values]                                     |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| forEach(System.out::println)                                   |
| before: [first n values]                                     |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| limit(5)                                                       |
| before: [terminal result / side effect]                      |
| after : [first n values]                                     |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| forEach(System.out::println)                                   |
| before: [first n values]                                     |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `InfiniteStreamsBestPractices.java`</summary>

```java
package DSA.Coding.streams;

import java.util.stream.IntStream;
import java.util.stream.Stream;

public class InfiniteStreamsBestPractices {
    public static void main(String[] args) {

        // ====================================================================================
        // THE PROBLEM: Unbounded Infinite Streams (Pitfall)
        //
        // CORE CONCEPTS DISCUSSED:
        // 1. Missing Short-circuiting: Methods like `Stream.iterate` and `Stream.generate` create
        //    infinite pipelines. Invoking a non-short-circuiting terminal operator (like `forEach`)
        //    without a limit results in an infinite loop that will crash the application [00:01:19, 00:01:41].
        // 2. Performance Overhead: Boxing primitives into wrapper objects (`Integer`) within long loops
        //    creates massive memory overhead [00:02:24].
        // ====================================================================================

        System.out.println("--- Pitfall Demonstration (Conceptual Only) ---");
        // Stream.iterate(1, x -> x + 1).forEach(System.out::println);
        // WARNING: Running the line above creates a runaway infinite sequence loop! [00:01:19]


        // ====================================================================================
        // APPROACH 1: Bounded Primitive IntStream (As shown in the video)
        //
        // STRATEGY:
        // 1. Swap the object wrapper `Stream.iterate` out for primitive `IntStream.iterate` to eliminate
        //    boxing/unboxing overhead for better performance and less memory stress [00:02:24].
        // 2. Explicitly bind the terminal bounds by inserting a `.limit(10)` intermediate operation
        //    to safely intercept and stop the infinite generation cycle [00:01:34, 00:03:13].
        // ====================================================================================

        System.out.println("Approach 1 (Bounded Primitive IntStream.iterate):");
        IntStream.iterate(1, x -> x + 1) // Generates progressive numbers based on state pattern [00:00:34]
                .limit(10)               // Binds the infinite sequence safely to 10 elements [00:01:34]
                .forEach(System.out::println); // Prints elements 1 through 10 [00:03:13]


        // ====================================================================================
        // PROBLEM: Misusing `Stream.iterate` for Stateless Values (Pitfall)
        //
        // CONCEPT:
        // `Stream.iterate` requires each step to depend heavily on the previous element's computed values [00:04:41].
        // Using it to return stateless independent data like `Math.random()` ignores the seed parameter
        // and is structurally incorrect [00:04:25].
        // ====================================================================================

        System.out.println("\n--- Incorrect Usage Example ---");
        Stream.iterate(1, x -> (int)(Math.random() * 100)) // Misuse: Does not rely on 'x' [00:04:25]
                .limit(5)
                .forEach(System.out::println);


        // ====================================================================================
        // APPROACH 2: `Stream.generate` for Stateless Data (As shown in the video)
        //
        // STRATEGY:
        // When generating unstructured, stateless sequence flows (e.g., random values, constant strings,
        // UUID tokens), use `Stream.generate(Supplier)` instead of `iterate` [00:05:17].
        // It consumes a stateless supplier rather than updating an internal accumulator seed [00:05:30].
        // ====================================================================================

        System.out.println("\nApproach 2 (Correct Stateless Generation via Stream.generate):");
        Stream.generate(Math::random)    // Accepts a stateless dynamic supplier lambda [00:05:30]
                .limit(5)                // Bounds sequence loops safely
                .forEach(System.out::println);
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 29. Given two lists of integers, find the intersection by extracting only the elements

**Class:** `IntersectionOfLists`
**Source:** [`IntersectionOfLists.java`](IntersectionOfLists.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
====================================================================================
APPROACH 1: Using Stream.filter() and List::contains (As shown in the video)

PROBLEM STATEMENT:
Given two lists of integers, find the intersection by extracting only the elements
that are common to both lists using Java 8 Streams [00:00:08].

STRATEGY:
1. Open a stream over `list1` [00:00:38].
2. Pass a predicate method reference `list2::contains` inside `.filter()` [00:00:46, 00:01:00].
   This effectively evaluates whether each element of list1 is also present in list2 [00:01:07].
====================================================================================
Output: [3, 5] [00:00:25]
====================================================================================
APPROACH 2: Optimized O(N + M) Lookup using Set (Highly Performant Alternative)

PROBLEM STATEMENT:
Same as above, but optimized for large data workloads. Calling `list2.contains(x)` inside
a stream loop runs in O(N * M) time complexity because list lookups require sequential scans.

STRATEGY:
Convert `list2` into a hash-based `Set` framework beforehand. Hash lookup properties reduce
`contains()` evaluation down to constant O(1) time complexity, resulting in a significantly
faster overall runtime execution of O(N + M).
====================================================================================
Output: [3, 5]
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [1, 2, 3, 4, 5]
       |
       v
+----------------------------------------------------------------+
| filter(list2::contains)                                        |
| before: [1, 2, 3, 4, 5]                                      |
| after : [e_i where predicate(e_i) = true]                    |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| filter(set2::contains)                                         |
| before: [e_i where predicate(e_i) = true]                    |
| after : [e_i where predicate(e_i) = true]                    |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| a stream loop runs in O(N * M) time complexity because list lookups require sequential scans. |
| `contains()` evaluation down to constant O(1) time complexity, resulting in a significantly |

### Exact solution code

<details>
<summary>Open `IntersectionOfLists.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class IntersectionOfLists {
    public static void main(String[] args) {
        List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5); // Example input list 1 [00:00:15]
        List<Integer> list2 = Arrays.asList(3, 5, 6, 7);    // Example input list 2 [00:00:15]

        // ====================================================================================
        // APPROACH 1: Using Stream.filter() and List::contains (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Given two lists of integers, find the intersection by extracting only the elements
        // that are common to both lists using Java 8 Streams [00:00:08].
        //
        // STRATEGY:
        // 1. Open a stream over `list1` [00:00:38].
        // 2. Pass a predicate method reference `list2::contains` inside `.filter()` [00:00:46, 00:01:00].
        //    This effectively evaluates whether each element of list1 is also present in list2 [00:01:07].
        // ====================================================================================

        List<Integer> approach1Result = list1.stream()
                .filter(list2::contains) // Evaluates presence matches against list2 entries [00:01:00]
                .collect(Collectors.toList());

        System.out.println("Approach 1 (Video filter + contains Logic):");
        System.out.println(approach1Result);
        // Output: [3, 5] [00:00:25]


        // ====================================================================================
        // APPROACH 2: Optimized O(N + M) Lookup using Set (Highly Performant Alternative)
        //
        // PROBLEM STATEMENT:
        // Same as above, but optimized for large data workloads. Calling `list2.contains(x)` inside
        // a stream loop runs in O(N * M) time complexity because list lookups require sequential scans.
        //
        // STRATEGY:
        // Convert `list2` into a hash-based `Set` framework beforehand. Hash lookup properties reduce
        // `contains()` evaluation down to constant O(1) time complexity, resulting in a significantly
        // faster overall runtime execution of O(N + M).
        // ====================================================================================

        Set<Integer> set2 = Set.copyOf(list2); // Creates an unmodifiable high-speed lookup HashSet container

        List<Integer> approach2Result = list1.stream()
                .filter(set2::contains) // constant time O(1) checking efficiency
                .collect(Collectors.toList());

        System.out.println("\nApproach 2 (Alternative O(N + M) Set Lookup Optimization):");
        System.out.println(approach2Result);
        // Output: [3, 5]
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 30. Given a list of integers, write a Java 8 Stream program to find the Kth smallest element [00:00:00].

**Class:** `KthSmallestElement`
**Source:** [`KthSmallestElement.java`](KthSmallestElement.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Input list of integers from the video [00:02:20]
====================================================================================
APPROACH 1: Sorting and Skipping (As shown in the video)

PROBLEM STATEMENT:
Given a list of integers, write a Java 8 Stream program to find the Kth smallest element [00:00:00].

STRATEGY:
1. Sort the list in ascending order (`[1, 2, 4, 5, 7, 9]`) [00:00:21, 00:02:20].
2. Skip the first `k - 1` elements. Skipping 2 elements leaves `[4, 5, 7, 9]` [00:00:27, 00:02:33].
3. Call `.findFirst()` to grab the first remaining element (`4`) [00:00:39, 00:02:42].
====================================================================================
Output: 4 (Note: Video output logs '4' during trace, transcript mentions '2' inadvertently)
====================================================================================
APPROACH 2: Handling Duplicates (True Uniqueness Alternative)

PROBLEM STATEMENT:
Same as above, but robust against input lists that contain duplicate numbers. For example,
in `[1, 1, 2, 4]`, the 3rd smallest *distinct* element should mathematically be `4`, not `2`.

STRATEGY:
Chain a `.distinct()` operator right before or after sorting to filter out identical values.
This ensures you are finding the Kth smallest *unique* value in the collection.
====================================================================================
Output: 4
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
Output: 4 (Note: Video output logs '4' during trace, transcript mentions '2' inadvertently)
APPROACH 2: Handling Duplicates (True Uniqueness Alternative)

PROBLEM STATEMENT:
Same as above, but robust against input lists that contain duplicate numbers. For example,
in `[1, 1, 2, 4]`, the 3rd smallest *distinct* element should mathematically be `4`, not `2`.
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `KthSmallestElement.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.List;

public class KthSmallestElement {
    public static void main(String[] args) {
        // Input list of integers from the video [00:02:20]
        List<Integer> list = Arrays.asList(4, 5, 1, 7, 2, 9);
        int k = 3; // Find the 3rd smallest element [00:02:20]

        // ====================================================================================
        // APPROACH 1: Sorting and Skipping (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Given a list of integers, write a Java 8 Stream program to find the Kth smallest element [00:00:00].
        //
        // STRATEGY:
        // 1. Sort the list in ascending order (`[1, 2, 4, 5, 7, 9]`) [00:00:21, 00:02:20].
        // 2. Skip the first `k - 1` elements. Skipping 2 elements leaves `[4, 5, 7, 9]` [00:00:27, 00:02:33].
        // 3. Call `.findFirst()` to grab the first remaining element (`4`) [00:00:39, 00:02:42].
        // ====================================================================================

        int approach1Result = list.stream()
                .sorted() // Sorts naturally in ascending order [00:00:21]
                .skip(k - 1) // Bypasses the first k-1 elements [00:00:27]
                .findFirst() // Grabs the next available element [00:00:39]
                .orElse(-1); // Safe fallback extraction instead of naked .get() [00:00:51]

        System.out.println("Approach 1 (Video Sort + Skip Logic):");
        System.out.println(k + "rd smallest element is: " + approach1Result);
        // Output: 4 (Note: Video output logs '4' during trace, transcript mentions '2' inadvertently)


        // ====================================================================================
        // APPROACH 2: Handling Duplicates (True Uniqueness Alternative)
        //
        // PROBLEM STATEMENT:
        // Same as above, but robust against input lists that contain duplicate numbers. For example,
        // in `[1, 1, 2, 4]`, the 3rd smallest *distinct* element should mathematically be `4`, not `2`.
        //
        // STRATEGY:
        // Chain a `.distinct()` operator right before or after sorting to filter out identical values.
        // This ensures you are finding the Kth smallest *unique* value in the collection.
        // ====================================================================================

        List<Integer> listWithDuplicates = Arrays.asList(4, 5, 1, 1, 7, 2, 2, 9);

        int approach2Result = listWithDuplicates.stream()
                .distinct()  // Removes duplicate items first
                .sorted()    // Sorts the remaining unique values
                .skip(k - 1) // Skips to the target position
                .findFirst()
                .orElse(-1);

        System.out.println("\nApproach 2 (Alternative Deduplicated Unique Kth Smallest):");
        System.out.println(k + "rd smallest unique element is: " + approach2Result);
        // Output: 4
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 31. Demonstrate what happens when using `.map()` on a nested structure [00:00:06].

**Class:** `MapVsFlatMap`
**Source:** [`MapVsFlatMap.java`](MapVsFlatMap.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Mock Person class setup referenced in the video [00:00:24]
Setup input mock list of Person objects, each containing a list of strings [00:00:33]
====================================================================================
APPROACH 1: Using Stream.map() -> Results in a List of Lists (As shown in the video)

PROBLEM STATEMENT:
Demonstrate what happens when using `.map()` on a nested structure [00:00:06].

STRATEGY:
`.map()` transforms each element of a stream into another single element (a 1-to-1 mapping) [00:00:15, 00:02:06].
Since `Person::getColors` returns a `List<String>`, calling `.map()` gives us a
stream of lists, resulting in a nested `List<List<String>>` container structure [00:00:48, 00:01:09].
====================================================================================
Output: [[Red, Blue], [Green, Yellow], [Blue, Black]] [00:01:58]
====================================================================================
APPROACH 2: Using Stream.flatMap() -> Flattens into a Single List (As shown in the video)

PROBLEM STATEMENT:
Demonstrate how to merge and flatten the nested collections into a unified list [00:02:21].

STRATEGY:
`.flatMap()` transforms each element into a stream of values and then flattens all
these individual sub-streams into a single combined top-level stream (a 1-to-many mapping) [00:02:21, 00:04:05].
For nested elements or collection of collections, it merges them seamlessly into a `List<String>` [00:02:30, 00:02:39].
====================================================================================
Output: [Red, Blue, Green, Yellow, Blue, Black] [00:03:50]
====================================================================================
EXTRA OPTIMIZATION: Deduplicated Flattening (Using Set Alternative)

PROBLEM STATEMENT:
Get all unique favorite colors chosen across all tracked individuals, removing color overlaps.

STRATEGY:
Flatten the data using `.flatMap()` exactly like before, but collect the entries
directly into a unique `Collectors.toSet()` container structure to automatically strip
repeating colors like the duplicated "Blue".
====================================================================================
Output: [Red, Green, Blue, Yellow, Black]
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "Blue"

index : 0 1 2 3
value : B l u e
```

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  ["Red", "Blue")]
       |
       v
+----------------------------------------------------------------+
| map(Person::getColors)                                         |
| before: ["Red", "Blue")]                                     |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| map()                                                          |
| before: [transform(e0), transform(e1), ...]                  |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| flatMap()                                                      |
| before: [transform(e0), transform(e1), ...]                  |
| after : [flattened child values]                             |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `MapVsFlatMap.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MapVsFlatMap {

    // Mock Person class setup referenced in the video [00:00:24]
    static class Person {
        private String name;
        private List<String> colors;

        public Person(String name, List<String> colors) {
            this.name = name;
            this.colors = colors;
        }

        public String getName() { return name; }
        public List<String> getColors() { return colors; }
    }

    public static void main(String[] args) {
        // Setup input mock list of Person objects, each containing a list of strings [00:00:33]
        List<Person> persons = Arrays.asList(
                new Person("Sam", Arrays.asList("Red", "Blue")),
                new Person("Adam", Arrays.asList("Green", "Yellow")),
                new Person("Peter", Arrays.asList("Blue", "Black"))
        );

        // ====================================================================================
        // APPROACH 1: Using Stream.map() -> Results in a List of Lists (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Demonstrate what happens when using `.map()` on a nested structure [00:00:06].
        //
        // STRATEGY:
        // `.map()` transforms each element of a stream into another single element (a 1-to-1 mapping) [00:00:15, 00:02:06].
        // Since `Person::getColors` returns a `List<String>`, calling `.map()` gives us a
        // stream of lists, resulting in a nested `List<List<String>>` container structure [00:00:48, 00:01:09].
        // ====================================================================================

        List<List<String>> mapResult = persons.stream()
                .map(Person::getColors) // Transforms Person -> List<String> (1-to-1) [00:01:28]
                .collect(Collectors.toList());

        System.out.println("Using Stream.map() (Produces Nested List Structure):");
        System.out.println(mapResult);
        // Output: [[Red, Blue], [Green, Yellow], [Blue, Black]] [00:01:58]


        // ====================================================================================
        // APPROACH 2: Using Stream.flatMap() -> Flattens into a Single List (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Demonstrate how to merge and flatten the nested collections into a unified list [00:02:21].
        //
        // STRATEGY:
        // `.flatMap()` transforms each element into a stream of values and then flattens all
        // these individual sub-streams into a single combined top-level stream (a 1-to-many mapping) [00:02:21, 00:04:05].
        // For nested elements or collection of collections, it merges them seamlessly into a `List<String>` [00:02:30, 00:02:39].
        // ====================================================================================

        List<String> flatMapResult = persons.stream()
                .flatMap(p -> p.getColors().stream()) // Extracts and flattens inner lists into one stream [00:03:06, 00:03:23]
                .collect(Collectors.toList());

        System.out.println("\nUsing Stream.flatMap() (Produces Flattened Single List):");
        System.out.println(flatMapResult);
        // Output: [Red, Blue, Green, Yellow, Blue, Black] [00:03:50]


        // ====================================================================================
        // EXTRA OPTIMIZATION: Deduplicated Flattening (Using Set Alternative)
        //
        // PROBLEM STATEMENT:
        // Get all unique favorite colors chosen across all tracked individuals, removing color overlaps.
        //
        // STRATEGY:
        // Flatten the data using `.flatMap()` exactly like before, but collect the entries
        // directly into a unique `Collectors.toSet()` container structure to automatically strip
        // repeating colors like the duplicated "Blue".
        // ====================================================================================

        java.util.Set<String> uniqueColors = persons.stream()
                .flatMap(p -> p.getColors().stream())
                .collect(Collectors.toSet());

        System.out.println("\nAlternative: Using flatMap + toSet (Deduplicated Unique Items):");
        System.out.println(uniqueColors);
        // Output: [Red, Green, Blue, Yellow, Black]
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 32. Find and print the middle character(s) of a given string using the Java 8 Stream API.

**Class:** `MiddleCharacterStream`
**Source:** [`MiddleCharacterStream.java`](MiddleCharacterStream.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
====================================================================================
APPROACH 1: Using IntStream.range(), mapToObj(), and a Custom StringBuilder Collector

PROBLEM STATEMENT:
Find and print the middle character(s) of a given string using the Java 8 Stream API.
If the string length is odd, return the single center character. If it's even, return
the two middle characters.

FIXED METHOD:
Swapped the transcript typo `.mapToObject()` out for the structurally correct `.mapToObj()`.
This resolves the stream compilation flow and satisfies the StringBuilder method references.
====================================================================================
====================================================================================
APPROACH 2: Idiomatic & Clean Pipeline Alternative (Optimal Substring Alternative)

STRATEGY:
Pre-compute the exact indices directly using basic arithmetic formulas, then map the
computed bounds into a clean `IntStream.range(start, end)` pipeline and transform them
via `Collectors.joining()` to optimize readability.
====================================================================================
Fixed implementation using the proper .mapToObj method call
Standard idiomatic alternative using pre-computed math limits
Compute structural offsets explicitly up front
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [e0, e1, e2, e3]
       |
       v
+----------------------------------------------------------------+
| collect(StringBuilder::new, StringBuilder::appe...)            |
| before: [e0, e1, e2, e3]                                     |
| after : [materialized result]                                |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `MiddleCharacterStream.java`</summary>

```java
package DSA.Coding.streams;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class MiddleCharacterStream {
    public static void main(String[] args) {
        String oddString = "education"; // Length 9 (Odd) -> Expects "a"
        String evenString = "travel";   // Length 6 (Even) -> Expects "av"

        // ====================================================================================
        // APPROACH 1: Using IntStream.range(), mapToObj(), and a Custom StringBuilder Collector
        //
        // PROBLEM STATEMENT:
        // Find and print the middle character(s) of a given string using the Java 8 Stream API.
        // If the string length is odd, return the single center character. If it's even, return
        // the two middle characters.
        //
        // FIXED METHOD:
        // Swapped the transcript typo `.mapToObject()` out for the structurally correct `.mapToObj()`.
        // This resolves the stream compilation flow and satisfies the StringBuilder method references.
        // ====================================================================================

        System.out.println("Approach 1 (Video IntStream Index + Fixed mapToObj Collector Logic):");
        System.out.println("Middle of 'education': " + getMiddleCharsVideoApproach(oddString)); // Output: a
        System.out.println("Middle of 'travel':    " + getMiddleCharsVideoApproach(evenString)); // Output: av


        // ====================================================================================
        // APPROACH 2: Idiomatic & Clean Pipeline Alternative (Optimal Substring Alternative)
        //
        // STRATEGY:
        // Pre-compute the exact indices directly using basic arithmetic formulas, then map the
        // computed bounds into a clean `IntStream.range(start, end)` pipeline and transform them
        // via `Collectors.joining()` to optimize readability.
        // ====================================================================================

        System.out.println("\nApproach 2 (Alternative Pre-computed Range + Collectors.joining):");
        System.out.println("Middle of 'education': " + getMiddleCharsOptimized(oddString));
        System.out.println("Middle of 'travel':    " + getMiddleCharsOptimized(evenString));
    }

    // Fixed implementation using the proper .mapToObj method call
    private static String getMiddleCharsVideoApproach(String str) {
        if (str == null || str.isEmpty()) return "";

        int len = str.length();
        int mid = len / 2;

        return IntStream.range(0, len)
                .filter(x -> len % 2 == 0
                        ? (x == mid || x == mid - 1)  // Handles two midpoints if even
                        : (x == mid)                  // Handles single midpoint if odd
                )
                .mapToObj(str::charAt) // FIXED: Replaced invalid mapToObject with mapToObj
                .collect(
                        StringBuilder::new,                 // Supplier: Instantiates container state
                        StringBuilder::append,              // Accumulator: Appends character elements linearly
                        StringBuilder::append               // Combiner: Merges parallel threads safely
                )
                .toString();
    }

    // Standard idiomatic alternative using pre-computed math limits
    private static String getMiddleCharsOptimized(String str) {
        if (str == null || str.isEmpty()) return "";

        int len = str.length();
        int mid = len / 2;

        // Compute structural offsets explicitly up front
        int start = (len % 2 == 0) ? mid - 1 : mid;
        int end = mid + 1; // upper bound is exclusive in IntStream.range()

        return IntStream.range(start, end)
                .mapToObj(i -> String.valueOf(str.charAt(i)))
                .collect(Collectors.joining());
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 33. Given an integer array, write a Java 8 Stream program to move all zeros to the

**Class:** `MoveZerosToBeginning`
**Source:** [`MoveZerosToBeginning.java`](MoveZerosToBeginning.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Setup base list from primitives using boxed() [00:00:41]
====================================================================================
APPROACH 1: Separate Filtering and Collection Merging (As shown in the video)

PROBLEM STATEMENT:
Given an integer array, write a Java 8 Stream program to move all zeros to the
beginning of the array while preserving the relative order of the non-zero elements [00:00:09].

STRATEGY:
1. Create a stream filtered explicitly for `x == 0` [00:02:10].
2. Create another stream filtered explicitly for `x != 0` [00:02:22].
3. Instantiate a target master list and add all elements from the zero collection,
   followed by all elements from the non-zero collection [00:02:45].
====================================================================================
Output: [0, 0, 0, 5, 1, 8] [00:00:22]
====================================================================================
APPROACH 2: Using Collectors.partitioningBy and FlatMap (As shown in the video)

PROBLEM STATEMENT:
Same as above, but achieved in a more advanced single-pass grouping collector approach.

STRATEGY:
1. Partition the numbers using the predicate `x != 0`. The map keys evaluate to Boolean [00:03:56].
   Key `false` will contain the zeros, and Key `true` will contain the non-zeros [00:05:03].
2. Extract `.values()` which provides a collection layout of lists in that specific map
   Boolean sorting order (`false` first, then `true`), effectively placing zeros out front [00:05:28].
3. Use `.flatMap(List::stream)` to flatten the structure from `List<List<Integer>>`
   into a single continuous `List<Integer>` result [00:06:17, 00:06:47].
====================================================================================
Output: [0, 0, 0, 5, 1, 8] [00:09:11]
====================================================================================
APPROACH 3: Alternative using Custom Comparator Sorting (Optimal External Approach)

PROBLEM STATEMENT:
Same as above, but fully optimized using standard sorting without multiple lists or splitting.

STRATEGY:
Pass a custom comparator to the `.sorted()` stream operation. We compare values based on
whether they are zero. By treating a zero condition as "smaller" than non-zero elements,
the sorting algorithm pushes all zeros to the left side while leaving the non-zero sequence order intact.
====================================================================================
Output: [0, 0, 0, 5, 1, 8]
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "smaller"

index : 0 1 2 3 4 5 6
value : s m a l l e r
```

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [5, 0, 1, 0, 8, 0]
       |
       v
+----------------------------------------------------------------+
| boxed()                                                        |
| before: [5, 0, 1, 0, 8, 0]                                   |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| filter(x -> x == 0)                                            |
| before: [transform(e0), transform(e1), ...]                  |
| after : [e_i where predicate(e_i) = true]                    |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| filter(x -> x != 0)                                            |
| before: [e_i where predicate(e_i) = true]                    |
| after : [e_i where predicate(e_i) = true]                    |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| flatMap(List::stream)                                          |
| before: [e_i where predicate(e_i) = true]                    |
| after : [flattened child values]                             |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `MoveZerosToBeginning.java`</summary>

```java
package DSA.Coding.streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MoveZerosToBeginning {
    public static void main(String[] args) {
        int[] rawArray = { 5, 0, 1, 0, 8, 0 }; // Example input array [00:00:16]

        // Setup base list from primitives using boxed() [00:00:41]
        List<Integer> list = Arrays.stream(rawArray)
                .boxed()
                .collect(Collectors.toList());

        // ====================================================================================
        // APPROACH 1: Separate Filtering and Collection Merging (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Given an integer array, write a Java 8 Stream program to move all zeros to the
        // beginning of the array while preserving the relative order of the non-zero elements [00:00:09].
        //
        // STRATEGY:
        // 1. Create a stream filtered explicitly for `x == 0` [00:02:10].
        // 2. Create another stream filtered explicitly for `x != 0` [00:02:22].
        // 3. Instantiate a target master list and add all elements from the zero collection,
        //    followed by all elements from the non-zero collection [00:02:45].
        // ====================================================================================

        List<Integer> zeros = list.stream().filter(x -> x == 0).collect(Collectors.toList());
        List<Integer> nonZeros = list.stream().filter(x -> x != 0).collect(Collectors.toList());

        List<Integer> approach1Result = new ArrayList<>();
        approach1Result.addAll(zeros);     // Adds [0, 0, 0] [00:02:56]
        approach1Result.addAll(nonZeros);  // Adds [5, 1, 8]

        System.out.println("Approach 1 (Separate Filters Logic):");
        System.out.println(approach1Result);
        // Output: [0, 0, 0, 5, 1, 8] [00:00:22]


        // ====================================================================================
        // APPROACH 2: Using Collectors.partitioningBy and FlatMap (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Same as above, but achieved in a more advanced single-pass grouping collector approach.
        //
        // STRATEGY:
        // 1. Partition the numbers using the predicate `x != 0`. The map keys evaluate to Boolean [00:03:56].
        //    Key `false` will contain the zeros, and Key `true` will contain the non-zeros [00:05:03].
        // 2. Extract `.values()` which provides a collection layout of lists in that specific map
        //    Boolean sorting order (`false` first, then `true`), effectively placing zeros out front [00:05:28].
        // 3. Use `.flatMap(List::stream)` to flatten the structure from `List<List<Integer>>`
        //    into a single continuous `List<Integer>` result [00:06:17, 00:06:47].
        // ====================================================================================

        List<Integer> approach2Result = list.stream()
                .collect(Collectors.partitioningBy(x -> x != 0)) // Splits stream into a Map<Boolean, List<Integer>> [00:03:56]
                .values() // Grabs the list values. Since false comes before true, zeros come first! [00:05:28]
                .stream()
                .flatMap(List::stream) // Flattens List<List<Integer>> into a unified Stream<Integer> [00:06:17]
                .collect(Collectors.toList());

        System.out.println("\nApproach 2 (Partitioning By & FlatMap Logic):");
        System.out.println(approach2Result);
        // Output: [0, 0, 0, 5, 1, 8] [00:09:11]


        // ====================================================================================
        // APPROACH 3: Alternative using Custom Comparator Sorting (Optimal External Approach)
        //
        // PROBLEM STATEMENT:
        // Same as above, but fully optimized using standard sorting without multiple lists or splitting.
        //
        // STRATEGY:
        // Pass a custom comparator to the `.sorted()` stream operation. We compare values based on
        // whether they are zero. By treating a zero condition as "smaller" than non-zero elements,
        // the sorting algorithm pushes all zeros to the left side while leaving the non-zero sequence order intact.
        // ====================================================================================

        List<Integer> approach3Result = list.stream()
                .sorted((a, b) -> {
                    if (a == 0 && b != 0) return -1; // Move a (zero) to the left
                    if (a != 0 && b == 0) return 1;  // Move b (zero) to the left
                    return 0;                        // Keep original order for everything else
                })
                .collect(Collectors.toList());

        System.out.println("\nApproach 3 (Alternative Custom Sort Comparator):");
        System.out.println(approach3Result);
        // Output: [0, 0, 0, 5, 1, 8]
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 34. Multiply Alternative Numbers

**Class:** `MultiplyAlternativeNumbers`
**Source:** [`MultiplyAlternativeNumbers.java`](MultiplyAlternativeNumbers.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
BREAKDOWN 1: IntStream.range(0, arr.length)
Generates a sequential stream of primitive int values representing indices.
For this array, it yields indices from 0 up to 6 (exclusive of 7) [00:00:31].

BREAKDOWN 2: .filter(i -> i % 2 == 0)
Keeps only the even index positions (0, 2, 4, 6) which isolates the alternate numbers.
By selecting even indices, we capture elements: arr[0]=4, arr[2]=1, arr[4]=2, arr[6]=2 [00:00:54].
(Note: Changing this to 'i % 2 != 0' would target odd indices instead [00:02:01]).

BREAKDOWN 3: .map(i -> arr[i])
Maps the isolated index stream back to the actual values residing inside the array [00:01:13].
The stream transforms from indices [0, 2, 4, 6] -> values [4, 1, 2, 2].

BREAKDOWN 4: .reduce(1, (a, b) -> a * b)
Performs a reduction operation to multiply the stream elements together [00:01:24].
'1' serves as the starting identity element for multiplication.
Sequence: 1 * 4 = 4 -> 4 * 1 = 4 -> 4 * 2 = 8 -> 8 * 2 = 16.

Input array as defined in the video [00:00:08]
Indices:   0  1  2  3  4  5  6
Final Stream pipeline execution to reduce alternative elements to their product
Expected output is 16 (4 * 1 * 2 * 2) [00:01:47]
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [4, 5, 1, 7, 2, 9, 2]
       |
       v
+----------------------------------------------------------------+
| filter(i -> i % 2 == 0)                                        |
| before: [4, 5, 1, 7, 2, 9, 2]                                |
| after : [e_i where predicate(e_i) = true]                    |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| map(i -> arr[i])                                               |
| before: [e_i where predicate(e_i) = true]                    |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `MultiplyAlternativeNumbers.java`</summary>

```java
package DSA.Coding.streams;

import java.util.stream.IntStream;

public class MultiplyAlternativeNumbers {
    public static void main(String[] args) {
        // Input array as defined in the video [00:00:08]
        // Indices:   0  1  2  3  4  5  6
        int[] arr = { 4, 5, 1, 7, 2, 9, 2 };

        // Final Stream pipeline execution to reduce alternative elements to their product
        int result = IntStream.range(0, arr.length)
            /*
             * BREAKDOWN 1: IntStream.range(0, arr.length)
             * Generates a sequential stream of primitive int values representing indices.
             * For this array, it yields indices from 0 up to 6 (exclusive of 7) [00:00:31].
             */

            .filter(i -> i % 2 == 0)
            /*
             * BREAKDOWN 2: .filter(i -> i % 2 == 0)
             * Keeps only the even index positions (0, 2, 4, 6) which isolates the alternate numbers.
             * By selecting even indices, we capture elements: arr[0]=4, arr[2]=1, arr[4]=2, arr[6]=2 [00:00:54].
             * (Note: Changing this to 'i % 2 != 0' would target odd indices instead [00:02:01]).
             */

            .map(i -> arr[i])
            /*
             * BREAKDOWN 3: .map(i -> arr[i])
             * Maps the isolated index stream back to the actual values residing inside the array [00:01:13].
             * The stream transforms from indices [0, 2, 4, 6] -> values [4, 1, 2, 2].
             */

            .reduce(1, (a, b) -> a * b);
            /*
             * BREAKDOWN 4: .reduce(1, (a, b) -> a * b)
             * Performs a reduction operation to multiply the stream elements together [00:01:24].
             * '1' serves as the starting identity element for multiplication.
             * Sequence: 1 * 4 = 4 -> 4 * 1 = 4 -> 4 * 2 = 8 -> 8 * 2 = 16.
             */

        // Expected output is 16 (4 * 1 * 2 * 2) [00:01:47]
        System.out.println("Product of alternative numbers: " + result);
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 35. Given an array of integers, write a Java 8 Stream program to multiply all of its

**Class:** `MultiplyArrayElements`
**Source:** [`MultiplyArrayElements.java`](MultiplyArrayElements.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Setup base input array view from the video (using Integer wrappers instead of primitive int) [00:00:15]
Note: Arrays.asList returns a fixed-size list structure. You can modify elements (set)
but adding or removing elements throws an UnsupportedOperationException [00:00:48, 00:01:25].
====================================================================================
APPROACH 1: Using Stream.reduce() returning an Optional (As shown in the video)

PROBLEM STATEMENT:
Given an array of integers, write a Java 8 Stream program to multiply all of its
elements together sequentially [00:00:07].

STRATEGY:
Use the terminal reduction method `.reduce((a, b) -> a * b)`. Because no initial identity
value is supplied, this variation safely wraps the result inside an `Optional<Integer>`
container to safely guard against processing empty lists [00:02:16, 00:03:06].
====================================================================================
Output: Product = 120
====================================================================================
APPROACH 2: Using reduce() with an Identity Element (Direct Value Alternative)

PROBLEM STATEMENT:
Same multiplication goal, but structured to return a primitive/unwrap direct integer
without processing or managing an intermediate `Optional` checking layer.

STRATEGY:
Supply an initial default identity value of `1` into the `.reduce(1, (a, b) -> a * b)`
parameters. Providing an identity value shifts the return signature directly to a plain
integer type because an empty stream fallback defaults explicitly to the identity constant.
====================================================================================
Output: Product = 120
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [arr]
       |
       v
+----------------------------------------------------------------+
| no chain was detected; inspect the source expression above    |
+----------------------------------------------------------------+
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `MultiplyArrayElements.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class MultiplyArrayElements {
    public static void main(String[] args) {
        // Setup base input array view from the video (using Integer wrappers instead of primitive int) [00:00:15]
        Integer[] arr = { 1, 2, 3, 4, 5 };

        // Note: Arrays.asList returns a fixed-size list structure. You can modify elements (set)
        // but adding or removing elements throws an UnsupportedOperationException [00:00:48, 00:01:25].
        List<Integer> arrayList = Arrays.asList(arr);

        // ====================================================================================
        // APPROACH 1: Using Stream.reduce() returning an Optional (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Given an array of integers, write a Java 8 Stream program to multiply all of its
        // elements together sequentially [00:00:07].
        //
        // STRATEGY:
        // Use the terminal reduction method `.reduce((a, b) -> a * b)`. Because no initial identity
        // value is supplied, this variation safely wraps the result inside an `Optional<Integer>`
        // container to safely guard against processing empty lists [00:02:16, 00:03:06].
        // ====================================================================================

        Optional<Integer> approach1Result = arrayList.stream()
                .reduce((a, b) -> a * b); // Continually multiplies elements sequentially [00:02:45]

        System.out.println("Approach 1 (Video Optional Reduction Logic):");
        if (approach1Result.isPresent()) { // Safe validation guard pattern [00:03:30]
            System.out.println("Product = " + approach1Result.get()); // Extract using .get() [00:03:52]
        }
        // Output: Product = 120


        // ====================================================================================
        // APPROACH 2: Using reduce() with an Identity Element (Direct Value Alternative)
        //
        // PROBLEM STATEMENT:
        // Same multiplication goal, but structured to return a primitive/unwrap direct integer
        // without processing or managing an intermediate `Optional` checking layer.
        //
        // STRATEGY:
        // Supply an initial default identity value of `1` into the `.reduce(1, (a, b) -> a * b)`
        // parameters. Providing an identity value shifts the return signature directly to a plain
        // integer type because an empty stream fallback defaults explicitly to the identity constant.
        // ====================================================================================

        int approach2Result = arrayList.stream()
                .reduce(1, (a, b) -> a * b); // Starts calculation with an identity basis of 1

        System.out.println("\nApproach 2 (Alternative Identity-driven Direct Reduction):");
        System.out.println("Product = " + approach2Result);
        // Output: Product = 120
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 36. Given an array of integers, write a Java 8 Stream program to multiply the first and

**Class:** `MultiplyMirrorElements`
**Source:** [`MultiplyMirrorElements.java`](MultiplyMirrorElements.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
====================================================================================
APPROACH 1: Using IntStream.range up to Array Length / 2 (As shown in the video)

PROBLEM STATEMENT:
Given an array of integers, write a Java 8 Stream program to multiply the first and
last element, second and second-to-last element, and so on [00:00:08].

STRATEGY:
1. Generate an IntStream index track from 0 to half of the array's length (arr.length / 2) [00:01:13].
2. Map each index `x` to the product of `arr[x]` and its mirror index `arr[length - x - 1]` [00:01:22].
====================================================================================
Output: [36, 10, 7] (4*9=36, 5*2=10, 1*7=7) [00:00:40]
====================================================================================
APPROACH 2: Alternative Handling Odd-Length Arrays (Robust Modification)

PROBLEM STATEMENT:
Same as above, but built to correctly handle an odd-sized array by carrying the middle
element untouched (multiplying it by itself or leaving it alone) depending on custom logic.

STRATEGY:
By taking the ceiling or using Math.ceil for the range loop, we ensure that if an array
has 7 elements, the 4th element (index 3) is processed safely without an out-of-bounds error.
====================================================================================
Calculate dynamic range range limit: (length + 1) / 2 captures the true middle element
Output: [36, 10, 7, 9] (4*9=36, 5*2=10, 1*7=7, and middle 3*3=9)
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [4, 5, 1, 7, 2, 9]
       |
       v
+----------------------------------------------------------------+
| map(x -> arr[x] * arr[arr.length - x - 1])                     |
| before: [4, 5, 1, 7, 2, 9]                                   |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| boxed()                                                        |
| before: [transform(e0), transform(e1), ...]                  |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| map(x -> oddArr[x] * oddArr[oddArr.length -...)                |
| before: [transform(e0), transform(e1), ...]                  |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| boxed()                                                        |
| before: [transform(e0), transform(e1), ...]                  |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `MultiplyMirrorElements.java`</summary>

```java
package DSA.Coding.streams;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class MultiplyMirrorElements {
    public static void main(String[] args) {
        int[] arr = { 4, 5, 1, 7, 2, 9 }; // Array size: 6 (Even size example) [00:02:06]

        // ====================================================================================
        // APPROACH 1: Using IntStream.range up to Array Length / 2 (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Given an array of integers, write a Java 8 Stream program to multiply the first and
        // last element, second and second-to-last element, and so on [00:00:08].
        //
        // STRATEGY:
        // 1. Generate an IntStream index track from 0 to half of the array's length (arr.length / 2) [00:01:13].
        // 2. Map each index `x` to the product of `arr[x]` and its mirror index `arr[length - x - 1]` [00:01:22].
        // ====================================================================================

        List<Integer> approach1Result = IntStream.range(0, arr.length / 2) // Generates indexes 0, 1, 2 [00:02:32]
                .map(x -> arr[x] * arr[arr.length - x - 1]) // Multiplies matching pairs (e.g., index 0 * index 5) [00:03:13]
                .boxed()
                .collect(Collectors.toList());

        System.out.println("Approach 1 (Video Split-Index Logic):");
        System.out.println(approach1Result);
        // Output: [36, 10, 7] (4*9=36, 5*2=10, 1*7=7) [00:00:40]


        // ====================================================================================
        // APPROACH 2: Alternative Handling Odd-Length Arrays (Robust Modification)
        //
        // PROBLEM STATEMENT:
        // Same as above, but built to correctly handle an odd-sized array by carrying the middle
        // element untouched (multiplying it by itself or leaving it alone) depending on custom logic.
        //
        // STRATEGY:
        // By taking the ceiling or using Math.ceil for the range loop, we ensure that if an array
        // has 7 elements, the 4th element (index 3) is processed safely without an out-of-bounds error.
        // ====================================================================================

        int[] oddArr = { 4, 5, 1, 3, 7, 2, 9 }; // Array size: 7 (Odd size example)

        // Calculate dynamic range range limit: (length + 1) / 2 captures the true middle element
        int loopLimit = (oddArr.length + 1) / 2;

        List<Integer> approach2Result = IntStream.range(0, loopLimit)
                .map(x -> oddArr[x] * oddArr[oddArr.length - x - 1])
                .boxed()
                .collect(Collectors.toList());

        System.out.println("\nApproach 2 (Alternative Odd Array Compatibility Check):");
        System.out.println(approach2Result);
        // Output: [36, 10, 7, 9] (4*9=36, 5*2=10, 1*7=7, and middle 3*3=9)
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 37. Filter out and print only the names of products whose price falls below 100 [00:00:13, 00:00:44].

**Class:** `ProductOperationsStream`
**Source:** [`ProductOperationsStream.java`](ProductOperationsStream.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Mock Product class setup referenced in the video [00:00:06]
Setup initial mock input data mentioned in the video examples [00:01:58, 00:04:45]
====================================================================================
TASK 1: Filter names of products whose price < 100 (As shown in the video)

PROBLEM STATEMENT:
Filter out and print only the names of products whose price falls below 100 [00:00:13, 00:00:44].
====================================================================================
Output: [Lifebuoy, Surf Excel] [00:01:58]
====================================================================================
TASK 2: Create a new list containing products with a reduced price of 20% (As shown in the video)

PROBLEM STATEMENT:
Apply a 20% discount structure to all elements across the dataset [00:00:20, 00:02:05].

CRITICAL NOTE FROM THE VIDEO:
Invoking setters inside a `.map()` block modifies the source elements directly [00:04:07].
Side-effects inside streams alter downstream metrics like averages unless instances are deep-copied [00:04:15, 00:06:25].
====================================================================================
Output logs modified prices: Lifebuoy=16.0, Surf Excel=40.0, Petronics=160.0 [00:04:45]
====================================================================================
TASK 3: Calculate the average price of all products (As shown in the video)

PROBLEM STATEMENT:
Compute the mathematical average price using primitive DoubleStream mappings [00:00:28, 00:05:01].
Note: Calculates based on the modified/discounted values from Task 2 [00:06:25].
====================================================================================
Output: 72.0 (Average of 16, 40, and 160) [00:06:17]
====================================================================================
TASK 4: Find the product with the lowest price (As shown in the video)

PROBLEM STATEMENT:
Use a stream to identify and return the product object with the minimum price value [00:00:36, 00:06:40].
====================================================================================
Output: Product{name='Lifebuoy', price=16.0} [00:08:49]
====================================================================================
ALTERNATIVE IMPROVEMENT: Non-Mutating Discounting Pattern (Safe Best Practice)

STRATEGY:
To preserve original list pricing, create and map into entirely *new* Product instances
inside the map pipeline rather than running mutator side-effects on shared references.
====================================================================================
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [e0, e1, e2, e3]
       |
       v
+----------------------------------------------------------------+
| map(Product::getName)                                          |
| before: [e0, e1, e2, e3]                                     |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| mapToDouble(Product::getPrice)                                 |
| before: [transform(e0), transform(e1), ...]                  |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `ProductOperationsStream.java`</summary>

```java
package DSA.Coding.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ProductOperationsStream {

    // Mock Product class setup referenced in the video [00:00:06]
    static class Product {
        private int id;
        private String name;
        private double price;
        private String category;

        public Product(int id, String name, double price, String category) {
            this.id = id;
            this.name = name;
            this.price = price;
            this.category = category;
        }

        public int getId() { return id; }
        public String getName() { return name; }
        public double getPrice() { return price; }
        public String getCategory() { return category; }
        public void setPrice(double price) { this.price = price; } // [00:03:52]

        @Override
        public String toString() {
            return "Product{name='" + name + "', price=" + price + "}";
        }
    }

    public static void main(String[] args) {
        // Setup initial mock input data mentioned in the video examples [00:01:58, 00:04:45]
        List<Product> productList = new ArrayList<>();
        productList.add(new Product(1, "Lifebuoy", 20.0, "Hygiene"));
        productList.add(new Product(2, "Surf Excel", 50.0, "Laundry"));
        productList.add(new Product(3, "Petronics", 200.0, "Electronics"));

        // ====================================================================================
        // TASK 1: Filter names of products whose price < 100 (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Filter out and print only the names of products whose price falls below 100 [00:00:13, 00:00:44].
        // ====================================================================================

        List<String> filteredNames = productList.stream()
                .filter(p -> p.getPrice() < 100) // Filter criteria [00:00:54]
                .map(Product::getName)          // Extract names [00:01:30]
                .collect(Collectors.toList());

        System.out.println("Task 1 (Filtered Names (< 100)): " + filteredNames);
        // Output: [Lifebuoy, Surf Excel] [00:01:58]


        // ====================================================================================
        // TASK 2: Create a new list containing products with a reduced price of 20% (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Apply a 20% discount structure to all elements across the dataset [00:00:20, 00:02:05].
        //
        // CRITICAL NOTE FROM THE VIDEO:
        // Invoking setters inside a `.map()` block modifies the source elements directly [00:04:07].
        // Side-effects inside streams alter downstream metrics like averages unless instances are deep-copied [00:04:15, 00:06:25].
        // ====================================================================================

        List<Product> discountedProducts = productList.stream()
                .map(p -> {
                    double discountedPrice = p.getPrice() * 0.80; // Multiplies by 0.80 to cut 20% [00:03:23]
                    p.setPrice(discountedPrice);                 // MUTATES base object directly! [00:03:52]
                    return p;
                })
                .collect(Collectors.toList());

        System.out.println("Task 2 (20% Reduced Price List): " + discountedProducts);
        // Output logs modified prices: Lifebuoy=16.0, Surf Excel=40.0, Petronics=160.0 [00:04:45]


        // ====================================================================================
        // TASK 3: Calculate the average price of all products (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Compute the mathematical average price using primitive DoubleStream mappings [00:00:28, 00:05:01].
        // Note: Calculates based on the modified/discounted values from Task 2 [00:06:25].
        // ====================================================================================

        double averagePrice = productList.stream()
                .mapToDouble(Product::getPrice) // Converts object stream to primitive DoubleStream [00:05:28]
                .average()                     // Computes average returning OptionalDouble [00:05:35]
                .orElse(0.0);                  // Safe extraction strategy [00:06:00]

        System.out.println("Task 3 (Average Price): " + averagePrice);
        // Output: 72.0 (Average of 16, 40, and 160) [00:06:17]


        // ====================================================================================
        // TASK 4: Find the product with the lowest price (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Use a stream to identify and return the product object with the minimum price value [00:00:36, 00:06:40].
        // ====================================================================================

        Optional<Product> lowestPricedProduct = productList.stream()
                .min((p1, p2) -> Double.compare(p1.getPrice(), p2.getPrice())); // Comparator pairing [00:07:14, 00:07:39]

        System.out.print("Task 4 (Lowest Priced Product): ");
        if (lowestPricedProduct.isPresent()) {
            System.out.println(lowestPricedProduct.get()); // [00:08:23]
        } else {
            System.out.println("No product found"); // [00:08:32]
        }
        // Output: Product{name='Lifebuoy', price=16.0} [00:08:49]


        // ====================================================================================
        // ALTERNATIVE IMPROVEMENT: Non-Mutating Discounting Pattern (Safe Best Practice)
        //
        // STRATEGY:
        // To preserve original list pricing, create and map into entirely *new* Product instances
        // inside the map pipeline rather than running mutator side-effects on shared references.
        // ====================================================================================

        List<Product> freshProductList = List.of(
                new Product(1, "Lifebuoy", 20.0, "Hygiene"),
                new Product(2, "Surf Excel", 50.0, "Laundry"),
                new Product(3, "Petronics", 200.0, "Electronics")
        );

        List<Product> safelyDiscounted = freshProductList.stream()
                .map(p -> new Product(p.getId(), p.getName(), p.getPrice() * 0.80, p.getCategory())) // Clones safely
                .collect(Collectors.toList());

        System.out.println("\nAlternative (Safe Non-Mutating Implementation):");
        System.out.println("Original 1st Item Price: " + freshProductList.get(0).getPrice()); // Remains 20.0
        System.out.println("Discounted 1st Item Price: " + safelyDiscounted.get(0).getPrice()); // Evaluates 16.0
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 38. Rearrange Numbers

**Class:** `RearrangeNumbers`
**Source:** [`RearrangeNumbers.java`](RearrangeNumbers.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
APPROACH 1: Ascending Order (To find the Lowest Value Combination) [00:01:15]
Convert primitive int values to Integer objects [00:00:46]
Natural sorting order (smallest to largest) [00:00:58]
Output: [2, 3, 4, 5, 172] [00:01:38]
APPROACH 2: Descending Order (To find the Highest Value Combination) [00:01:44]
Convert primitive int values to Integer objects
Sort with reverse order comparator (largest to smallest) [00:01:51]
Output: [172, 5, 4, 3, 2] [00:02:04]
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [172, 3, 2, 5, 4]
       |
       v
+----------------------------------------------------------------+
| sorted()                                                       |
| before: [172, 3, 2, 5, 4]                                    |
| after : [same values in comparator order]                    |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `RearrangeNumbers.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class RearrangeNumbers {
    public static void main(String[] args) {
        int[] arr = { 172, 3, 2, 5, 4 }; // Example input array [00:01:22]

        // APPROACH 1: Ascending Order (To find the Lowest Value Combination) [00:01:15]
        List<Integer> ascendingResult = Arrays.stream(arr)
                // Convert primitive int values to Integer objects [00:00:46]
                .mapToObj(Integer::valueOf)
                // Natural sorting order (smallest to largest) [00:00:58]
                .sorted()
                .collect(Collectors.toList());

        System.out.println("Ascending Order (Lowest): " + ascendingResult);
        // Output: [2, 3, 4, 5, 172] [00:01:38]


        // APPROACH 2: Descending Order (To find the Highest Value Combination) [00:01:44]
        List<Integer> descendingResult = Arrays.stream(arr)
                // Convert primitive int values to Integer objects
                .mapToObj(Integer::valueOf)
                // Sort with reverse order comparator (largest to smallest) [00:01:51]
                .sorted(Collections.reverseOrder())
                .collect(Collectors.toList());

        System.out.println("Descending Order (Highest): " + descendingResult);
        // Output: [172, 5, 4, 3, 2] [00:02:04]
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 39. Remove Duplicates Int Stream

**Class:** `RemoveDuplicatesIntStream`
**Source:** [`RemoveDuplicatesIntStream.java`](RemoveDuplicatesIntStream.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
1. input.chars() creates an IntStream of character code points [00:00:50]
2. .distinct() filters out duplicate integer values [00:01:01]
3. .mapToObj(c -> (char) c) converts the primitive ints back into Character objects [00:01:44]
4. .map(String::valueOf) turns each Character into a String
5. .collect(Collectors.joining()) merges them back into the final string
Output: dacefg (duplicates 'd' and 'a' removed in order) [00:02:07]
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [e0, e1, e2, e3]
       |
       v
+----------------------------------------------------------------+
| distinct()                                                     |
| before: [e0, e1, e2, e3]                                     |
| after : [first occurrence of each value]                     |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| map(String::valueOf)                                           |
| before: [first occurrence of each value]                     |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `RemoveDuplicatesIntStream.java`</summary>

```java
package DSA.Coding.streams;

import java.util.stream.Collectors;

public class RemoveDuplicatesIntStream {
    public static void main(String[] args) {
        String input = "dacefda"; // Example string with repeating 'd' and 'a' [00:00:22]

        // 1. input.chars() creates an IntStream of character code points [00:00:50]
        // 2. .distinct() filters out duplicate integer values [00:01:01]
        // 3. .mapToObj(c -> (char) c) converts the primitive ints back into Character objects [00:01:44]
        // 4. .map(String::valueOf) turns each Character into a String
        // 5. .collect(Collectors.joining()) merges them back into the final string
        String result = input.chars()
                .distinct()
                .mapToObj(c -> (char) c)
                .map(String::valueOf)
                .collect(Collectors.joining());

        // Output: dacefg (duplicates 'd' and 'a' removed in order) [00:02:07]
        System.out.println(result);
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 40. Given a list of strings, write a Java 8 Stream program to remove all non-numeric

**Class:** `RemoveNonNumericCharacters`
**Source:** [`RemoveNonNumericCharacters.java`](RemoveNonNumericCharacters.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Example input list containing alphanumeric strings from the video [00:00:15]
====================================================================================
APPROACH 1: Pre-compiled Regex Pattern Matching (As shown in the video)

PROBLEM STATEMENT:
Given a list of strings, write a Java 8 Stream program to remove all non-numeric
characters from each string, leaving only the digits [00:00:00].

STRATEGY:
1. Compile a regex pattern `[^0-9]` (or `\\D`) which matches any character that is
   NOT a number [00:00:50].
2. Map over each string, apply the matcher, and call `replaceAll("")` to substitute
   all matched non-digit characters with an empty string, effectively removing them [00:01:25, 00:01:55].
====================================================================================
Output: [123, 123, 123] [00:00:21]
====================================================================================
APPROACH 2: Clean Inline String replaceAll API (Simplified Alternative)

PROBLEM STATEMENT:
Same as above, but written in a cleaner, more concise syntax style without needing
an explicit external `Pattern` instance structure.

STRATEGY:
Use the native `String.replaceAll(regex, replacement)` directly inside the map lambda.
The regex `\\D` represents any non-digit character shortcut in Java regex formatting.
====================================================================================
Output: [123, 123, 123]
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  ["abc123", "a1b2c3", "123abc"]
       |
       v
+----------------------------------------------------------------+
| no chain was detected; inspect the source expression above    |
+----------------------------------------------------------------+
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `RemoveNonNumericCharacters.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class RemoveNonNumericCharacters {
    public static void main(String[] args) {
        // Example input list containing alphanumeric strings from the video [00:00:15]
        List<String> list = Arrays.asList("abc123", "a1b2c3", "123abc");

        // ====================================================================================
        // APPROACH 1: Pre-compiled Regex Pattern Matching (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Given a list of strings, write a Java 8 Stream program to remove all non-numeric
        // characters from each string, leaving only the digits [00:00:00].
        //
        // STRATEGY:
        // 1. Compile a regex pattern `[^0-9]` (or `\\D`) which matches any character that is
        //    NOT a number [00:00:50].
        // 2. Map over each string, apply the matcher, and call `replaceAll("")` to substitute
        //    all matched non-digit characters with an empty string, effectively removing them [00:01:25, 00:01:55].
        // ====================================================================================

        Pattern pattern = Pattern.compile("[^0-9]"); // Matches any character that is NOT a digit [00:00:50]

        List<String> approach1Result = list.stream()
                .map(str -> pattern.matcher(str).replaceAll("")) // Replaces non-numeric matching entries with empty string [00:01:25]
                .collect(Collectors.toList());

        System.out.println("Approach 1 (Video Pattern Matcher Logic):");
        System.out.println(approach1Result);
        // Output: [123, 123, 123] [00:00:21]


        // ====================================================================================
        // APPROACH 2: Clean Inline String replaceAll API (Simplified Alternative)
        //
        // PROBLEM STATEMENT:
        // Same as above, but written in a cleaner, more concise syntax style without needing
        // an explicit external `Pattern` instance structure.
        //
        // STRATEGY:
        // Use the native `String.replaceAll(regex, replacement)` directly inside the map lambda.
        // The regex `\\D` represents any non-digit character shortcut in Java regex formatting.
        // ====================================================================================

        List<String> approach2Result = list.stream()
                .map(str -> str.replaceAll("\\D", "")) // \\D matches any character that is NOT a digit
                .collect(Collectors.toList());

        System.out.println("\nApproach 2 (Alternative Inline String replaceAll):");
        System.out.println(approach2Result);
        // Output: [123, 123, 123]
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 41. Second Highest Length Word

**Class:** `SecondHighestLengthWord`
**Source:** [`SecondHighestLengthWord.java`](SecondHighestLengthWord.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
APPROACH 1: Finding the Longest Word (using skip(0))
Sort by length in descending order
Skip 0 elements, keeping the absolute maximum length word at index 0
Output: learning (length: 8)
APPROACH 2: Finding the Second Longest Word (using skip(1))
Sort by length in descending order [00:00:35]
Skip the first element (the highest length word: "learning") [00:01:18]
Retrieve the next element in the pipeline [00:01:24]
Output: streams (length: 7) [00:02:07]
BONUS: Dynamic 'Nth' Longest Word
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "learning"

index : 0 1 2 3 4 5 6 7
value : l e a r n i n g
```

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [e0, e1, e2, e3]
       |
       v
+----------------------------------------------------------------+
| skip(0)                                                        |
| before: [e0, e1, e2, e3]                                     |
| after : [values after first n]                               |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| findFirst()                                                    |
| before: [values after first n]                               |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| skip(1)                                                        |
| before: [terminal result / side effect]                      |
| after : [values after first n]                               |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| findFirst()                                                    |
| before: [values after first n]                               |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| skip(n - 1)                                                    |
| before: [terminal result / side effect]                      |
| after : [values after first n]                               |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| findFirst()                                                    |
| before: [values after first n]                               |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `SecondHighestLengthWord.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.Comparator;

public class SecondHighestLengthWord {
    public static void main(String[] args) {
        String sentence = "I am learning Java 8 streams API"; // Example sentence

        // APPROACH 1: Finding the Longest Word (using skip(0))
        String longestWord = Arrays.stream(sentence.split(" "))
                // Sort by length in descending order
                .sorted(Comparator.comparing(String::length).reversed())
                // Skip 0 elements, keeping the absolute maximum length word at index 0
                .skip(0)
                .findFirst()
                .orElse(""); // Safely handles empty results instead of using naked .get()

        // Output: learning (length: 8)
        System.out.println("Longest word: " + longestWord);


        // APPROACH 2: Finding the Second Longest Word (using skip(1))
        String secondLongestWord = Arrays.stream(sentence.split(" "))
                // Sort by length in descending order [00:00:35]
                .sorted(Comparator.comparing(String::length).reversed())
                // Skip the first element (the highest length word: "learning") [00:01:18]
                .skip(1)
                // Retrieve the next element in the pipeline [00:01:24]
                .findFirst()
                .orElse("");

        // Output: streams (length: 7) [00:02:07]
        System.out.println("Second longest word: " + secondLongestWord);


        // BONUS: Dynamic 'Nth' Longest Word
        int n = 3; // To find the 3rd longest word ("streams" -> "learning" -> "Java"/"stream")
        String nthLongestWord = Arrays.stream(sentence.split(" "))
                .sorted(Comparator.comparing(String::length).reversed())
                .skip(n - 1) // Skips the first (n-1) elements to arrive at the nth element [00:02:20]
                .findFirst()
                .orElse("");

        System.out.println(n + "rd longest word: " + nthLongestWord);
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 42. Second Highest Word Length

**Class:** `SecondHighestWordLength`
**Source:** [`SecondHighestWordLength.java`](SecondHighestWordLength.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
APPROACH 1: Get the exact length of the second longest word (As shown in video)
Map each word to its integer length value [00:00:31]
Sort the lengths in descending order [00:00:38]
Skip the maximum length element (8) to target the second highest [00:01:38]
Retrieve the next remaining value in the pipeline [00:00:55]
Safely extract the primitive int value from the Optional [00:01:02]
Output: 7 (Matches the length of "streams") [00:01:20]
APPROACH 2: Alternative using mapToInt (More optimal memory footprint)
This avoids boxing to Integer objects and works directly with primitive IntStream
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "streams"

index : 0 1 2 3 4 5 6
value : s t r e a m s
```

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [e0, e1, e2, e3]
       |
       v
+----------------------------------------------------------------+
| map(String::length)                                            |
| before: [e0, e1, e2, e3]                                     |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| skip(1)                                                        |
| before: [transform(e0), transform(e1), ...]                  |
| after : [values after first n]                               |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| findFirst()                                                    |
| before: [values after first n]                               |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| mapToInt(String::length)                                       |
| before: [terminal result / side effect]                      |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| boxed()                                                        |
| before: [transform(e0), transform(e1), ...]                  |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| skip(1)                                                        |
| before: [transform(e0), transform(e1), ...]                  |
| after : [values after first n]                               |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| findFirst()                                                    |
| before: [values after first n]                               |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `SecondHighestWordLength.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.Comparator;

public class SecondHighestWordLength {
    public static void main(String[] args) {
        String sentence = "I am learning Java 8 streams API"; // Example sentence

        // APPROACH 1: Get the exact length of the second longest word (As shown in video)
        int secondHighestLength = Arrays.stream(sentence.split(" "))
                // Map each word to its integer length value [00:00:31]
                .map(String::length)
                // Sort the lengths in descending order [00:00:38]
                .sorted(Comparator.reverseOrder())
                // Skip the maximum length element (8) to target the second highest [00:01:38]
                .skip(1)
                // Retrieve the next remaining value in the pipeline [00:00:55]
                .findFirst()
                // Safely extract the primitive int value from the Optional [00:01:02]
                .orElse(0);

        // Output: 7 (Matches the length of "streams") [00:01:20]
        System.out.println("Second highest word length: " + secondHighestLength);


        // APPROACH 2: Alternative using mapToInt (More optimal memory footprint)
        // This avoids boxing to Integer objects and works directly with primitive IntStream
        int secondHighestLengthOptimal = Arrays.stream(sentence.split(" "))
                .mapToInt(String::length)
                .boxed() // Boxed to apply object-based Comparator.reverseOrder()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElse(0);

        System.out.println("Second highest word length (Optimal): " + secondHighestLengthOptimal);
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 43. Separate Even Odd

**Class:** `SeparateEvenOdd`
**Source:** [`SeparateEvenOdd.java`](SeparateEvenOdd.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Step 1: Convert primitive int[] to List<Integer> using boxed() [00:00:33]
APPROACH 1: Grouping by criteria resulting in a Map<Boolean, List<Integer>> [00:01:28]
Key 'true' holds even numbers, key 'false' holds odd numbers [00:02:38]
Output: {false=[1, 3, 5, 7, 9], true=[2, 4, 6, 8]}
APPROACH 2: Extracting only the List values (Flattening out the Map keys) [00:03:00]
Output: [[1, 3, 5, 7, 9], [2, 4, 6, 8]]
APPROACH 3: Using Collectors.partitioningBy(...) [00:04:34]
A specialized variation of groupingBy tailored for Boolean operations
Output: {false=[1, 3, 5, 7, 9], true=[2, 4, 6, 8]}
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [1, 2, 3, 4, 5, 6, 7, 8, 9]
       |
       v
+----------------------------------------------------------------+
| boxed()                                                        |
| before: [1, 2, 3, 4, 5, 6, 7, 8, 9]                          |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| map(Map.Entry::getValue)                                       |
| before: [transform(e0), transform(e1), ...]                  |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `SeparateEvenOdd.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SeparateEvenOdd {
    public static void main(String[] args) {
        int[] rawArray = {1, 2, 3, 4, 5, 6, 7, 8, 9};

        // Step 1: Convert primitive int[] to List<Integer> using boxed() [00:00:33]
        List<Integer> list = Arrays.stream(rawArray)
                .boxed()
                .collect(Collectors.toList());


        // APPROACH 1: Grouping by criteria resulting in a Map<Boolean, List<Integer>> [00:01:28]
        // Key 'true' holds even numbers, key 'false' holds odd numbers [00:02:38]
        Map<Boolean, List<Integer>> groupedMap = list.stream()
                .collect(Collectors.groupingBy(num -> num % 2 == 0)); // Uses a Function [00:05:00]

        System.out.println("Approach 1 Map: " + groupedMap);
        // Output: {false=[1, 3, 5, 7, 9], true=[2, 4, 6, 8]}


        // APPROACH 2: Extracting only the List values (Flattening out the Map keys) [00:03:00]
        List<List<Integer>> separatedLists = list.stream()
                .collect(Collectors.groupingBy(num -> num % 2 == 0))
                .entrySet()
                .stream()
                .map(Map.Entry::getValue) // Bypasses the Boolean keys, taking only the values [00:03:33]
                .collect(Collectors.toList());

        System.out.println("Approach 2 Flattened List: " + separatedLists);
        // Output: [[1, 3, 5, 7, 9], [2, 4, 6, 8]]


        // APPROACH 3: Using Collectors.partitioningBy(...) [00:04:34]
        // A specialized variation of groupingBy tailored for Boolean operations
        Map<Boolean, List<Integer>> partitionedMap = list.stream()
                .collect(Collectors.partitioningBy(num -> num % 2 == 0)); // Uses a Predicate [00:05:00]

        System.out.println("Approach 3 Partitioned Map: " + partitionedMap);
        // Output: {false=[1, 3, 5, 7, 9], true=[2, 4, 6, 8]}
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 44. Given a list of integers, convert it to a new list containing the squares of each element

**Class:** `SquareIntegerElements`
**Source:** [`SquareIntegerElements.java`](SquareIntegerElements.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
====================================================================================
APPROACH 1: Using Stream.map() for Transformation (As shown in the video)

PROBLEM STATEMENT:
Given a list of integers, convert it to a new list containing the squares of each element
using Java 8 Streams [00:00:08].

STRATEGY:
Invoke the `.map(x -> x * x)` operation [00:00:26]. `map()` is an intermediate operation
that transforms elements while preserving stream immutability (the original list remains unchanged) [00:01:18, 00:01:45].
====================================================================================
Output: [16, 25, 1, 49, 4, 81]
====================================================================================
APPROACH 2: Alternative using mapToInt() (Performance Optimized)

PROBLEM STATEMENT:
Same as above, but optimized for compute-heavy workloads or mathematical calculations.

STRATEGY:
Instead of processing object streams (`Stream<Integer>`), map values down to a primitive
`IntStream` via `mapToInt`. This executes the squaring math directly on raw primitives,
bypassing the wrapper object unboxing/autoboxing overhead.
====================================================================================
Output: [16, 25, 1, 49, 4, 81]
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [4, 5, 1, 7, 2, 9]
       |
       v
+----------------------------------------------------------------+
| map(x -> x * x)                                                |
| before: [4, 5, 1, 7, 2, 9]                                   |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| mapToInt(Integer::intValue)                                    |
| before: [transform(e0), transform(e1), ...]                  |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| map(x -> x * x)                                                |
| before: [transform(e0), transform(e1), ...]                  |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| boxed()                                                        |
| before: [transform(e0), transform(e1), ...]                  |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `SquareIntegerElements.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SquareIntegerElements {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(4, 5, 1, 7, 2, 9); // Example input list

        // ====================================================================================
        // APPROACH 1: Using Stream.map() for Transformation (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Given a list of integers, convert it to a new list containing the squares of each element
        // using Java 8 Streams [00:00:08].
        //
        // STRATEGY:
        // Invoke the `.map(x -> x * x)` operation [00:00:26]. `map()` is an intermediate operation
        // that transforms elements while preserving stream immutability (the original list remains unchanged) [00:01:18, 00:01:45].
        // ====================================================================================

        List<Integer> approach1Result = list.stream()
                .map(x -> x * x) // Map logic: Multiplies each number by itself to compute the square [00:00:34]
                .collect(Collectors.toList());

        System.out.println("Approach 1 (Video map Transformation):");
        System.out.println(approach1Result);
        // Output: [16, 25, 1, 49, 4, 81]


        // ====================================================================================
        // APPROACH 2: Alternative using mapToInt() (Performance Optimized)
        //
        // PROBLEM STATEMENT:
        // Same as above, but optimized for compute-heavy workloads or mathematical calculations.
        //
        // STRATEGY:
        // Instead of processing object streams (`Stream<Integer>`), map values down to a primitive
        // `IntStream` via `mapToInt`. This executes the squaring math directly on raw primitives,
        // bypassing the wrapper object unboxing/autoboxing overhead.
        // ====================================================================================

        List<Integer> approach2Result = list.stream()
                .mapToInt(Integer::intValue) // Unbox objects to primitives
                .map(x -> x * x)            // Square operation directly on primitives
                .boxed()                     // Box back to Integer to collect into a List
                .collect(Collectors.toList());

        System.out.println("\nApproach 2 (Alternative mapToInt Optimization):");
        System.out.println(approach2Result);
        // Output: [16, 25, 1, 49, 4, 81]
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 45. Given a list of integers, convert it to a new list containing the squares of each element

**Class:** `SquareIntegersTheory`
**Source:** [`SquareIntegersTheory.java`](SquareIntegersTheory.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
====================================================================================
APPROACH 1: Using Stream.map() for Transformation (As shown in the video)

PROBLEM STATEMENT:
Given a list of integers, convert it to a new list containing the squares of each element
using Java 8 Streams [00:00:08].

CORE CONCEPTS DISCUSSED IN THIS THEORY VIDEO:
1. Transformation: `map()` changes the form of the elements (e.g., matching a string to its length) [00:01:18].
2. Immutability: A new stream is created without mutating the original source collection [00:01:45].
3. Conciseness: Avoids boilerplate external loop code blocks [00:02:00].
4. Pipeline Processing: Enables chaining multiple complex data operations smoothly [00:02:21].
5. Parallel Processing friendliness: Simplifies scaling up execution on large datasets [00:02:37].
====================================================================================
Output: [16, 25, 1, 49, 4, 81]
====================================================================================
APPROACH 2: Alternative using Primitive IntStream.map()

PROBLEM STATEMENT:
Same transformation logic but explicitly focused on optimizing the mathematical operation.

STRATEGY:
Downcast to a primitive IntStream using mapToInt to calculate calculations on unboxed values,
then box back up to generate the final list container.
====================================================================================
Output: [16, 25, 1, 49, 4, 81]
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [4, 5, 1, 7, 2, 9]
       |
       v
+----------------------------------------------------------------+
| map(x -> x * x)                                                |
| before: [4, 5, 1, 7, 2, 9]                                   |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| mapToInt(Integer::intValue)                                    |
| before: [transform(e0), transform(e1), ...]                  |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| map(x -> x * x)                                                |
| before: [transform(e0), transform(e1), ...]                  |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| boxed()                                                        |
| before: [transform(e0), transform(e1), ...]                  |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `SquareIntegersTheory.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SquareIntegersTheory {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(4, 5, 1, 7, 2, 9);

        // ====================================================================================
        // APPROACH 1: Using Stream.map() for Transformation (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Given a list of integers, convert it to a new list containing the squares of each element
        // using Java 8 Streams [00:00:08].
        //
        // CORE CONCEPTS DISCUSSED IN THIS THEORY VIDEO:
        // 1. Transformation: `map()` changes the form of the elements (e.g., matching a string to its length) [00:01:18].
        // 2. Immutability: A new stream is created without mutating the original source collection [00:01:45].
        // 3. Conciseness: Avoids boilerplate external loop code blocks [00:02:00].
        // 4. Pipeline Processing: Enables chaining multiple complex data operations smoothly [00:02:21].
        // 5. Parallel Processing friendliness: Simplifies scaling up execution on large datasets [00:02:37].
        // ====================================================================================

        List<Integer> approach1Result = list.stream()
                .map(x -> x * x) // Map logic: Transforms the values into their squares [00:00:34]
                .collect(Collectors.toList());

        System.out.println("Approach 1 (Video Map Logic):");
        System.out.println(approach1Result);
        // Output: [16, 25, 1, 49, 4, 81]


        // ====================================================================================
        // APPROACH 2: Alternative using Primitive IntStream.map()
        //
        // PROBLEM STATEMENT:
        // Same transformation logic but explicitly focused on optimizing the mathematical operation.
        //
        // STRATEGY:
        // Downcast to a primitive IntStream using mapToInt to calculate calculations on unboxed values,
        // then box back up to generate the final list container.
        // ====================================================================================

        List<Integer> approach2Result = list.stream()
                .mapToInt(Integer::intValue)
                .map(x -> x * x)
                .boxed()
                .collect(Collectors.toList());

        System.out.println("\nApproach 2 (Alternative Primitive Math Optimization):");
        System.out.println(approach2Result);
        // Output: [16, 25, 1, 49, 4, 81]
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 46. Streams cannot be reused once consumed

**Class:** `StreamReuseTheory`
**Source:** [`StreamReuseTheory.java`](StreamReuseTheory.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
====================================================================================
THE PROBLEM: Streams cannot be reused once consumed

PROBLEM STATEMENT:
Can we reuse a stream in Java 8? What happens if we try, and how can we circumvent it [00:00:00]?

CORE CONCEPTS DISCUSSED IN THIS VIDEO:
1. Single Consumption: Streams are designed to be consumed only once. Once a terminal
   operation (like forEach, collect, count, or reduce) is invoked, the stream is closed [00:00:14].
2. IllegalStateException: Attempting to reuse an operated-upon stream throws an
   `IllegalStateException: stream has already been operated upon or closed` [00:00:24, 00:02:16].
====================================================================================
====================================================================================
APPROACH 1: Using a Supplier Interface to "Reuse" Streams (As shown in the video)

STRATEGY:
Wrap the stream creation logic inside a functional interface called a `Supplier<Stream<T>>` [00:00:47, 00:03:03].
Each time `.get()` is called on the supplier, it cleanly constructs and outputs a fresh, unconsumed
stream pipeline on demand, seamlessly avoiding reuse conflicts [00:03:27, 00:03:35].
====================================================================================
Define a stream supplier that constructs a new stream copy every time .get() is invoked [00:03:03]
Consumption 1
Consumption 2
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "Reuse"

index : 0 1 2 3 4
value : R e u s e
```

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  ["Dark", "Narcos", "Suits"]
       |
       v
+----------------------------------------------------------------+
| forEach(System.out::println)                                   |
| before: ["Dark", "Narcos", "Suits"]                          |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| count()                                                        |
| before: [terminal result / side effect]                      |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| forEach(System.out::println)                                   |
| before: [terminal result / side effect]                      |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| count()                                                        |
| before: [terminal result / side effect]                      |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `StreamReuseTheory.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class StreamReuseTheory {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Dark", "Narcos", "Suits");

        // ====================================================================================
        // THE PROBLEM: Streams cannot be reused once consumed
        //
        // PROBLEM STATEMENT:
        // Can we reuse a stream in Java 8? What happens if we try, and how can we circumvent it [00:00:00]?
        //
        // CORE CONCEPTS DISCUSSED IN THIS VIDEO:
        // 1. Single Consumption: Streams are designed to be consumed only once. Once a terminal
        //    operation (like forEach, collect, count, or reduce) is invoked, the stream is closed [00:00:14].
        // 2. IllegalStateException: Attempting to reuse an operated-upon stream throws an
        //    `IllegalStateException: stream has already been operated upon or closed` [00:00:24, 00:02:16].
        // ====================================================================================

        Stream<String> nameStream = list.stream();
        nameStream.forEach(System.out::println); // First consumption works fine [00:01:28]

        try {
            long count = nameStream.count(); // Second consumption attempts reuse [00:01:54]
            System.out.println("Count: " + count);
        } catch (IllegalStateException e) {
            System.out.println("\n[Expected Exception Captured]:");
            System.out.println(e.getMessage()); // Throws "stream has already been operated upon or closed" [00:02:16]
        }


        // ====================================================================================
        // APPROACH 1: Using a Supplier Interface to "Reuse" Streams (As shown in the video)
        //
        // STRATEGY:
        // Wrap the stream creation logic inside a functional interface called a `Supplier<Stream<T>>` [00:00:47, 00:03:03].
        // Each time `.get()` is called on the supplier, it cleanly constructs and outputs a fresh, unconsumed
        // stream pipeline on demand, seamlessly avoiding reuse conflicts [00:03:27, 00:03:35].
        // ====================================================================================

        System.out.println("\nApproach 1 (Video Supplier Wrapper Pattern):");

        // Define a stream supplier that constructs a new stream copy every time .get() is invoked [00:03:03]
        Supplier<Stream<String>> streamSupplier = () -> list.stream();

        // Consumption 1
        streamSupplier.get().forEach(System.out::println); // Evaluates a new stream copy via get() [00:03:27]

        // Consumption 2
        long totalCount = streamSupplier.get().count(); // Evaluates another fresh stream copy via get() [00:03:35]
        System.out.println("Total Element Count via Supplier = " + totalCount);
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 47. Given a main string, print the absolute count of occurrences of a particular substring

**Class:** `SubstringCountStream`
**Source:** [`SubstringCountStream.java`](SubstringCountStream.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Setup initial input scenarios matching the video context [00:00:14, 00:01:48]
====================================================================================
APPROACH 1: Using IntStream.range() and string.substring() windowing (As shown in the video)

PROBLEM STATEMENT:
Given a main string, print the absolute count of occurrences of a particular substring
using the Java 8 Stream API [00:00:07].

STRATEGY:
1. Calculate safe execution upper bounds using `str.length() - target.length() + 1`.
   *Note: The video calculates this dynamically as `len - (patternLength - 1)` to prevent
   IndexOutOfBoundsExceptions while extracting characters downstream [00:00:41, 00:02:05].
2. Generate starting index frames using `IntStream.range(0, dynamicEndBound)` [00:00:30].
3. Extract the moving sliding window chunks using `str.substring(x, x + target.length())` [00:01:08, 00:01:21].
4. Verify structural matching configurations via `.filter(sub -> sub.equals(target))` [00:01:21].
5. Aggregate aggregate matches terminal counts via `.count()` [00:01:32].
====================================================================================
Test Scenario A: "bybirdiebyby" searching for "by" -> Expects 3 [00:00:14]
Test Scenario B: "XOXObirdie" searching for "XO" -> Expects 2 [00:01:48]
====================================================================================
APPROACH 2: Declarative Regular Expression Split (Alternative Best Practice)

PROBLEM STATEMENT:
Same calculation metrics, but utilizing declarative string splits instead of tracking
index indices calculations which can accidentally trigger off-by-one pointer errors.

STRATEGY:
By appending a trailing placeholder symbol and splitting by the target token, the
calculation matches `splitArray.length - 1`. This provides an elegant non-indexed
shortcut strategy for distinct matching boundaries.
====================================================================================
Append dummy character to ensure trailing targets aren't dropped by default split actions
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "bybirdiebyby"

index :  0  1  2  3  4  5  6  7  8  9 10 11
value : b y b i r d i e b y b y
```

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [e0, e1, e2, e3]
       |
       v
+----------------------------------------------------------------+
| count()                                                        |
| before: [e0, e1, e2, e3]                                     |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| count()                                                        |
| before: [terminal result / side effect]                      |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `SubstringCountStream.java`</summary>

```java
package DSA.Coding.streams;

import java.util.stream.IntStream;

public class SubstringCountStream {
    public static void main(String[] args) {
        // Setup initial input scenarios matching the video context [00:00:14, 00:01:48]
        String str1 = "bybirdiebyby";
        String target1 = "by"; // Video first checks "by" but later tests length-2/length-3 scenarios [00:00:07, 00:01:57]

        String str2 = "XOXObirdie";
        String target2 = "XO";

        // ====================================================================================
        // APPROACH 1: Using IntStream.range() and string.substring() windowing (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Given a main string, print the absolute count of occurrences of a particular substring
        // using the Java 8 Stream API [00:00:07].
        //
        // STRATEGY:
        // 1. Calculate safe execution upper bounds using `str.length() - target.length() + 1`.
        //    *Note: The video calculates this dynamically as `len - (patternLength - 1)` to prevent
        //    IndexOutOfBoundsExceptions while extracting characters downstream [00:00:41, 00:02:05].
        // 2. Generate starting index frames using `IntStream.range(0, dynamicEndBound)` [00:00:30].
        // 3. Extract the moving sliding window chunks using `str.substring(x, x + target.length())` [00:01:08, 00:01:21].
        // 4. Verify structural matching configurations via `.filter(sub -> sub.equals(target))` [00:01:21].
        // 5. Aggregate aggregate matches terminal counts via `.count()` [00:01:32].
        // ====================================================================================

        // Test Scenario A: "bybirdiebyby" searching for "by" -> Expects 3 [00:00:14]
        long count1 = IntStream.range(0, str1.length() - target1.length() + 1) // Safeguards index bounds [00:00:41]
                .filter(i -> str1.substring(i, i + target1.length()).equals(target1)) // Extracts & evaluates chunks [00:01:21]
                .count(); // Terminal reduction count [00:01:32]

        System.out.println("Approach 1 (Video IntStream Windowing Logic):");
        System.out.println("Count of '" + target1 + "' in '" + str1 + "' = " + count1);


        // Test Scenario B: "XOXObirdie" searching for "XO" -> Expects 2 [00:01:48]
        long count2 = IntStream.range(0, str2.length() - target2.length() + 1)
                .filter(i -> str2.substring(i, i + target2.length()).equals(target2))
                .count();

        System.out.println("Count of '" + target2 + "' in '" + str2 + "' = " + count2);


        // ====================================================================================
        // APPROACH 2: Declarative Regular Expression Split (Alternative Best Practice)
        //
        // PROBLEM STATEMENT:
        // Same calculation metrics, but utilizing declarative string splits instead of tracking
        // index indices calculations which can accidentally trigger off-by-one pointer errors.
        //
        // STRATEGY:
        // By appending a trailing placeholder symbol and splitting by the target token, the
        // calculation matches `splitArray.length - 1`. This provides an elegant non-indexed
        // shortcut strategy for distinct matching boundaries.
        // ====================================================================================

        System.out.println("\nApproach 2 (Alternative Declarative Regex Splitting):");
        System.out.println("Count of 'by': " + countSubstringRegex(str1, target1));
        System.out.println("Count of 'XO': " + countSubstringRegex(str2, target2));
    }

    private static int countSubstringRegex(String text, String target) {
        if (text == null || target == null || target.isEmpty()) return 0;
        // Append dummy character to ensure trailing targets aren't dropped by default split actions
        String wrapped = text + "_";
        return wrapped.split(target, -1).length - 1;
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 48. Given a list of integers, find the sum of all elements using Java 8 Streams [00:00:14].

**Class:** `SumOfElements`
**Source:** [`SumOfElements.java`](SumOfElements.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
====================================================================================
APPROACH 1: Using mapToInt() and sum() (As shown in the video)

PROBLEM STATEMENT:
Given a list of integers, find the sum of all elements using Java 8 Streams [00:00:14].

STRATEGY:
Convert the object stream (`Stream<Integer>`) to a primitive `IntStream` using `mapToInt` [00:00:38].
This avoids the overhead of autoboxing and unboxing wrapper types, making it highly
performant and memory-efficient for arithmetic operations [00:02:14, 00:02:22].
====================================================================================
====================================================================================
APPROACH 2: Alternative using reduce()

PROBLEM STATEMENT:
Same as above, but achieved using standard functional reduction metrics without unboxing
down to a primitive stream.

STRATEGY:
Accumulate elements iteratively via a binary accumulator function.
The identity element is 0, and the collector maps combinations to `(a, b) -> a + b` or `Integer::sum`.
====================================================================================
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [4, 5, 1, 7, 2, 9]
       |
       v
+----------------------------------------------------------------+
| mapToInt(Integer::intValue)                                    |
| before: [4, 5, 1, 7, 2, 9]                                   |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| reduce(0, Integer::sum)                                        |
| before: [transform(e0), transform(e1), ...]                  |
| after : [terminal result / side effect]                      |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `SumOfElements.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.List;

public class SumOfElements {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(4, 5, 1, 7, 2, 9); // Example input list

        // ====================================================================================
        // APPROACH 1: Using mapToInt() and sum() (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Given a list of integers, find the sum of all elements using Java 8 Streams [00:00:14].
        //
        // STRATEGY:
        // Convert the object stream (`Stream<Integer>`) to a primitive `IntStream` using `mapToInt` [00:00:38].
        // This avoids the overhead of autoboxing and unboxing wrapper types, making it highly
        // performant and memory-efficient for arithmetic operations [00:02:14, 00:02:22].
        // ====================================================================================

        int approach1Result = list.stream()
                .mapToInt(Integer::intValue) // Unboxes Integer objects to primitive ints [00:01:15]
                .sum(); // Invokes the optimized primitive summation collector [00:01:31]

        System.out.println("Approach 1 (Video mapToInt Logic):");
        System.out.println("Sum = " + approach1Result); // Output: 28


        // ====================================================================================
        // APPROACH 2: Alternative using reduce()
        //
        // PROBLEM STATEMENT:
        // Same as above, but achieved using standard functional reduction metrics without unboxing
        // down to a primitive stream.
        //
        // STRATEGY:
        // Accumulate elements iteratively via a binary accumulator function.
        // The identity element is 0, and the collector maps combinations to `(a, b) -> a + b` or `Integer::sum`.
        // ====================================================================================

        int approach2Result = list.stream()
                .reduce(0, Integer::sum); // Identity accumulator reduction fallback

        System.out.println("\nApproach 2 (Alternative reduce Logic):");
        System.out.println("Sum = " + approach2Result); // Output: 28
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 49. Transform a stream of Person objects into a single combined string consisting of all

**Class:** `TransformPersonToString`
**Source:** [`TransformPersonToString.java`](TransformPersonToString.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Mock Person class setup referenced in the video [00:00:15]
Setup input mock list of Person objects [00:00:49]
====================================================================================
APPROACH 1: Using a Custom Collector via Collector.of() (As shown in the video)

PROBLEM STATEMENT:
Transform a stream of Person objects into a single combined string consisting of all
names in uppercase, separated by a pipe character '|' [00:00:00].

STRATEGY:
Create a custom collector using `Collector.of(...)` passing the 4 core lifecycle functions [00:00:57, 00:01:48]:
1. Supplier: Creates a new internal accumulator state `() -> new StringJoiner("|")` [00:02:17].
2. Accumulator: Processes each `Person`, mapping name to uppercase and adding it to the Joiner [00:02:53].
3. Combiner: Merges two distinct StringJoiners together during parallel execution [00:03:50].
4. Finisher: Maps the accumulated container to the final String result via `StringJoiner::toString` [00:04:04].
====================================================================================
Output: SAM|ADAM|PETER [00:00:24]
====================================================================================
APPROACH 2: Idiomatic/Standard Pipeline Transformation (Optimal Alternative)

PROBLEM STATEMENT:
Same as above, but written using standard pre-built Java 8 pipeline operations instead
of writing custom structural collector components.

STRATEGY:
1. Extract the name string fields from the object structure via `.map(Person::getName)`.
2. Transform strings into upper letters using `.map(String::toUpperCase)`.
3. Combine them using the built-in `Collectors.joining("|")` string join mechanism.
====================================================================================
Output: SAM|ADAM|PETER
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [e0, e1, e2, e3]
       |
       v
+----------------------------------------------------------------+
| collect(personCollector)                                       |
| before: [e0, e1, e2, e3]                                     |
| after : [materialized result]                                |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| map(Person::getName)                                           |
| before: [materialized result]                                |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| map(String::toUpperCase)                                       |
| before: [transform(e0), transform(e1), ...]                  |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `TransformPersonToString.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.List;
import java.util.StringJoiner;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class TransformPersonToString {

    // Mock Person class setup referenced in the video [00:00:15]
    static class Person {
        private String name;
        private int age;

        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public String getName() { return name; }
        public int getAge() { return age; }
    }

    public static void main(String[] args) {
        // Setup input mock list of Person objects [00:00:49]
        List<Person> persons = Arrays.asList(
                new Person("Sam", 20),
                new Person("Adam", 25),
                new Person("Peter", 30)
        );

        // ====================================================================================
        // APPROACH 1: Using a Custom Collector via Collector.of() (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Transform a stream of Person objects into a single combined string consisting of all
        // names in uppercase, separated by a pipe character '|' [00:00:00].
        //
        // STRATEGY:
        // Create a custom collector using `Collector.of(...)` passing the 4 core lifecycle functions [00:00:57, 00:01:48]:
        // 1. Supplier: Creates a new internal accumulator state `() -> new StringJoiner("|")` [00:02:17].
        // 2. Accumulator: Processes each `Person`, mapping name to uppercase and adding it to the Joiner [00:02:53].
        // 3. Combiner: Merges two distinct StringJoiners together during parallel execution [00:03:50].
        // 4. Finisher: Maps the accumulated container to the final String result via `StringJoiner::toString` [00:04:04].
        // ====================================================================================

        Collector<Person, StringJoiner, String> personCollector = Collector.of(
                () -> new StringJoiner("|"),                                   // Supplier [00:02:17]
                (j, p) -> j.add(p.getName().toUpperCase()),                     // Accumulator [00:02:53]
                (j1, j2) -> j1.merge(j2),                                      // Combiner [00:03:50]
                StringJoiner::toString                                         // Finisher [00:04:04]
        );

        String approach1Result = persons.stream()
                .collect(personCollector); // Evaluates using our custom dynamic collector structure [00:05:08]

        System.out.println("Approach 1 (Video Custom Collector.of Logic):");
        System.out.println(approach1Result);
        // Output: SAM|ADAM|PETER [00:00:24]


        // ====================================================================================
        // APPROACH 2: Idiomatic/Standard Pipeline Transformation (Optimal Alternative)
        //
        // PROBLEM STATEMENT:
        // Same as above, but written using standard pre-built Java 8 pipeline operations instead
        // of writing custom structural collector components.
        //
        // STRATEGY:
        // 1. Extract the name string fields from the object structure via `.map(Person::getName)`.
        // 2. Transform strings into upper letters using `.map(String::toUpperCase)`.
        // 3. Combine them using the built-in `Collectors.joining("|")` string join mechanism.
        // ====================================================================================

        String approach2Result = persons.stream()
                .map(Person::getName)            // Transmute stream of objects into stream of name strings
                .map(String::toUpperCase)        // Modify text characters to uppercase
                .collect(Collectors.joining("|")); // Joins elements linearly using the pipe delimiter

        System.out.println("\nApproach 2 (Alternative Standard Map + Joining Pattern):");
        System.out.println(approach2Result);
        // Output: SAM|ADAM|PETER
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 50. Given two lists of integers, find the union of these two lists by combining them

**Class:** `UnionOfLists`
**Source:** [`UnionOfLists.java`](UnionOfLists.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
====================================================================================
APPROACH 1: Using Stream.concat() (As shown in the video)

PROBLEM STATEMENT:
Given two lists of integers, find the union of these two lists by combining them
into a single comprehensive list of integers using Java 8 Streams [00:00:00].

STRATEGY:
Use the native `Stream.concat(streamA, streamB)` utility operation to link two distinct
lists smoothly sequentially into one unified stream tracking framework [00:00:26].
====================================================================================
Output: [1, 2, 3, 4, 5, 6, 7, 8, 9, 10] [00:01:06]
====================================================================================
APPROACH 2: Handling Duplicates (Mathematical Union Alternative)

PROBLEM STATEMENT:
Same as above, but robust against overlapping list scenarios. In classical mathematics,
a "Union" requires that duplicate values across sets be completely deduplicated,
ensuring elements appearing in both arrays are only counted once.

STRATEGY:
Concatenate streams as usual, but chain an intermediate `.distinct()` operation step
to filter out repeating values before completing collection.
====================================================================================
Output: [1, 2, 3, 4, 5, 6, 7, 8]
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "Union"

index : 0 1 2 3 4
value : U n i o n
```

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [1, 2, 3, 4, 5]
       |
       v
+----------------------------------------------------------------+
| distinct()                                                     |
| before: [1, 2, 3, 4, 5]                                      |
| after : [first occurrence of each value]                     |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `UnionOfLists.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class UnionOfLists {
    public static void main(String[] args) {
        List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> list2 = Arrays.asList(6, 7, 8, 9, 10);

        // ====================================================================================
        // APPROACH 1: Using Stream.concat() (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Given two lists of integers, find the union of these two lists by combining them
        // into a single comprehensive list of integers using Java 8 Streams [00:00:00].
        //
        // STRATEGY:
        // Use the native `Stream.concat(streamA, streamB)` utility operation to link two distinct
        // lists smoothly sequentially into one unified stream tracking framework [00:00:26].
        // ====================================================================================

        List<Integer> approach1Result = Stream.concat(list1.stream(), list2.stream()) // Merges both pipelines [00:00:31]
                .collect(Collectors.toList());

        System.out.println("Approach 1 (Video Stream.concat Logic):");
        System.out.println(approach1Result);
        // Output: [1, 2, 3, 4, 5, 6, 7, 8, 9, 10] [00:01:06]


        // ====================================================================================
        // APPROACH 2: Handling Duplicates (Mathematical Union Alternative)
        //
        // PROBLEM STATEMENT:
        // Same as above, but robust against overlapping list scenarios. In classical mathematics,
        // a "Union" requires that duplicate values across sets be completely deduplicated,
        // ensuring elements appearing in both arrays are only counted once.
        //
        // STRATEGY:
        // Concatenate streams as usual, but chain an intermediate `.distinct()` operation step
        // to filter out repeating values before completing collection.
        // ====================================================================================

        List<Integer> duplicateList1 = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> duplicateList2 = Arrays.asList(4, 5, 6, 7, 8); // '4' and '5' overlap

        List<Integer> approach2Result = Stream.concat(duplicateList1.stream(), duplicateList2.stream())
                .distinct() // Enforces true set unique mathematical union constraints
                .collect(Collectors.toList());

        System.out.println("\nApproach 2 (Alternative Deduplicated Unique Union):");
        System.out.println(approach2Result);
        // Output: [1, 2, 3, 4, 5, 6, 7, 8]
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 51. Given an integer array containing duplicate values, write a Java 8 Stream

**Class:** `UniqueElementsSum`
**Source:** [`UniqueElementsSum.java`](UniqueElementsSum.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
PROBLEM STATEMENT:
Given an integer array containing duplicate values, write a Java 8 Stream
program to compute the sum of only its unique elements [00:00:14].
* Example Input:  { 1, 2, 3, 4, 4, 3, 8, 8 }
Expected Sum:   18 (1 + 2 + 3 + 4 + 8)
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [1, 2, 3, 4, 4, 3, 8, 8]
       |
       v
+----------------------------------------------------------------+
| distinct()                                                     |
| before: [1, 2, 3, 4, 4, 3, 8, 8]                             |
| after : [first occurrence of each value]                     |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `UniqueElementsSum.java`</summary>

```java
package DSA.Coding.streams; /**
 * PROBLEM STATEMENT:
 * Given an integer array containing duplicate values, write a Java 8 Stream
 * program to compute the sum of only its unique elements [00:00:14].
 * * Example Input:  { 1, 2, 3, 4, 4, 3, 8, 8 }
 * Expected Sum:   18 (1 + 2 + 3 + 4 + 8)
 */
import java.util.Arrays;

public class UniqueElementsSum {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 4, 3, 8, 8 };

        int uniqueSum = Arrays.stream(arr)
                .distinct() // Filters out the duplicates [00:00:54]
                .sum();      // Terminal operation summing unique elements

        System.out.println("Sum of unique elements: " + uniqueSum);
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 52. Given a list of strings, convert all strings to uppercase and then concatenate them

**Class:** `UppercaseAndConcatenate`
**Source:** [`UppercaseAndConcatenate.java`](UppercaseAndConcatenate.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Example input list from the video context [00:00:15]
====================================================================================
APPROACH 1: Using Stream.map(), reduce(), and orElse() (As shown in the video)

PROBLEM STATEMENT:
Given a list of strings, convert all strings to uppercase and then concatenate them
into a single string separated by spaces [00:00:00].

STRATEGY:
1. Transform each string element to uppercase using `.map(String::toUpperCase)` [00:00:48].
2. Perform a terminal accumulation using `.reduce((s1, s2) -> s1 + " " + s2)` [00:01:04, 00:01:20].
   This repeatedly acts on each string pair to join them until a single result remains [00:01:54].
3. Since this reduction variant returns an `Optional`, append `.orElse("")` to handle
   empty stream edge cases safely by returning a default empty string string [00:01:35, 00:02:12].
====================================================================================
Output: Result: "A B C D" [00:02:29]
====================================================================================
APPROACH 2: Using Collectors.joining() (Idiomatic/Efficient Alternative)

PROBLEM STATEMENT:
Same transformation goal, but optimized to avoid intermediate immutable String copies.
Successive string concatenation inside a `.reduce()` step creates multiple short-lived
String objects in memory, which can hurt performance on large datasets.

STRATEGY:
Leverage `Collectors.joining(" ")` downstream inside the `.collect()` stage. Under the
hood, it uses an optimized mutable `StringBuilder` pipeline to append characters efficiently
and inherently returns a plain String without wrapping or requiring an `Optional` unboxing step.
====================================================================================
Output: Result: "A B C D"
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "A B C D"

index : 0 1 2 3 4 5 6
value : A _ B _ C _ D
```

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  ["a", "b", "c", "d"]
       |
       v
+----------------------------------------------------------------+
| map(String::toUpperCase)                                       |
| before: ["a", "b", "c", "d"]                                 |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
+----------------------------------------------------------------+
| map(String::toUpperCase)                                       |
| before: [transform(e0), transform(e1), ...]                  |
| after : [transform(e0), transform(e1), ...]                  |
+----------------------------------------------------------------+
       |
       v
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `UppercaseAndConcatenate.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class UppercaseAndConcatenate {
    public static void main(String[] args) {
        // Example input list from the video context [00:00:15]
        List<String> alphabets = Arrays.asList("a", "b", "c", "d");

        // ====================================================================================
        // APPROACH 1: Using Stream.map(), reduce(), and orElse() (As shown in the video)
        //
        // PROBLEM STATEMENT:
        // Given a list of strings, convert all strings to uppercase and then concatenate them
        // into a single string separated by spaces [00:00:00].
        //
        // STRATEGY:
        // 1. Transform each string element to uppercase using `.map(String::toUpperCase)` [00:00:48].
        // 2. Perform a terminal accumulation using `.reduce((s1, s2) -> s1 + " " + s2)` [00:01:04, 00:01:20].
        //    This repeatedly acts on each string pair to join them until a single result remains [00:01:54].
        // 3. Since this reduction variant returns an `Optional`, append `.orElse("")` to handle
        //    empty stream edge cases safely by returning a default empty string string [00:01:35, 00:02:12].
        // ====================================================================================

        String approach1Result = alphabets.stream()
                .map(String::toUpperCase) // Transforms string elements to uppercase [00:00:48]
                .reduce((s1, s2) -> s1 + " " + s2) // Concatenates elements with a space separator [00:01:20]
                .orElse(""); // Safe default validation handle for empty stream structures [00:01:35]

        System.out.println("Approach 1 (Video Map + Reduce Logic):");
        System.out.println("Result: \"" + approach1Result + "\"");
        // Output: Result: "A B C D" [00:02:29]


        // ====================================================================================
        // APPROACH 2: Using Collectors.joining() (Idiomatic/Efficient Alternative)
        //
        // PROBLEM STATEMENT:
        // Same transformation goal, but optimized to avoid intermediate immutable String copies.
        // Successive string concatenation inside a `.reduce()` step creates multiple short-lived
        // String objects in memory, which can hurt performance on large datasets.
        //
        // STRATEGY:
        // Leverage `Collectors.joining(" ")` downstream inside the `.collect()` stage. Under the
        // hood, it uses an optimized mutable `StringBuilder` pipeline to append characters efficiently
        // and inherently returns a plain String without wrapping or requiring an `Optional` unboxing step.
        // ====================================================================================

        String approach2Result = alphabets.stream()
                .map(String::toUpperCase)
                .collect(Collectors.joining(" ")); // Highly efficient mutable joining optimization

        System.out.println("\nApproach 2 (Alternative Collectors.joining Optimization):");
        System.out.println("Result: \"" + approach2Result + "\"");
        // Output: Result: "A B C D"
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---

## 53. Word Occurrence Count

**Class:** `WordOccurrenceCount`
**Source:** [`WordOccurrenceCount.java`](WordOccurrenceCount.java)
**Pattern:** Java stream pipeline

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
APPROACH 1: Using Function.identity() (Standard way shown in video)
APPROACH 2: Using a Lambda Expression (Equivalent alternative variant)
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete stream dataflow (each row is one pipeline boundary):

source state
  [e0, e1, e2, e3]
       |
       v
+----------------------------------------------------------------+
| no chain was detected; inspect the source expression above    |
+----------------------------------------------------------------+
```

#### Pattern lens

`source -> filter/map/flatMap/sort/group -> terminal operation -> result`. For debugging, materialize the result after each intermediate operation instead of treating the pipeline as one opaque expression.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `WordOccurrenceCount.java`</summary>

```java
package DSA.Coding.streams;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class WordOccurrenceCount {
    public static void main(String[] args) {
        String sentence = "Java is a programming language and Java is fun"; // Example sentence containing duplicates ("Java", "is") [00:00:08]

        // APPROACH 1: Using Function.identity() (Standard way shown in video)
        Map<String, Long> wordCountMap1 = Arrays.stream(sentence.split(" "))
                .collect(Collectors.groupingBy(
                        Function.identity(), // Key: The word itself [00:00:49]
                        Collectors.counting() // Value: The absolute count of that word [00:01:05]
                ));

        System.out.println("Output using Function.identity():");
        System.out.println(wordCountMap1); // Output: {Java=2, is=2, a=1, programming=1, language=1, and=1, fun=1} [00:00:15]


        // APPROACH 2: Using a Lambda Expression (Equivalent alternative variant)
        Map<String, Long> wordCountMap2 = Arrays.stream(sentence.split(" "))
                .collect(Collectors.groupingBy(
                        word -> word,        // Key: Explicit lambda returning the input string element [00:02:04]
                        Collectors.counting() // Value: Count of occurrences
                ));

        System.out.println("\nOutput using Lambda Expression:");
        System.out.println(wordCountMap2);
    }
}
```

</details>

### Debugging checkpoints

1. Materialize the stream after each intermediate operation while debugging.
2. Check whether an operation is lazy, stateful, or terminal.
3. Verify ordering and duplicate behavior.
4. Do not reuse a stream after a terminal operation.

---
