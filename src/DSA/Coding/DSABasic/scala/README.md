# DSA Basic in Scala

This folder mirrors the Java `DSABasic` practice set with Scala versions of
`P01` through `P100`. The problem order is intentionally unchanged, so you can
study one Java solution and then rebuild the same algorithm in Scala.

## Beginner-first progression

| Range | Topic | Scala ideas to notice |
| --- | --- | --- |
| P01-P05 | Number basics | `object`, `def`, `val`, `var`, expressions, `while` |
| P06-P20 | Arrays and two pointers | `Array`, `foreach`, `map`, tuples, mutable updates |
| P21-P36 | Search, sorting, and frequency | ranges, `sortWith`, `sortBy`, `Map`, `Set` |
| P37-P44 | Stacks, queues, and monotonic stacks | classes, companion objects, mutable collections, `Ordering` |
| P45-P55 | Strings and hashing | character iteration, pattern matching, `StringBuilder`, grouping |
| P56-P60 | Matrices | nested arrays, indexed updates, nested loops |
| P61-P76 | Linked lists | mutable node references, dummy nodes, fast/slow pointers |
| P77-P95 | Trees and BSTs | recursion, `ListBuffer`, breadth-first queues, tree mutation |
| P96-P100 | Dynamic programming and greedy thinking | rolling state and state compression |

The source comments introduce a Scala construct when it first becomes useful.
After reading a comment, change the sample input in `main`, then rewrite the
method from memory before comparing it with the solution. The examples
gradually move from imperative Scala to collection operations, recursion,
mutable data structures, and more involved algorithms without requiring
advanced language features first.

## Java-to-Scala map

| Java | Scala |
| --- | --- |
| `class` with static methods | `object` with methods |
| `public static int f(...)` | `def f(...): Int` |
| `final` local variable | `val` |
| reassignable local variable | `var` |
| `int[]` | `Array[Int]` |
| `List<Integer>` | `List[Int]` |
| `HashMap` / `HashSet` | `Map` / `Set` (or `mutable.Map` / `mutable.Set`) |
| `System.out.println` | `println` |

`ListNode.scala` and `TreeNode.scala` are shared mutable helpers. Their fields
are `var`s because linked-list and tree problems deliberately rewire links.
`P37_MinStack`, `P38_ImplementStackUsingQueues`, and
`P39_ImplementQueueUsingStacks` demonstrate a Scala `class` plus a companion
`object`: the class stores per-instance state and the object contains the
standalone example entry point.

## Compile and run

The repository has an sbt runner even though it does not have a checked-in
`build.sbt`. These command-line settings select only this Scala folder, so
they do not compile unrelated Java sources or modify the repository:

```bash
sbt -batch \
  'set Compile / scalaSource := baseDirectory.value / "src/DSA/Coding/DSABasic/scala"' \
  'set Compile / unmanagedSourceDirectories := Seq(baseDirectory.value / "src/DSA/Coding/DSABasic/scala")' \
  compile

sbt -batch \
  'set Compile / scalaSource := baseDirectory.value / "src/DSA/Coding/DSABasic/scala"' \
  'set Compile / unmanagedSourceDirectories := Seq(baseDirectory.value / "src/DSA/Coding/DSABasic/scala")' \
  'runMain DSA.Coding.DSABasic.scala.P06_TwoSum'
```

Install Scala 2.12 or a compatible Scala toolchain, then from the repository
root:

```bash
rm -rf out-scala
mkdir -p out-scala
scalac -d out-scala $(find src/DSA/Coding/DSABasic/scala -name '*.scala' | sort)
scala -cp out-scala DSA.Coding.DSABasic.scala.P01_PalindromeNumber
scala -cp out-scala DSA.Coding.DSABasic.scala.P61_ReverseLinkedList
```

Compile all files before running an individual example because the linked-list
and tree problems share the helper types. `main` is only a smoke example; the
algorithm methods are the useful entry points for your own experiments.

## Hands-on loop

For each problem:

1. Read the contract and the Java solution without copying the Scala.
2. Write the invariant in one sentence and dry-run an edge case.
3. Recreate the Scala method using `val` first; introduce `var` only when state
   must change.
4. Try a second implementation using a nearby collection operation such as
   `map`, `filter`, `foldLeft`, `groupBy`, or `sortBy`.
5. Run the example, add another input, and compare it with the Java result.

Start with P01-P05 until `object`, `def`, `val`, `var`, and expression results
feel natural. Then move through each table row in order rather than jumping
straight to the tree problems.
