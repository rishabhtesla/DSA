# Java Concurrency Practice: Visual Problem Guide

This directory contains **5 distinct source-backed exercises or interview problems**. Each entry keeps the implementation in the repository as the source of truth and documents the question, examples, approach, visual state changes, complexity, exact solution code, and debugging checkpoints.

## How to study each entry

```text
question -> examples/constraints -> approach -> invariant
         -> visual dry run -> exact code -> complexity -> debugging
```

Do not start by memorizing the code. First identify what each variable or data structure represents before and after one step. Then use the source-linked implementation to compare your solution.

## Directory index

| # | Question / class | Source | Pattern |
|---:|---|---|---|
| 1 | Completable Future Demo | [`CompletableFutureDemo.java`](CompletableFutureDemo.java) | Concurrency and thread coordination |
| 2 | Executor Service Demo | [`ExecutorServiceDemo.java`](ExecutorServiceDemo.java) | Concurrency and thread coordination |
| 3 | Fork Join Demo | [`ForkJoinDemo.java`](ForkJoinDemo.java) | Concurrency and thread coordination |
| 4 | Runnable Callable Demo | [`RunnableCallableDemo.java`](RunnableCallableDemo.java) | Concurrency and thread coordination |
| 5 | Thread Local Demo | [`ThreadLocalDemo.java`](ThreadLocalDemo.java) | Concurrency and thread coordination |

---

## 1. Completable Future Demo

**Class:** `CompletableFutureDemo`
**Source:** [`CompletableFutureDemo.java`](CompletableFutureDemo.java)
**Pattern:** Concurrency and thread coordination

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Step 1: Run background task that returns a value
Step 2: Transform the value (apply discount)
Step 3: Consume the final result (print receipt)
Step 4: Handle any exceptions gracefully
Wait for pipeline so program doesn't exit before background task finishes
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete two-lane execution trace:

time     t0          t1              t2                 t3           t4
main  | start  -->  submit task  -->  other work  -->  join/get  --> result
worker|          -->  supplyAsync body -->  complete/throw  |
       |              (separate execution)                 |
       +--------------------------------------------------+
primitive: CompletableFuture
ordering: submit happens before the worker can complete; result observation happens after completion.
```

#### Pattern lens

`main thread -> task submitted -> worker state -> completion/exception -> observed result`. Track ownership, ordering, blocking points, and the state visible to each thread.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `CompletableFutureDemo.java`</summary>

```java
package DSA.Coding.thread;

import java.util.concurrent.CompletableFuture;

public class CompletableFutureDemo {
    public static void main(String[] args) {
        System.out.println("Main thread starts shopping...");

        CompletableFuture<Void> pipeline = CompletableFuture
            // Step 1: Run background task that returns a value
            .supplyAsync(() -> {
                System.out.println("Fetching product price from database on: "
                    + Thread.currentThread().getName());
                simulateDelay(1000); // Takes 1 second
                return 500; // Original price
            })
            // Step 2: Transform the value (apply discount)
            .thenApply(price -> {
                System.out.println("Applying 10% student discount...");
                return price * 0.90; // Returns 450.0
            })
            // Step 3: Consume the final result (print receipt)
            .thenAccept(finalPrice -> {
                System.out.println("Final amount to pay: Rs. " + finalPrice);
            })
            // Step 4: Handle any exceptions gracefully
            .exceptionally(ex -> {
                System.out.println("Something went wrong: " + ex.getMessage());
                return null;
            });

        System.out.println("Main thread is NOT blocked! Can continue other work.");

        // Wait for pipeline so program doesn't exit before background task finishes
        pipeline.join();
    }

    private static void simulateDelay(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) {}
    }
}
```

</details>

### Debugging checkpoints

1. Log thread names and stage transitions.
2. Identify every blocking or synchronization point.
3. Check cancellation, interruption, timeout, and exception paths.
4. Verify shared state is safely published and the output is observed after completion.

---

## 2. Executor Service Demo

**Class:** `ExecutorServiceDemo`
**Source:** [`ExecutorServiceDemo.java`](ExecutorServiceDemo.java)
**Pattern:** Concurrency and thread coordination

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Step 1: Create a fixed thread pool of 2 worker threads
Step 2: Define a Callable task that computes something and returns a result
Step 3: Submit task to pool (non-blocking, returns Future immediately)
Step 4: Main thread does independent work while worker runs
Step 5: Blocking wait for the result
Step 6: ALWAYS shut down the executor service!
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete two-lane execution trace:

time     t0          t1              t2                 t3           t4
main  | start  -->  submit task  -->  other work  -->  join/get  --> result
worker|          -->  run() body     -->  complete/throw  |
       |              (separate execution)                 |
       +--------------------------------------------------+
primitive: ExecutorService/Future
ordering: submit happens before the worker can complete; result observation happens after completion.
```

#### Pattern lens

`main thread -> task submitted -> worker state -> completion/exception -> observed result`. Track ownership, ordering, blocking points, and the state visible to each thread.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `ExecutorServiceDemo.java`</summary>

```java
package DSA.Coding.thread;

import java.util.concurrent.*;

public class ExecutorServiceDemo {
    public static void main(String[] args) {
        // Step 1: Create a fixed thread pool of 2 worker threads
        ExecutorService pool = Executors.newFixedThreadPool(2);

        // Step 2: Define a Callable task that computes something and returns a result
        Callable<String> task = () -> {
            System.out.println("Worker thread " + Thread.currentThread().getName() + " started calculation...");
            Thread.sleep(1500); // Simulate time-consuming work
            return "Calculation Finished Successfully!";
        };

        // Step 3: Submit task to pool (non-blocking, returns Future immediately)
        System.out.println("Submitting task to pool from main thread...");
        Future<String> futureResult = pool.submit(task);

        // Step 4: Main thread does independent work while worker runs
        System.out.println("Main thread is free to do other things...");

        try {
            // Step 5: Blocking wait for the result
            String output = futureResult.get();
            System.out.println("Received from worker: " + output);
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        } finally {
            // Step 6: ALWAYS shut down the executor service!
            pool.shutdown();
            System.out.println("Pool shutdown initiated.");
        }
    }
}
```

</details>

### Debugging checkpoints

1. Log thread names and stage transitions.
2. Identify every blocking or synchronization point.
3. Check cancellation, interruption, timeout, and exception paths.
4. Verify shared state is safely published and the output is observed after completion.

---

## 3. Fork Join Demo

**Class:** `ForkJoinDemo`
**Source:** [`ForkJoinDemo.java`](ForkJoinDemo.java)
**Pattern:** Concurrency and thread coordination

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Base Condition: If task is small enough, compute directly
Recursive Step: Split the task in half (Divide)
Fork: Run left task in background
Compute right task directly on current thread, then join left
Combine (Conquer)
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete two-lane execution trace:

time     t0          t1              t2                 t3           t4
main  | start  -->  submit task  -->  other work  -->  join/get  --> result
worker|          -->  run callable / async body -->  complete/throw  |
       |              (separate execution)                 |
       +--------------------------------------------------+
primitive: ExecutorService/Future
ordering: submit happens before the worker can complete; result observation happens after completion.
```

#### Pattern lens

`main thread -> task submitted -> worker state -> completion/exception -> observed result`. Track ownership, ordering, blocking points, and the state visible to each thread.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `ForkJoinDemo.java`</summary>

```java
package DSA.Coding.thread;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

class SumTask extends RecursiveTask<Long> {
    private final int[] numbers;
    private final int start;
    private final int end;
    private static final int THRESHOLD = 3; // Max size to compute sequentially

    public SumTask(int[] numbers, int start, int end) {
        this.numbers = numbers;
        this.start = start;
        this.end = end;
    }

    @Override
    protected Long compute() {
        // Base Condition: If task is small enough, compute directly
        if ((end - start) <= THRESHOLD) {
            long sum = 0;
            for (int i = start; i < end; i++) {
                sum += numbers[i];
            }
            return sum;
        }

        // Recursive Step: Split the task in half (Divide)
        int mid = start + (end - start) / 2;
        SumTask leftSubtask = new SumTask(numbers, start, mid);
        SumTask rightSubtask = new SumTask(numbers, mid, end);

        // Fork: Run left task in background
        leftSubtask.fork();

        // Compute right task directly on current thread, then join left
        long rightResult = rightSubtask.compute();
        long leftResult = leftSubtask.join();

        // Combine (Conquer)
        return leftResult + rightResult;
    }
}

public class ForkJoinDemo {
    public static void main(String[] args) {
        int[] data = {1, 2, 3, 4, 5, 6, 7, 8};

        ForkJoinPool pool = ForkJoinPool.commonPool();
        SumTask rootTask = new SumTask(data, 0, data.length);

        long totalSum = pool.invoke(rootTask);
        System.out.println("Total calculated sum: " + totalSum); // 36
    }
}
```

</details>

### Debugging checkpoints

1. Log thread names and stage transitions.
2. Identify every blocking or synchronization point.
3. Check cancellation, interruption, timeout, and exception paths.
4. Verify shared state is safely published and the output is observed after completion.

---

## 4. Runnable Callable Demo

**Class:** `RunnableCallableDemo`
**Source:** [`RunnableCallableDemo.java`](RunnableCallableDemo.java)
**Pattern:** Concurrency and thread coordination

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
1. RUNNABLE: Returns nothing, cannot throw checked exceptions without a try/catch inside
If we throw a checked exception here, it will not compile!
2. CALLABLE: Returns a String, CAN throw checked exceptions natively
Submit Runnable
Submit Callable and capture the Future
.get() blocks until the Callable finishes and returns the result
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete two-lane execution trace:

time     t0          t1              t2                 t3           t4
main  | start  -->  submit task  -->  other work  -->  join/get  --> result
worker|          -->  run() body     -->  complete/throw  |
       |              (separate execution)                 |
       +--------------------------------------------------+
primitive: ExecutorService/Future
ordering: submit happens before the worker can complete; result observation happens after completion.
```

#### Pattern lens

`main thread -> task submitted -> worker state -> completion/exception -> observed result`. Track ownership, ordering, blocking points, and the state visible to each thread.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `RunnableCallableDemo.java`</summary>

```java
package DSA.Coding.thread;

import java.util.concurrent.*;

public class RunnableCallableDemo {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(2);

        // 1. RUNNABLE: Returns nothing, cannot throw checked exceptions without a try/catch inside
        Runnable logTask = () -> {
            System.out.println("Writing to audit log (fire and forget)...");
            // If we throw a checked exception here, it will not compile!
        };

        // 2. CALLABLE: Returns a String, CAN throw checked exceptions natively
        Callable<String> fetchTask = () -> {
            System.out.println("Fetching data from DB...");
            Thread.sleep(500); // Checked exception (InterruptedException) thrown safely
            return "DB_RESULT_SUCCESS";
        };

        try {
            // Submit Runnable
            executor.submit(logTask);

            // Submit Callable and capture the Future
            Future<String> futureResult = executor.submit(fetchTask);

            // .get() blocks until the Callable finishes and returns the result
            System.out.println("Callable returned: " + futureResult.get());

        } catch (InterruptedException | ExecutionException e) {
            System.err.println("Task failed: " + e.getMessage());
        } finally {
            executor.shutdown();
        }
    }
}
```

</details>

### Debugging checkpoints

1. Log thread names and stage transitions.
2. Identify every blocking or synchronization point.
3. Check cancellation, interruption, timeout, and exception paths.
4. Verify shared state is safely published and the output is observed after completion.

---

## 5. Thread Local Demo

**Class:** `ThreadLocalDemo`
**Source:** [`ThreadLocalDemo.java`](ThreadLocalDemo.java)
**Pattern:** Concurrency and thread coordination

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Each thread gets its own private String value
CRITICAL: Always clean up in thread pools!
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete two-lane execution trace:

time     t0          t1              t2                 t3           t4
main  | start  -->  submit task  -->  other work  -->  join/get  --> result
worker|          -->  run() body     -->  complete/throw  |
       |              (separate execution)                 |
       +--------------------------------------------------+
primitive: ExecutorService/Future
ordering: submit happens before the worker can complete; result observation happens after completion.
```

#### Pattern lens

`main thread -> task submitted -> worker state -> completion/exception -> observed result`. Track ownership, ordering, blocking points, and the state visible to each thread.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `ThreadLocalDemo.java`</summary>

```java
package DSA.Coding.thread;

public class ThreadLocalDemo {
    // Each thread gets its own private String value
    private static final ThreadLocal<String> userContext = new ThreadLocal<>();

    public static void main(String[] args) {
        Runnable task1 = () -> {
            userContext.set("User_Alice_Token");
            System.out.println(Thread.currentThread().getName() + " sees: " + userContext.get());
            // CRITICAL: Always clean up in thread pools!
            userContext.remove();
        };

        Runnable task2 = () -> {
            userContext.set("User_Bob_Token");
            System.out.println(Thread.currentThread().getName() + " sees: " + userContext.get());
            userContext.remove();
        };

        new Thread(task1, "Worker-1").start();
        new Thread(task2, "Worker-2").start();
    }
}
```

</details>

### Debugging checkpoints

1. Log thread names and stage transitions.
2. Identify every blocking or synchronization point.
3. Check cancellation, interruption, timeout, and exception paths.
4. Verify shared state is safely published and the output is observed after completion.

---
