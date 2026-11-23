# JPMC Java Theory and Design: Visual Problem Guide

This directory contains **9 distinct source-backed exercises or interview problems**. Each entry keeps the implementation in the repository as the source of truth and documents the question, examples, approach, visual state changes, complexity, exact solution code, and debugging checkpoints.

## How to study each entry

```text
question -> examples/constraints -> approach -> invariant
         -> visual dry run -> exact code -> complexity -> debugging
```

Do not start by memorizing the code. First identify what each variable or data structure represents before and after one step. Then use the source-linked implementation to compare your solution.

## Directory index

| # | Question / class | Source | Pattern |
|---:|---|---|---|
| 1 | Database Connection Manager | [`DatabaseConnectionManager.java`](DatabaseConnectionManager.java) | Java theory / design flow |
| 2 | Exception Hierarchy Demo | [`ExceptionHierarchyDemo.java`](ExceptionHierarchyDemo.java) | Java theory / design flow |
| 3 | Map Sorting Demo | [`MapSortingDemo.java`](MapSortingDemo.java) | Java theory / design flow |
| 4 | Modern Java Demo | [`ModernJavaDemo.java`](ModernJavaDemo.java) | Java theory / design flow |
| 5 | Multi Catch Demo | [`MultiCatchDemo.java`](MultiCatchDemo.java) | Java theory / design flow |
| 6 | O O Ps Demo | [`OOPsDemo.java`](OOPsDemo.java) | Java theory / design flow |
| 7 | Sorting Demo | [`SortingDemo.java`](SortingDemo.java) | Java theory / design flow |
| 8 | Strategy Pattern Demo | [`StrategyPatternDemo.java`](StrategyPatternDemo.java) | Java theory / design flow |
| 9 | Try With Resources Demo | [`TryWithResourcesDemo.java`](TryWithResourcesDemo.java) | Java theory / design flow |

---

## 1. Database Connection Manager

**Class:** `DatabaseConnectionManager`
**Source:** [`DatabaseConnectionManager.java`](DatabaseConnectionManager.java)
**Pattern:** Java theory / design flow

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
1. 'volatile' ensures that multiple threads handle the instance correctly
It prevents instruction reordering by the JVM and ensures visibility across threads.
2. Private constructor prevents other classes from using 'new DatabaseConnectionManager()'
Optional: Protection against Reflection API instantiation
3. Global access point
Check 1: If instance is already created, skip the lock for performance
Lock the class block so only one thread can enter at a time
Check 2: Another thread might have created the instance while we were waiting for the lock
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete singleton state trace:

Thread A: instance == null -> enter lock -> recheck null -> create instance
Thread B: instance == null -> waits for lock --------------------------+
Thread B: acquires lock -> recheck non-null -> returns same instance   |

shared state:  null  --create once-->  INSTANCE  --all callers--> same object
visibility: volatile publishes the fully constructed reference to other threads.
```

#### Pattern lens

`caller -> language/runtime rule -> object or resource state -> observed result`. Draw the state transition that explains the feature instead of memorizing an isolated syntax example.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `DatabaseConnectionManager.java`</summary>

```java
package DSA.JPMC.path.theory;

public class DatabaseConnectionManager {

    // 1. 'volatile' ensures that multiple threads handle the instance correctly
    // It prevents instruction reordering by the JVM and ensures visibility across threads.
    private static volatile DatabaseConnectionManager instance;

    // 2. Private constructor prevents other classes from using 'new DatabaseConnectionManager()'
    private DatabaseConnectionManager() {
        // Optional: Protection against Reflection API instantiation
        if (instance != null) {
            throw new RuntimeException("Use getInstance() method to create");
        }
        System.out.println("Database Connection Initialized.");
    }

    // 3. Global access point
    public static DatabaseConnectionManager getInstance() {
        // Check 1: If instance is already created, skip the lock for performance
        if (instance == null) {

            // Lock the class block so only one thread can enter at a time
            synchronized (DatabaseConnectionManager.class) {

                // Check 2: Another thread might have created the instance while we were waiting for the lock
                if (instance == null) {
                    instance = new DatabaseConnectionManager();
                }
            }
        }
        return instance;
    }

    public void executeQuery(String query) {
        System.out.println("Executing: " + query);
    }
}
```

</details>

### Debugging checkpoints

1. Log the input position and tracked state before and after each iteration.
2. Check the first, last, empty, duplicate, and no-solution cases.
3. State the invariant in one sentence and verify it after every update.
4. Confirm the returned value is the required representation, not an intermediate state.

---

## 2. Exception Hierarchy Demo

**Class:** `ExceptionHierarchyDemo`
**Source:** [`ExceptionHierarchyDemo.java`](ExceptionHierarchyDemo.java)
**Pattern:** Java theory / design flow

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Custom Checked Exception (Extends Exception)
Custom Unchecked Exception (Extends RuntimeException)
Method declares a checked exception, forcing the caller to handle it
Unchecked: Caller isn't forced to catch this, it's a code logic error
Checked: Expected business logic failure, must be handled
Example of a core Java Checked Exception (File I/O)
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete exception-flow trace:

try block -> normal statement -> success path
    |
    +--> throw checked/unchecked exception
             |
             v
        matching catch handler -> recovery/logging
             |
             v
        finally/cleanup -> caller observes outcome
```

#### Pattern lens

`caller -> language/runtime rule -> object or resource state -> observed result`. Draw the state transition that explains the feature instead of memorizing an isolated syntax example.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `ExceptionHierarchyDemo.java`</summary>

```java
package DSA.JPMC.path.theory;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

// Custom Checked Exception (Extends Exception)
class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) { super(message); }
}

// Custom Unchecked Exception (Extends RuntimeException)
class InvalidTransactionException extends RuntimeException {
    public InvalidTransactionException(String message) { super(message); }
}

public class ExceptionHierarchyDemo {

    // Method declares a checked exception, forcing the caller to handle it
    public static void withdraw(double balance, double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            // Unchecked: Caller isn't forced to catch this, it's a code logic error
            throw new InvalidTransactionException("Withdraw amount must be positive");
        }
        if (amount > balance) {
            // Checked: Expected business logic failure, must be handled
            throw new InsufficientFundsException("Cannot withdraw " + amount + " from balance " + balance);
        }
        System.out.println("Withdrawal successful.");
    }

    public static void main(String[] args) {
        try {
            withdraw(100.0, 500.0);
        } catch (InsufficientFundsException e) {
            System.err.println("Recoverable business error: " + e.getMessage());
        } catch (InvalidTransactionException e) {
            System.err.println("Programming error: " + e.getMessage());
        }

        // Example of a core Java Checked Exception (File I/O)
        try {
            Scanner scanner = new Scanner(new File("missing_config.txt"));
        } catch (FileNotFoundException e) {
            System.err.println("File missing, falling back to default config.");
        }
    }
}
```

</details>

### Debugging checkpoints

1. Log the input position and tracked state before and after each iteration.
2. Check the first, last, empty, duplicate, and no-solution cases.
3. State the invariant in one sentence and verify it after every update.
4. Confirm the returned value is the required representation, not an intermediate state.

---

## 3. Map Sorting Demo

**Class:** `MapSortingDemo`
**Source:** [`MapSortingDemo.java`](MapSortingDemo.java)
**Pattern:** Java theory / design flow

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
--- 1. SORT BY KEYS ---
TreeMap automatically sorts by keys in natural alphabetical order.
Output: {Apple=20, Mango=90, Zebra=50}
--- 2. SORT BY VALUES (Using Java 8 Streams) ---
Compare map entries by their Value
Collect back into a LinkedHashMap to preserve the sorted insertion order
Output: {Apple=20, Zebra=50, Mango=90}
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete map-sorting trace:

HashMap entries -> entry stream -> comparator by key/value
       [unordered]          |
                              v
                     sorted entries
                              |
                              v
                    LinkedHashMap preserves order
```

#### Pattern lens

`caller -> language/runtime rule -> object or resource state -> observed result`. Draw the state transition that explains the feature instead of memorizing an isolated syntax example.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `MapSortingDemo.java`</summary>

```java
package DSA.JPMC.path.theory;

import java.util.*;
import java.util.stream.Collectors;

public class MapSortingDemo {
    public static void main(String[] args) {
        Map<String, Integer> unsortedMap = new HashMap<>();
        unsortedMap.put("Zebra", 50);
        unsortedMap.put("Apple", 20);
        unsortedMap.put("Mango", 90);

        // --- 1. SORT BY KEYS ---
        // TreeMap automatically sorts by keys in natural alphabetical order.
        Map<String, Integer> sortedByKey = new TreeMap<>(unsortedMap);
        System.out.println("Sorted by Key: " + sortedByKey);
        // Output: {Apple=20, Mango=90, Zebra=50}

        // --- 2. SORT BY VALUES (Using Java 8 Streams) ---
        Map<String, Integer> sortedByValue = unsortedMap.entrySet()
            .stream()
            // Compare map entries by their Value
            .sorted(Map.Entry.comparingByValue())
            // Collect back into a LinkedHashMap to preserve the sorted insertion order
            .collect(Collectors.toMap(
                Map.Entry::getKey,
                Map.Entry::getValue,
                (oldValue, newValue) -> oldValue, // Merge function (not needed here but required by API)
                LinkedHashMap::new                // Map factory
            ));

        System.out.println("Sorted by Value: " + sortedByValue);
        // Output: {Apple=20, Zebra=50, Mango=90}
    }
}
```

</details>

### Debugging checkpoints

1. Log the input position and tracked state before and after each iteration.
2. Check the first, last, empty, duplicate, and no-solution cases.
3. State the invariant in one sentence and verify it after every update.
4. Confirm the returned value is the required representation, not an intermediate state.

---

## 4. Modern Java Demo

**Class:** `ModernJavaDemo`
**Source:** [`ModernJavaDemo.java`](ModernJavaDemo.java)
**Pattern:** Java theory / design flow

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
JAVA 17 FEATURE: Record (Immutable data carrier)
JAVA 11 FEATURE: Local-variable type inference (var)
JAVA 17 FEATURE: Text Blocks (Multi-line strings using """)
JAVA 8 FEATURE: Streams & Lambdas
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete language-feature trace:

input/caller -> language rule or API -> intermediate object state -> output/exception
       |                    |                    |
       +-------------------->+------------------->+

Read the source statements in this order and attach each printed result to the state that produced it.
```

#### Pattern lens

`caller -> language/runtime rule -> object or resource state -> observed result`. Draw the state transition that explains the feature instead of memorizing an isolated syntax example.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `ModernJavaDemo.java`</summary>

```java
package DSA.JPMC.path.theory;

// JAVA 17 FEATURE: Record (Immutable data carrier)
record Transaction(String id, double amount) {}

public class ModernJavaDemo {
    public static void main(String[] args) {

        // JAVA 11 FEATURE: Local-variable type inference (var)
        var transactions = java.util.List.of(
            new Transaction("T1", 100.50),
            new Transaction("T2", 500.00)
        );

        // JAVA 17 FEATURE: Text Blocks (Multi-line strings using """)
        String jsonPayload = """
            {
                "status": "success",
                "count": 2
            }
            """;
        System.out.println("Payload:\n" + jsonPayload);

        // JAVA 8 FEATURE: Streams & Lambdas
        double total = transactions.stream()
            .mapToDouble(Transaction::amount) // Method reference
            .sum();

        System.out.println("Total Amount: " + total);
    }
}
```

</details>

### Debugging checkpoints

1. Log the input position and tracked state before and after each iteration.
2. Check the first, last, empty, duplicate, and no-solution cases.
3. State the invariant in one sentence and verify it after every update.
4. Confirm the returned value is the required representation, not an intermediate state.

---

## 5. Multi Catch Demo

**Class:** `MultiCatchDemo`
**Source:** [`MultiCatchDemo.java`](MultiCatchDemo.java)
**Pattern:** Java theory / design flow

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
This will cause an ArrayIndexOutOfBoundsException
This would cause an ArithmeticException (if it reached here)
Catching multiple unrelated exceptions in a single block using the '|' operator
The exception parameter 'e' is implicitly 'final' in a multi-catch block.
You cannot reassign it (e.g., e = new Exception() is illegal).
General fallback for anything else
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete exception-flow trace:

try block -> normal statement -> success path
    |
    +--> throw checked/unchecked exception
             |
             v
        matching catch handler -> recovery/logging
             |
             v
        finally/cleanup -> caller observes outcome
```

#### Pattern lens

`caller -> language/runtime rule -> object or resource state -> observed result`. Draw the state transition that explains the feature instead of memorizing an isolated syntax example.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `MultiCatchDemo.java`</summary>

```java
package DSA.JPMC.path.theory;

public class MultiCatchDemo {
    public static void main(String[] args) {
        try {
            int[] numbers = {1, 2, 3};
            // This will cause an ArrayIndexOutOfBoundsException
            System.out.println(numbers[5]);

            // This would cause an ArithmeticException (if it reached here)
            int result = 10 / 0;

        }
        // Catching multiple unrelated exceptions in a single block using the '|' operator
        catch (ArrayIndexOutOfBoundsException | ArithmeticException e) {

            // The exception parameter 'e' is implicitly 'final' in a multi-catch block.
            // You cannot reassign it (e.g., e = new Exception() is illegal).
            System.err.println("A mathematical or array index error occurred: " + e.getMessage());

        } catch (Exception e) {
            // General fallback for anything else
            System.err.println("Some other error occurred");
        }
    }
}
```

</details>

### Debugging checkpoints

1. Log the input position and tracked state before and after each iteration.
2. Check the first, last, empty, duplicate, and no-solution cases.
3. State the invariant in one sentence and verify it after every update.
4. Confirm the returned value is the required representation, not an intermediate state.

---

## 6. O O Ps Demo

**Class:** `OOPsDemo`
**Source:** [`OOPsDemo.java`](OOPsDemo.java)
**Pattern:** Java theory / design flow

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
1. ABSTRACTION: Hide implementation details. Expose only what's necessary.
2. ENCAPSULATION: Protect state. 'balance' can only be modified through controlled methods.
Abstract method forcing child classes to provide their own implementation
3. INHERITANCE: SavingsAccount reuses properties from BankAccount
4. POLYMORPHISM (Method Overriding): Unique behavior for the same method signature
Polymorphism in action: Same reference type (BankAccount), different runtime behavior
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete language-feature trace:

input/caller -> language rule or API -> intermediate object state -> output/exception
       |                    |                    |
       +-------------------->+------------------->+

Read the source statements in this order and attach each printed result to the state that produced it.
```

#### Pattern lens

`caller -> language/runtime rule -> object or resource state -> observed result`. Draw the state transition that explains the feature instead of memorizing an isolated syntax example.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `OOPsDemo.java`</summary>

```java
package DSA.JPMC.path.theory;

// 1. ABSTRACTION: Hide implementation details. Expose only what's necessary.
abstract class BankAccount {
    private String accountNumber;

    // 2. ENCAPSULATION: Protect state. 'balance' can only be modified through controlled methods.
    private double balance;

    public BankAccount(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount > 0) this.balance += amount;
    }

    public double getBalance() { return this.balance; }

    // Abstract method forcing child classes to provide their own implementation
    public abstract void calculateInterest();
}

// 3. INHERITANCE: SavingsAccount reuses properties from BankAccount
class SavingsAccount extends BankAccount {
    public SavingsAccount(String accountNum, double balance) { super(accountNum, balance); }

    // 4. POLYMORPHISM (Method Overriding): Unique behavior for the same method signature
    @Override
    public void calculateInterest() {
        System.out.println("Savings Interest: Adding 4% -> Current Balance: " + getBalance());
    }
}

class CorporateAccount extends BankAccount {
    public CorporateAccount(String accountNum, double balance) { super(accountNum, balance); }

    @Override
    public void calculateInterest() {
        System.out.println("Corporate Interest: Adding 1% -> Current Balance: " + getBalance());
    }
}

public class OOPsDemo {
    public static void main(String[] args) {
        // Polymorphism in action: Same reference type (BankAccount), different runtime behavior
        BankAccount personal = new SavingsAccount("SAV-123", 1000);
        BankAccount corporate = new CorporateAccount("CORP-999", 50000);

        personal.calculateInterest();
        corporate.calculateInterest();
    }
}
```

</details>

### Debugging checkpoints

1. Log the input position and tracked state before and after each iteration.
2. Check the first, last, empty, duplicate, and no-solution cases.
3. State the invariant in one sentence and verify it after every update.
4. Confirm the returned value is the required representation, not an intermediate state.

---

## 7. Sorting Demo

**Class:** `SortingDemo`
**Source:** [`SortingDemo.java`](SortingDemo.java)
**Pattern:** Java theory / design flow

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
Implementing Comparable defines the "Natural Order" (e.g., sorting by ID)
Overriding compareTo for Comparable
Natural order: Ascending by ID
1. COMPARABLE: Sorts using the class's compareTo method (Sorts by ID)
Output: [Bob($120000.0), Charlie($75000.0), Alice($90000.0)]
2. COMPARATOR: Custom sorting logic without touching the Employee class
Using Java 8 Lambda syntax to sort by Salary descending
Output: [Bob($120000.0), Alice($90000.0), Charlie($75000.0)]
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "Natural Order"

index :  0  1  2  3  4  5  6  7  8  9 10 11 12
value : N a t u r a l _ O r d e r
```

#### Generated execution canvas

```text
Concrete language-feature trace:

input/caller -> language rule or API -> intermediate object state -> output/exception
       |                    |                    |
       +-------------------->+------------------->+

Read the source statements in this order and attach each printed result to the state that produced it.
```

#### Pattern lens

`caller -> language/runtime rule -> object or resource state -> observed result`. Draw the state transition that explains the feature instead of memorizing an isolated syntax example.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `SortingDemo.java`</summary>

```java
package DSA.JPMC.path.theory;

import java.util.*;

// Implementing Comparable defines the "Natural Order" (e.g., sorting by ID)
class Employee implements Comparable<Employee> {
    int id;
    String name;
    double salary;

    public Employee(int id, String name, double salary) {
        this.id = id; this.name = name; this.salary = salary;
    }

    // Overriding compareTo for Comparable
    @Override
    public int compareTo(Employee other) {
        // Natural order: Ascending by ID
        return Integer.compare(this.id, other.id);
    }

    @Override
    public String toString() { return name + "($" + salary + ")"; }
}

public class SortingDemo {
    public static void main(String[] args) {
        List<Employee> list = new ArrayList<>(Arrays.asList(
            new Employee(3, "Alice", 90000),
            new Employee(1, "Bob", 120000),
            new Employee(2, "Charlie", 75000)
        ));

        // 1. COMPARABLE: Sorts using the class's compareTo method (Sorts by ID)
        Collections.sort(list);
        System.out.println("Natural Order (by ID): " + list);
        // Output: [Bob($120000.0), Charlie($75000.0), Alice($90000.0)]

        // 2. COMPARATOR: Custom sorting logic without touching the Employee class
        // Using Java 8 Lambda syntax to sort by Salary descending
        Comparator<Employee> salaryComparator = (e1, e2) -> Double.compare(e2.salary, e1.salary);

        list.sort(salaryComparator);
        System.out.println("Custom Order (by Salary DESC): " + list);
        // Output: [Bob($120000.0), Alice($90000.0), Charlie($75000.0)]
    }
}
```

</details>

### Debugging checkpoints

1. Log the input position and tracked state before and after each iteration.
2. Check the first, last, empty, duplicate, and no-solution cases.
3. State the invariant in one sentence and verify it after every update.
4. Confirm the returned value is the required representation, not an intermediate state.

---

## 8. Strategy Pattern Demo

**Class:** `StrategyPatternDemo`
**Source:** [`StrategyPatternDemo.java`](StrategyPatternDemo.java)
**Pattern:** Java theory / design flow

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
1. The Strategy Interface
2. Concrete Strategy A (Credit Card)
3. Concrete Strategy B (UPI/Crypto)
4. Context Class (Uses the strategy)
The method takes the strategy dynamically at runtime
Runtime decision: User selects UPI
Runtime decision: User selects Credit Card
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete strategy dispatch trace:

request -> Context holds Strategy interface
             |
             +--> ConcreteStrategyA.execute() -> result A
             +--> ConcreteStrategyB.execute() -> result B

Changing the strategy changes the behavior behind the same context call.
```

#### Pattern lens

`caller -> language/runtime rule -> object or resource state -> observed result`. Draw the state transition that explains the feature instead of memorizing an isolated syntax example.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `StrategyPatternDemo.java`</summary>

```java
package DSA.JPMC.path.theory;

import java.math.BigDecimal;

// 1. The Strategy Interface
interface PaymentStrategy {
    void pay(BigDecimal amount);
}

// 2. Concrete Strategy A (Credit Card)
class CreditCardStrategy implements PaymentStrategy {
    private String cardNumber;
    public CreditCardStrategy(String cardNumber) { this.cardNumber = cardNumber; }

    @Override
    public void pay(BigDecimal amount) {
        System.out.println("Paid $" + amount + " using Credit Card ending in " + cardNumber.substring(12));
    }
}

// 3. Concrete Strategy B (UPI/Crypto)
class UpiStrategy implements PaymentStrategy {
    private String upiId;
    public UpiStrategy(String upiId) { this.upiId = upiId; }

    @Override
    public void pay(BigDecimal amount) {
        System.out.println("Paid $" + amount + " using UPI ID: " + upiId);
    }
}

// 4. Context Class (Uses the strategy)
class ShoppingCart {
    private BigDecimal totalAmount = BigDecimal.ZERO;

    public void addAmount(BigDecimal amount) {
        totalAmount = totalAmount.add(amount);
    }

    // The method takes the strategy dynamically at runtime
    public void checkout(PaymentStrategy paymentMethod) {
        paymentMethod.pay(totalAmount);
    }
}

public class StrategyPatternDemo {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();
        cart.addAmount(new BigDecimal("150.00"));

        // Runtime decision: User selects UPI
        cart.checkout(new UpiStrategy("user@jpmc"));

        // Runtime decision: User selects Credit Card
        cart.checkout(new CreditCardStrategy("1234567890124444"));
    }
}
```

</details>

### Debugging checkpoints

1. Log the input position and tracked state before and after each iteration.
2. Check the first, last, empty, duplicate, and no-solution cases.
3. State the invariant in one sentence and verify it after every update.
4. Confirm the returned value is the required representation, not an intermediate state.

---

## 9. Try With Resources Demo

**Class:** `TryWithResourcesDemo`
**Source:** [`TryWithResourcesDemo.java`](TryWithResourcesDemo.java)
**Pattern:** Java theory / design flow

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
The resource (BufferedReader) is declared inside the parentheses of the try block.
Once the block finishes (normally or via exception), reader.close() is called automatically.
This catches both the exception from reading the file AND
any exception thrown during the automatic closing of the resource.
NO 'finally' block needed!
```

</details>

### Concrete visual dry run

#### Generated execution canvas

```text
Concrete exception-flow trace:

try block -> normal statement -> success path
    |
    +--> throw checked/unchecked exception
             |
             v
        matching catch handler -> recovery/logging
             |
             v
        finally/cleanup -> caller observes outcome
```

#### Pattern lens

`caller -> language/runtime rule -> object or resource state -> observed result`. Draw the state transition that explains the feature instead of memorizing an isolated syntax example.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `TryWithResourcesDemo.java`</summary>

```java
package DSA.JPMC.path.theory;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TryWithResourcesDemo {
    public static void main(String[] args) {

        // The resource (BufferedReader) is declared inside the parentheses of the try block.
        // Once the block finishes (normally or via exception), reader.close() is called automatically.
        try (BufferedReader reader = new BufferedReader(new FileReader("test.txt"))) {

            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            // This catches both the exception from reading the file AND
            // any exception thrown during the automatic closing of the resource.
            System.err.println("Error reading the file: " + e.getMessage());
        }

        // NO 'finally' block needed!
    }
}
```

</details>

### Debugging checkpoints

1. Log the input position and tracked state before and after each iteration.
2. Check the first, last, empty, duplicate, and no-solution cases.
3. State the invariant in one sentence and verify it after every update.
4. Confirm the returned value is the required representation, not an intermediate state.

---
