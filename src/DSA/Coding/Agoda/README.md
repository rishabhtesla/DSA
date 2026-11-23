# Agoda API / OA Problems: Visual Problem Guide

This directory contains **4 distinct source-backed exercises or interview problems**. Each entry keeps the implementation in the repository as the source of truth and documents the question, examples, approach, visual state changes, complexity, exact solution code, and debugging checkpoints.

## How to study each entry

```text
question -> examples/constraints -> approach -> invariant
         -> visual dry run -> exact code -> complexity -> debugging
```

Do not start by memorizing the code. First identify what each variable or data structure represents before and after one step. Then use the source-linked implementation to compare your solution.

## Directory index

| # | Question / class | Source | Pattern |
|---:|---|---|---|
| 1 | COUNTRY POPULATION DENSITY API | [`CountryPopulationDensitySolution.java`](CountryPopulationDensitySolution.java) | Interview system / algorithm design |
| 2 | Maximum Sum of Strengths | [`MaximumSumOfStrengthsSolution.java`](MaximumSumOfStrengthsSolution.java) | Interview system / algorithm design |
| 3 | PALINDROME COUNT | [`PalindromicSubstringsSolution.java`](PalindromicSubstringsSolution.java) | Interview system / algorithm design |
| 4 | Country Phone Number Formatter | [`PhoneNumberFormatterSolution.java`](PhoneNumberFormatterSolution.java) | Interview system / algorithm design |

---

## 1. COUNTRY POPULATION DENSITY API

**Class:** `CountryPopulationDensitySolution`
**Source:** [`CountryPopulationDensitySolution.java`](CountryPopulationDensitySolution.java)
**Pattern:** Interview system / algorithm design

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
QUESTION 1: COUNTRY POPULATION DENSITY API
Problem Statement:
Query an API for country information and calculate population density.
Make a request to https://jsonmock.hackerrank.com/api/countries?name={name}
where {name} is the country you are searching for.

The API returns a JSON object where the 'data' field contains either:
  - An empty array if the country is not found.
  - An array with a single object containing country details.

When a country is found, the relevant properties are:
  - population: the number of people in the country.
  - area: the land area of the country.

Formula:
  populationDensity = population / area

Return:
  - Round the result to the nearest integer.
  - If the country is not found (empty data array), return -1.

Constraints:
  - There will be either 1 or 0 records in data.

LOGIC EXPLANATION:
1. URL Encoding:
   Countries with spaces (e.g., "Sri Lanka") must be percent-encoded to
   prevent malformed URI exceptions during HTTP request building.

2. HTTP Request:
   Uses Java 11+ java.net.http.HttpClient directly to avoid depending on
   external JSON libraries (like Jackson or Gson), ensuring seamless
   compilation inside HackerRank's default sandbox.

3. Response Parsing via Regex:
   - Locates the "data" JSON key and checks the enclosing array [ ... ].
   - If empty (i.e. "[]"), returns -1 immediately.
   - Extracts the values of "population" and "area" via regular expressions.

4. Calculation & Rounding:
   - Performs division using floating-point types: (double) population / (double) area.
   - Uses Math.round() to round to the nearest whole integer.

DRY RUN:
Input: name = "india"

Step 1: Encoded URI -> "https://jsonmock.hackerrank.com/api/countries?name=india"
Step 2: HTTP GET call executes and returns response body.
Step 3: Check "data" field:
        dataContent contains country object -> not empty.
Step 4: Regex extracts:
        population = 1275840000.0
        area = 3287590.0
Step 5: Division:
        1275840000.0 / 3287590.0 = 388.07758...
Step 6: Math.round(388.07758...) = 388
Return: 388

Edge Case (Country Not Found):
Input: name = "notacountry"
Step 1: API returns { "page": 1, "data": [] }
Step 2: Content inside [ ... ] is empty.
Return: -1

Locate "data" array
Extract numeric values for population and area
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "india"

index : 0 1 2 3 4
value : i n d i a
```

#### Actual state trace from the source

```text
DRY RUN:
Input: name = "india"

Step 1: Encoded URI -> "https://jsonmock.hackerrank.com/api/countries?name=india"
Step 2: HTTP GET call executes and returns response body.
Step 3: Check "data" field:
        dataContent contains country object -> not empty.
Step 4: Regex extracts:
        population = 1275840000.0
        area = 3287590.0
Step 5: Division:
        1275840000.0 / 3287590.0 = 388.07758...
Step 6: Math.round(388.07758...) = 388
Return: 388

Edge Case (Country Not Found):
Input: name = "notacountry"
Step 1: API returns { "page": 1, "data": [] }
Step 2: Content inside [ ... ] is empty.
Return: -1

Locate "data" array
Extract numeric values for population and area
```

#### Pattern lens

`request/input -> validation -> derived state or priority -> decision/update -> response`. For stateful designs, draw the state before and after every operation and include failure or boundary cases.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `CountryPopulationDensitySolution.java`</summary>

```java
package DSA.Coding.Agoda;

import java.io.*;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/*
 * ============================================================================
 * QUESTION 1: COUNTRY POPULATION DENSITY API
 * ============================================================================
 * Problem Statement:
 * Query an API for country information and calculate population density[cite: 1].
 * Make a request to https://jsonmock.hackerrank.com/api/countries?name={name}
 * where {name} is the country you are searching for[cite: 1].
 *
 * The API returns a JSON object where the 'data' field contains either:
 *   - An empty array if the country is not found[cite: 1].
 *   - An array with a single object containing country details[cite: 1].
 *
 * When a country is found, the relevant properties are:
 *   - population: the number of people in the country[cite: 1].
 *   - area: the land area of the country[cite: 1].
 *
 * Formula:
 *   populationDensity = population / area[cite: 1]
 *
 * Return:
 *   - Round the result to the nearest integer[cite: 1, 4].
 *   - If the country is not found (empty data array), return -1[cite: 1, 4].
 *
 * Constraints:
 *   - There will be either 1 or 0 records in data[cite: 4].
 * ============================================================================
 */

class CountryDensityResult {

    /*
     * ------------------------------------------------------------------------
     * LOGIC EXPLANATION:
     * ------------------------------------------------------------------------
     * 1. URL Encoding:
     *    Countries with spaces (e.g., "Sri Lanka") must be percent-encoded to
     *    prevent malformed URI exceptions during HTTP request building.
     *
     * 2. HTTP Request:
     *    Uses Java 11+ java.net.http.HttpClient directly to avoid depending on
     *    external JSON libraries (like Jackson or Gson), ensuring seamless
     *    compilation inside HackerRank's default sandbox.
     *
     * 3. Response Parsing via Regex:
     *    - Locates the "data" JSON key and checks the enclosing array [ ... ].
     *    - If empty (i.e. "[]"), returns -1 immediately[cite: 1, 4].
     *    - Extracts the values of "population" and "area" via regular expressions.
     *
     * 4. Calculation & Rounding:
     *    - Performs division using floating-point types: (double) population / (double) area.
     *    - Uses Math.round() to round to the nearest whole integer[cite: 1, 4].
     *
     * ------------------------------------------------------------------------
     * DRY RUN:
     * ------------------------------------------------------------------------
     * Input: name = "india"
     *
     * Step 1: Encoded URI -> "https://jsonmock.hackerrank.com/api/countries?name=india"
     * Step 2: HTTP GET call executes and returns response body.
     * Step 3: Check "data" field:
     *         dataContent contains country object -> not empty.
     * Step 4: Regex extracts:
     *         population = 1275840000.0[cite: 3]
     *         area = 3287590.0[cite: 3]
     * Step 5: Division:
     *         1275840000.0 / 3287590.0 = 388.07758...[cite: 3]
     * Step 6: Math.round(388.07758...) = 388[cite: 3]
     * Return: 388[cite: 3]
     *
     * Edge Case (Country Not Found):
     * Input: name = "notacountry"
     * Step 1: API returns { "page": 1, "data": [] }
     * Step 2: Content inside [ ... ] is empty.
     * Return: -1[cite: 1, 4]
     * ------------------------------------------------------------------------
     */
    public static int getPopulationDensity(String name) {
        if (name == null || name.trim().isEmpty()) {
            return -1;
        }

        try {
            String encodedName = URLEncoder.encode(name.trim(), StandardCharsets.UTF_8);
            String url = "https://jsonmock.hackerrank.com/api/countries?name=" + encodedName;

            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            String json = response.body();

            // Locate "data" array
            int dataIndex = json.indexOf("\"data\"");
            if (dataIndex == -1) {
                return -1;
            }

            int openBracket = json.indexOf('[', dataIndex);
            int closeBracket = json.lastIndexOf(']');
            if (openBracket == -1 || closeBracket == -1 || openBracket >= closeBracket) {
                return -1;
            }

            String dataContent = json.substring(openBracket + 1, closeBracket).trim();
            if (dataContent.isEmpty()) {
                return -1;
            }

            // Extract numeric values for population and area
            Pattern popPattern = Pattern.compile("\"population\"\\s*:\\s*([0-9]+(?:\\.[0-9]+)?)");
            Pattern areaPattern = Pattern.compile("\"area\"\\s*:\\s*([0-9]+(?:\\.[0-9]+)?)");

            Matcher popMatcher = popPattern.matcher(dataContent);
            Matcher areaMatcher = areaPattern.matcher(dataContent);

            if (popMatcher.find() && areaMatcher.find()) {
                double population = Double.parseDouble(popMatcher.group(1));
                double area = Double.parseDouble(areaMatcher.group(1));

                if (area <= 0) {
                    return -1;
                }

                return (int) Math.round(population / area);
            }

            return -1;
        } catch (Exception e) {
            return -1;
        }
    }
}

public class CountryPopulationDensitySolution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        String outputPath = System.getenv("OUTPUT_PATH");
        BufferedWriter bufferedWriter;
        if (outputPath != null) {
            bufferedWriter = new BufferedWriter(new FileWriter(outputPath));
        } else {
            bufferedWriter = new BufferedWriter(new OutputStreamWriter(System.out));
        }

        String name = bufferedReader.readLine();

        int result = CountryDensityResult.getPopulationDensity(name);

        bufferedWriter.write(String.valueOf(result));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}
```

</details>

### Debugging checkpoints

1. Validate inputs before changing state.
2. Log the state transition for one representative operation.
3. Test repeated operations, empty state, capacity limits, and failure responses.
4. Check time and space cost under the stated maximum input.

---

## 2. Maximum Sum of Strengths

**Class:** `MaximumSumOfStrengthsSolution`
**Source:** [`MaximumSumOfStrengthsSolution.java`](MaximumSumOfStrengthsSolution.java)
**Pattern:** Interview system / algorithm design

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
QUESTION 1: Maximum Sum of Strengths
Given an array of n integers, you can perform the following operation any
number of times:
  1. Choose any index i (0 <= i < n - 1) and swap arr[i] and arr[i + 1].
  2. Each element can be swapped at most once during the process.

The strength of an index i is defined as arr[i] * (i + 1) using 0-based indexing.
Return the maximum possible total sum of strengths after optimal swaps:
       sum(arr[i] * (i + 1)) for i = 0 to n - 1

Constraints:
  - 1 <= n <= 10^5
  - 1 <= arr[i] <= 10^5

APPROACH & LOGIC
1. Crucial Rule: "Each element can be swapped at most once."
   This implies you can only choose to swap DISJOINT adjacent pairs.
   For instance, if you swap (arr[0], arr[1]), you CANNOT swap (arr[1], arr[2]).

2. Dynamic Programming Formulation:
   At each position i, you have two choices:
     - Choice A: Do not swap arr[i] with arr[i - 1].
       Contribution added: arr[i] * (i + 1)
       The previous element arr[i - 1] could either have been swapped with arr[i - 2]
       or kept unswapped.
     - Choice B: Swap arr[i] with arr[i - 1].
       This requires arr[i - 1] to NOT have been swapped with arr[i - 2].
       Swapping them exchanges their multipliers:
         arr[i - 1] gets multiplier (i + 1)
         arr[i]     gets multiplier i

3. Space-Optimized DP:
   Maintain two values for the prefix ending at the current index:
     - prev0: Max sum where the current element is NOT swapped with its left neighbor.
     - prev1: Max sum where the current element IS swapped with its left neighbor.

   Time Complexity: O(n)
   Space Complexity: O(1)

DRY RUN: arr = [2, 1, 4, 3], n = 4
- Base at index 0:
    prev0 = 2 * 1 = 2
    prev1 = -infinity

- Step at index 1: (val = 1, prev_val = 2)
    next0 = max(2, -inf) + 1 * 2 = 4
    next1 = 1 * 1 + 2 * 2 = 5   (swap arr[0] and arr[1])
    State: prev0 = 4, prev1 = 5

- Step at index 2: (val = 4, prev_val = 1, mult_prev = 2, mult_cur = 3)
    next0 = max(4, 5) + 4 * 3 = 5 + 12 = 17
    next1 = prev0 - (1 * 2) + (4 * 2) + (1 * 3) = 4 - 2 + 8 + 3 = 13
    State: prev0 = 17, prev1 = 13

- Step at index 3: (val = 3, prev_val = 4, mult_prev = 3, mult_cur = 4)
    next0 = max(17, 13) + 3 * 4 = 17 + 12 = 29
    next1 = prev0 - (4 * 3) + (3 * 3) + (4 * 4) = 17 - 12 + 9 + 16 = 30
    State: prev0 = 29, prev1 = 30

Result = max(29, 30) = 30 (Swaps: [0, 1] and [2, 3] -> final arr = [1, 2, 3, 4])

State tracking:
prev0: max sum of prefix where the current element is NOT swapped with its left neighbor
prev1: max sum of prefix where the current element IS swapped with its left neighbor
Base case for index 1
Iterate through index 2 to n - 1
Choice 1: Don't swap arr[i] with arr[i - 1]
Choice 2: Swap arr[i] with arr[i - 1] (arr[i - 1] must NOT have been swapped)
```

</details>

### Concrete visual dry run

#### Actual state trace from the source

```text
DRY RUN: arr = [2, 1, 4, 3], n = 4
- Base at index 0:
    prev0 = 2 * 1 = 2
    prev1 = -infinity

- Step at index 1: (val = 1, prev_val = 2)
    next0 = max(2, -inf) + 1 * 2 = 4
    next1 = 1 * 1 + 2 * 2 = 5   (swap arr[0] and arr[1])
    State: prev0 = 4, prev1 = 5

- Step at index 2: (val = 4, prev_val = 1, mult_prev = 2, mult_cur = 3)
    next0 = max(4, 5) + 4 * 3 = 5 + 12 = 17
    next1 = prev0 - (1 * 2) + (4 * 2) + (1 * 3) = 4 - 2 + 8 + 3 = 13
    State: prev0 = 17, prev1 = 13

- Step at index 3: (val = 3, prev_val = 4, mult_prev = 3, mult_cur = 4)
    next0 = max(17, 13) + 3 * 4 = 17 + 12 = 29
    next1 = prev0 - (4 * 3) + (3 * 3) + (4 * 4) = 17 - 12 + 9 + 16 = 30
    State: prev0 = 29, prev1 = 30

Result = max(29, 30) = 30 (Swaps: [0, 1] and [2, 3] -> final arr = [1, 2, 3, 4])

State tracking:
prev0: max sum of prefix where the current element is NOT swapped with its left neighbor
prev1: max sum of prefix where the current element IS swapped with its left neighbor
Base case for index 1
Iterate through index 2 to n - 1
Choice 1: Don't swap arr[i] with arr[i - 1]
Choice 2: Swap arr[i] with arr[i - 1] (arr[i - 1] must NOT have been swapped)
```

#### Pattern lens

`request/input -> validation -> derived state or priority -> decision/update -> response`. For stateful designs, draw the state before and after every operation and include failure or boundary cases.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| Time Complexity: O(n) |
| Space Complexity: O(1) |

### Exact solution code

<details>
<summary>Open `MaximumSumOfStrengthsSolution.java`</summary>

```java
package DSA.Coding.Agoda;

import java.util.Arrays;
import java.util.List;

/*
 * ============================================================================
 * QUESTION 1: Maximum Sum of Strengths
 * ============================================================================
 * Given an array of n integers, you can perform the following operation any
 * number of times:
 *   1. Choose any index i (0 <= i < n - 1) and swap arr[i] and arr[i + 1].
 *   2. Each element can be swapped at most once during the process.
 *
 * The strength of an index i is defined as arr[i] * (i + 1) using 0-based indexing.
 * Return the maximum possible total sum of strengths after optimal swaps:
 *        sum(arr[i] * (i + 1)) for i = 0 to n - 1
 *
 * Constraints:
 *   - 1 <= n <= 10^5
 *   - 1 <= arr[i] <= 10^5
 *
 * ============================================================================
 * APPROACH & LOGIC
 * ============================================================================
 * 1. Crucial Rule: "Each element can be swapped at most once."
 *    This implies you can only choose to swap DISJOINT adjacent pairs.
 *    For instance, if you swap (arr[0], arr[1]), you CANNOT swap (arr[1], arr[2]).
 *
 * 2. Dynamic Programming Formulation:
 *    At each position i, you have two choices:
 *      - Choice A: Do not swap arr[i] with arr[i - 1].
 *        Contribution added: arr[i] * (i + 1)
 *        The previous element arr[i - 1] could either have been swapped with arr[i - 2]
 *        or kept unswapped.
 *      - Choice B: Swap arr[i] with arr[i - 1].
 *        This requires arr[i - 1] to NOT have been swapped with arr[i - 2].
 *        Swapping them exchanges their multipliers:
 *          arr[i - 1] gets multiplier (i + 1)
 *          arr[i]     gets multiplier i
 *
 * 3. Space-Optimized DP:
 *    Maintain two values for the prefix ending at the current index:
 *      - prev0: Max sum where the current element is NOT swapped with its left neighbor.
 *      - prev1: Max sum where the current element IS swapped with its left neighbor.
 *
 *    Time Complexity: O(n)
 *    Space Complexity: O(1)
 *
 * ============================================================================
 * DRY RUN: arr = [2, 1, 4, 3], n = 4
 * ============================================================================
 * - Base at index 0:
 *     prev0 = 2 * 1 = 2
 *     prev1 = -infinity
 *
 * - Step at index 1: (val = 1, prev_val = 2)
 *     next0 = max(2, -inf) + 1 * 2 = 4
 *     next1 = 1 * 1 + 2 * 2 = 5   (swap arr[0] and arr[1])
 *     State: prev0 = 4, prev1 = 5
 *
 * - Step at index 2: (val = 4, prev_val = 1, mult_prev = 2, mult_cur = 3)
 *     next0 = max(4, 5) + 4 * 3 = 5 + 12 = 17
 *     next1 = prev0 - (1 * 2) + (4 * 2) + (1 * 3) = 4 - 2 + 8 + 3 = 13
 *     State: prev0 = 17, prev1 = 13
 *
 * - Step at index 3: (val = 3, prev_val = 4, mult_prev = 3, mult_cur = 4)
 *     next0 = max(17, 13) + 3 * 4 = 17 + 12 = 29
 *     next1 = prev0 - (4 * 3) + (3 * 3) + (4 * 4) = 17 - 12 + 9 + 16 = 30
 *     State: prev0 = 29, prev1 = 30
 *
 * Result = max(29, 30) = 30 (Swaps: [0, 1] and [2, 3] -> final arr = [1, 2, 3, 4])
 * ============================================================================
 */

public class MaximumSumOfStrengthsSolution {

    public static long getMaximumSumOfStrengths(List<Integer> arr) {
        int n = arr.size();
        if (n == 0) return 0L;
        if (n == 1) return (long) arr.get(0);

        // State tracking:
        // prev0: max sum of prefix where the current element is NOT swapped with its left neighbor
        // prev1: max sum of prefix where the current element IS swapped with its left neighbor
        long prev0 = (long) arr.get(0) * 1;
        long prev1 = Long.MIN_VALUE;

        // Base case for index 1
        long cur0 = Math.max(prev0, prev1) + (long) arr.get(1) * 2;
        long cur1 = (long) arr.get(1) * 1 + (long) arr.get(0) * 2;

        prev0 = cur0;
        prev1 = cur1;

        // Iterate through index 2 to n - 1
        for (int i = 2; i < n; i++) {
            long val_i = arr.get(i);
            long val_prev = arr.get(i - 1);
            long mult_i = i + 1;
            long mult_prev = i;

            // Choice 1: Don't swap arr[i] with arr[i - 1]
            long next0 = Math.max(prev0, prev1) + (val_i * mult_i);

            // Choice 2: Swap arr[i] with arr[i - 1] (arr[i - 1] must NOT have been swapped)
            long next1 = prev0 - (val_prev * mult_prev) + (val_i * mult_prev) + (val_prev * mult_i);

            prev0 = next0;
            prev1 = next1;
        }

        return Math.max(prev0, prev1);
    }

    public static void main(String[] args) {
        List<Integer> sample1 = Arrays.asList(2, 1, 4, 3);
        System.out.println("Output for [2, 1, 4, 3]: " + getMaximumSumOfStrengths(sample1)); // Expected: 30

        List<Integer> sample2 = Arrays.asList(1, 9, 7, 3, 2);
        System.out.println("Output for [1, 9, 7, 3, 2]: " + getMaximumSumOfStrengths(sample2)); // Expected: 65
    }
}
```

</details>

### Debugging checkpoints

1. Validate inputs before changing state.
2. Log the state transition for one representative operation.
3. Test repeated operations, empty state, capacity limits, and failure responses.
4. Check time and space cost under the stated maximum input.

---

## 3. PALINDROME COUNT

**Class:** `PalindromicSubstringsSolution`
**Source:** [`PalindromicSubstringsSolution.java`](PalindromicSubstringsSolution.java)
**Pattern:** Interview system / algorithm design

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
QUESTION 2: PALINDROME COUNT
Problem Statement:
A palindrome is a string that reads the same forwards and backwards, such as
121 or tacocat. A substring is a continuous sequence of characters
within a string. Given a string s, return how many unique substrings
of s are palindromes.

Example:
  s = "mokkori"
  Palindromic substrings: [m, o, k, k, o, r, i, kk, okko]
  Distinct set: {m, o, k, r, i, kk, okko} -> Count = 7

Constraints:
  - 1 <= |s| <= 5000
  - Each character s[i] is in the range ascii[a-z]

LOGIC EXPLANATION:
1. Palindrome Centers:
   Every palindrome expands outwards symmetrically from a center:
     - Odd-length: centered on a single character (indices i, i)
     - Even-length: centered between two characters (indices i, i + 1)
   A string of length n has 2n - 1 possible centers.

2. Two-Pointer Expansion:
   For each center, expand pointers `left` and `right` outward as long as
   left >= 0, right < n, and s.charAt(left) == s.charAt(right).
   Each valid expansion step represents a newly discovered palindrome.

3. Distinct Palindromes:
   Insert every valid palindromic substring into a `HashSet<String>`.
   The Set inherently discards duplicate occurrences of the same substring
   (e.g., repeating individual characters 'k' and 'o' in "mokkori").

4. Complexity:
   - Time Complexity: O(n^2) expansion steps.
   - Space Complexity: O(total unique palindromic characters). A string
     of length n contains at most n distinct palindromic substrings.

DRY RUN:
Input: s = "mokkori", n = 7
Set: {}

Index 0 ('m'):
  - Odd (0, 0): "m" matches -> Set: {"m"}
  - Even (0, 1): 'm' != 'o' -> stop

Index 1 ('o'):
  - Odd (1, 1): "o" matches -> Set: {"m", "o"}
  - Even (1, 2): 'o' != 'k' -> stop

Index 2 ('k'):
  - Odd (2, 2): "k" matches -> Set: {"m", "o", "k"}
  - Even (2, 3):
      Step 1: s[2]=='k' == s[3]=='k' -> "kk" matches -> Set: {"m", "o", "k", "kk"}
      Step 2: expand to (1, 4): s[1]=='o' == s[4]=='o' -> "okko" matches -> Set: {"m", "o", "k", "kk", "okko"}
      Step 3: expand to (0, 5): s[0]=='m' != s[5]=='r' -> stop

Index 3 ('k'):
  - Odd (3, 3): "k" matches -> already in Set
  - Even (3, 4): 'k' != 'o' -> stop

Index 4 ('o'):
  - Odd (4, 4): "o" matches -> already in Set
  - Even (4, 5): 'o' != 'r' -> stop

Index 5 ('r'):
  - Odd (5, 5): "r" matches -> Set: {"m", "o", "k", "kk", "okko", "r"}
  - Even (5, 6): 'r' != 'i' -> stop

Index 6 ('i'):
  - Odd (6, 6): "i" matches -> Set: {"m", "o", "k", "kk", "okko", "r", "i"}
  - Even: right pointer out of bounds

Final Set elements: {"m", "o", "k", "r", "i", "kk", "okko"}
Final Set size: 7
Return: 7

Odd length expansion
Even length expansion
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "mokkori"

index : 0 1 2 3 4 5 6
value : m o k k o r i
```

#### Actual state trace from the source

```text
DRY RUN:
Input: s = "mokkori", n = 7
Set: {}

Index 0 ('m'):
  - Odd (0, 0): "m" matches -> Set: {"m"}
  - Even (0, 1): 'm' != 'o' -> stop

Index 1 ('o'):
  - Odd (1, 1): "o" matches -> Set: {"m", "o"}
  - Even (1, 2): 'o' != 'k' -> stop

Index 2 ('k'):
  - Odd (2, 2): "k" matches -> Set: {"m", "o", "k"}
  - Even (2, 3):
      Step 1: s[2]=='k' == s[3]=='k' -> "kk" matches -> Set: {"m", "o", "k", "kk"}
      Step 2: expand to (1, 4): s[1]=='o' == s[4]=='o' -> "okko" matches -> Set: {"m", "o", "k", "kk", "okko"}
      Step 3: expand to (0, 5): s[0]=='m' != s[5]=='r' -> stop

Index 3 ('k'):
  - Odd (3, 3): "k" matches -> already in Set
  - Even (3, 4): 'k' != 'o' -> stop

Index 4 ('o'):
  - Odd (4, 4): "o" matches -> already in Set
  - Even (4, 5): 'o' != 'r' -> stop

Index 5 ('r'):
  - Odd (5, 5): "r" matches -> Set: {"m", "o", "k", "kk", "okko", "r"}
  - Even (5, 6): 'r' != 'i' -> stop

Index 6 ('i'):
  - Odd (6, 6): "i" matches -> Set: {"m", "o", "k", "kk", "okko", "r", "i"}
  - Even: right pointer out of bounds

Final Set elements: {"m", "o", "k", "r", "i", "kk", "okko"}
Final Set size: 7
Return: 7

Odd length expansion
Even length expansion
```

#### Pattern lens

`request/input -> validation -> derived state or priority -> decision/update -> response`. For stateful designs, draw the state before and after every operation and include failure or boundary cases.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

| Source complexity note |
|---|
| 4. Complexity: |
| Time Complexity: O(n^2) expansion steps. |
| Space Complexity: O(total unique palindromic characters). A string |

### Exact solution code

<details>
<summary>Open `PalindromicSubstringsSolution.java`</summary>

```java
package DSA.Coding.Agoda;

import java.io.*;
import java.util.HashSet;
import java.util.Set;

/*
 * ============================================================================
 * QUESTION 2: PALINDROME COUNT
 * ============================================================================
 * Problem Statement:
 * A palindrome is a string that reads the same forwards and backwards, such as
 * 121 or tacocat[cite: 5]. A substring is a continuous sequence of characters
 * within a string[cite: 5]. Given a string s, return how many unique substrings
 * of s are palindromes[cite: 5].
 *
 * Example:
 *   s = "mokkori"[cite: 5]
 *   Palindromic substrings: [m, o, k, k, o, r, i, kk, okko][cite: 5]
 *   Distinct set: {m, o, k, r, i, kk, okko} -> Count = 7[cite: 5]
 *
 * Constraints:
 *   - 1 <= |s| <= 5000[cite: 5]
 *   - Each character s[i] is in the range ascii[a-z][cite: 5]
 * ============================================================================
 */

class PalindromeResult {

    /*
     * ------------------------------------------------------------------------
     * LOGIC EXPLANATION:
     * ------------------------------------------------------------------------
     * 1. Palindrome Centers:
     *    Every palindrome expands outwards symmetrically from a center:
     *      - Odd-length: centered on a single character (indices i, i)
     *      - Even-length: centered between two characters (indices i, i + 1)
     *    A string of length n has 2n - 1 possible centers.
     *
     * 2. Two-Pointer Expansion:
     *    For each center, expand pointers `left` and `right` outward as long as
     *    left >= 0, right < n, and s.charAt(left) == s.charAt(right).
     *    Each valid expansion step represents a newly discovered palindrome.
     *
     * 3. Distinct Palindromes:
     *    Insert every valid palindromic substring into a `HashSet<String>`.
     *    The Set inherently discards duplicate occurrences of the same substring
     *    (e.g., repeating individual characters 'k' and 'o' in "mokkori").
     *
     * 4. Complexity:
     *    - Time Complexity: O(n^2) expansion steps.
     *    - Space Complexity: O(total unique palindromic characters). A string
     *      of length n contains at most n distinct palindromic substrings.
     *
     * ------------------------------------------------------------------------
     * DRY RUN:
     * ------------------------------------------------------------------------
     * Input: s = "mokkori", n = 7[cite: 5]
     * Set: {}
     *
     * Index 0 ('m'):
     *   - Odd (0, 0): "m" matches -> Set: {"m"}
     *   - Even (0, 1): 'm' != 'o' -> stop
     *
     * Index 1 ('o'):
     *   - Odd (1, 1): "o" matches -> Set: {"m", "o"}
     *   - Even (1, 2): 'o' != 'k' -> stop
     *
     * Index 2 ('k'):
     *   - Odd (2, 2): "k" matches -> Set: {"m", "o", "k"}
     *   - Even (2, 3):
     *       Step 1: s[2]=='k' == s[3]=='k' -> "kk" matches -> Set: {"m", "o", "k", "kk"}
     *       Step 2: expand to (1, 4): s[1]=='o' == s[4]=='o' -> "okko" matches -> Set: {"m", "o", "k", "kk", "okko"}
     *       Step 3: expand to (0, 5): s[0]=='m' != s[5]=='r' -> stop
     *
     * Index 3 ('k'):
     *   - Odd (3, 3): "k" matches -> already in Set
     *   - Even (3, 4): 'k' != 'o' -> stop
     *
     * Index 4 ('o'):
     *   - Odd (4, 4): "o" matches -> already in Set
     *   - Even (4, 5): 'o' != 'r' -> stop
     *
     * Index 5 ('r'):
     *   - Odd (5, 5): "r" matches -> Set: {"m", "o", "k", "kk", "okko", "r"}
     *   - Even (5, 6): 'r' != 'i' -> stop
     *
     * Index 6 ('i'):
     *   - Odd (6, 6): "i" matches -> Set: {"m", "o", "k", "kk", "okko", "r", "i"}
     *   - Even: right pointer out of bounds
     *
     * Final Set elements: {"m", "o", "k", "r", "i", "kk", "okko"}[cite: 5]
     * Final Set size: 7[cite: 5]
     * Return: 7[cite: 5]
     * ------------------------------------------------------------------------
     */
    public static int palindrome(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }

        int n = s.length();
        Set<String> uniquePalindromes = new HashSet<>();

        for (int i = 0; i < n; i++) {
            // Odd length expansion
            expand(s, i, i, uniquePalindromes);

            // Even length expansion
            expand(s, i, i + 1, uniquePalindromes);
        }

        return uniquePalindromes.size();
    }

    private static void expand(String s, int left, int right, Set<String> uniquePalindromes) {
        int n = s.length();
        while (left >= 0 && right < n && s.charAt(left) == s.charAt(right)) {
            uniquePalindromes.add(s.substring(left, right + 1));
            left--;
            right++;
        }
    }
}

public class PalindromicSubstringsSolution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        String outputPath = System.getenv("OUTPUT_PATH");
        BufferedWriter bufferedWriter;
        if (outputPath != null) {
            bufferedWriter = new BufferedWriter(new FileWriter(outputPath));
        } else {
            bufferedWriter = new BufferedWriter(new OutputStreamWriter(System.out));
        }

        String s = bufferedReader.readLine();

        int result = PalindromeResult.palindrome(s);

        bufferedWriter.write(String.valueOf(result));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}
```

</details>

### Debugging checkpoints

1. Validate inputs before changing state.
2. Log the state transition for one representative operation.
3. Test repeated operations, empty state, capacity limits, and failure responses.
4. Check time and space cost under the stated maximum input.

---

## 4. Country Phone Number Formatter

**Class:** `PhoneNumberFormatterSolution`
**Source:** [`PhoneNumberFormatterSolution.java`](PhoneNumberFormatterSolution.java)
**Pattern:** Interview system / algorithm design

### Question, examples, and approach

<details>
<summary>Open the source explanation</summary>

```text
QUESTION 2: Country Phone Number Formatter
Given a country name and a phone number:
  1. Query the API at:
     https://jsonmock.hackerrank.com/api/countries?name=<country>
  2. If multiple calling codes exist, choose the code at the HIGHEST INDEX (the last one).
  3. Format the phone number as: "+<Calling Code> <Phone Number>" (e.g., "+1 765355443").
  4. Return "-1" if the country data array is empty or no valid calling code is found.

APPROACH & LOGIC
1. URL Encoding:
   Country names can contain spaces (e.g., "United States"). Encode using URLEncoder.

2. HTTP Request:
   Use Java's built-in `HttpURLConnection` to execute a GET request and read response body.

3. JSON Parsing:
   Avoid external dependency issues by parsing via substring and Regex:
     - Verify `"data":[]` is not empty.
     - Locate the section `"callingCodes":[ ... ]`.
     - Match all quoted elements inside using regex `\"([^\"]+)\"`.
     - Track the last matched group (which gives the calling code at the highest index).

4. Error Handling:
   Wrap in a try-catch block to handle non-200 responses, network timeouts, or malformed JSON,
   defaulting to "-1".

DRY RUN: country = "Afghanistan", phoneNumber = "656445445"
- URL: https://jsonmock.hackerrank.com/api/countries?name=Afghanistan
- Response contains:
    "data": [
      {
        "name": "Afghanistan",
        "callingCodes": ["93"],
        ...
      }
    ]
- "data":[] check: False (records exist).
- callingCodes substring: ["93"]
- Regex extracts: "93". Since it's the only one, highest index = "93".
- Result formatted: "+" + "93" + " " + "656445445" -> "+93 656445445"

Encode the country parameter to safely handle spaces and special symbols
Check if country record was not found
Locate callingCodes segment
Extract all string values inside callingCodes; keep track of the last element
Expected output: +93 656445445
```

</details>

### Concrete visual dry run

#### Character-level view

```text
Input string: "United States"

index :  0  1  2  3  4  5  6  7  8  9 10 11 12
value : U n i t e d _ S t a t e s
```

#### Actual state trace from the source

```text
DRY RUN: country = "Afghanistan", phoneNumber = "656445445"
- URL: https://jsonmock.hackerrank.com/api/countries?name=Afghanistan
- Response contains:
    "data": [
      {
        "name": "Afghanistan",
        "callingCodes": ["93"],
        ...
      }
    ]
- "data":[] check: False (records exist).
- callingCodes substring: ["93"]
- Regex extracts: "93". Since it's the only one, highest index = "93".
- Result formatted: "+" + "93" + " " + "656445445" -> "+93 656445445"

Encode the country parameter to safely handle spaces and special symbols
Check if country record was not found
Locate callingCodes segment
Extract all string values inside callingCodes; keep track of the last element
Expected output: +93 656445445
```

#### Pattern lens

`request/input -> validation -> derived state or priority -> decision/update -> response`. For stateful designs, draw the state before and after every operation and include failure or boundary cases.

Read the concrete trace row by row: the left side is the state before the operation, the middle is the decision or update, and the right side is the state after it. The invariant is the statement that must remain true before moving to the next row.

### Complexity

The source does not state a complexity line. Derive it by counting how many times each loop, recursive call, sort, map operation, or stored element can execute.

### Exact solution code

<details>
<summary>Open `PhoneNumberFormatterSolution.java`</summary>

```java
package DSA.Coding.Agoda;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/*
 * ============================================================================
 * QUESTION 2: Country Phone Number Formatter
 * ============================================================================
 * Given a country name and a phone number:
 *   1. Query the API at:
 *      https://jsonmock.hackerrank.com/api/countries?name=<country>
 *   2. If multiple calling codes exist, choose the code at the HIGHEST INDEX (the last one).
 *   3. Format the phone number as: "+<Calling Code> <Phone Number>" (e.g., "+1 765355443").
 *   4. Return "-1" if the country data array is empty or no valid calling code is found.
 *
 * ============================================================================
 * APPROACH & LOGIC
 * ============================================================================
 * 1. URL Encoding:
 *    Country names can contain spaces (e.g., "United States"). Encode using URLEncoder.
 *
 * 2. HTTP Request:
 *    Use Java's built-in `HttpURLConnection` to execute a GET request and read response body.
 *
 * 3. JSON Parsing:
 *    Avoid external dependency issues by parsing via substring and Regex:
 *      - Verify `"data":[]` is not empty.
 *      - Locate the section `"callingCodes":[ ... ]`.
 *      - Match all quoted elements inside using regex `\"([^\"]+)\"`.
 *      - Track the last matched group (which gives the calling code at the highest index).
 *
 * 4. Error Handling:
 *    Wrap in a try-catch block to handle non-200 responses, network timeouts, or malformed JSON,
 *    defaulting to "-1".
 *
 * ============================================================================
 * DRY RUN: country = "Afghanistan", phoneNumber = "656445445"
 * ============================================================================
 * - URL: https://jsonmock.hackerrank.com/api/countries?name=Afghanistan
 * - Response contains:
 *     "data": [
 *       {
 *         "name": "Afghanistan",
 *         "callingCodes": ["93"],
 *         ...
 *       }
 *     ]
 * - "data":[] check: False (records exist).
 * - callingCodes substring: ["93"]
 * - Regex extracts: "93". Since it's the only one, highest index = "93".
 * - Result formatted: "+" + "93" + " " + "656445445" -> "+93 656445445"
 * ============================================================================
 */

public class PhoneNumberFormatterSolution {

    public static String getPhoneNumbers(String country, String phoneNumber) {
        try {
            // Encode the country parameter to safely handle spaces and special symbols
            String encodedCountry = URLEncoder.encode(country, StandardCharsets.UTF_8);
            String urlStr = "https://jsonmock.hackerrank.com/api/countries?name=" + encodedCountry;

            URI uri = URI.create(urlStr);
            HttpURLConnection connection = (HttpURLConnection) uri.toURL().openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);

            if (connection.getResponseCode() != 200) {
                return "-1";
            }

            BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            StringBuilder responseBuilder = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                responseBuilder.append(line);
            }
            reader.close();

            String response = responseBuilder.toString();

            // Check if country record was not found
            if (response.contains("\"data\":[]")) {
                return "-1";
            }

            // Locate callingCodes segment
            int codesHeaderIndex = response.indexOf("\"callingCodes\":[");
            if (codesHeaderIndex == -1) {
                return "-1";
            }

            int startIndex = codesHeaderIndex + "\"callingCodes\":[".length();
            int endIndex = response.indexOf("]", startIndex);
            if (endIndex == -1) {
                return "-1";
            }

            String callingCodesContent = response.substring(startIndex, endIndex).trim();
            if (callingCodesContent.isEmpty()) {
                return "-1";
            }

            // Extract all string values inside callingCodes; keep track of the last element
            Matcher matcher = Pattern.compile("\"([^\"]+)\"").matcher(callingCodesContent);
            String targetCallingCode = null;
            while (matcher.find()) {
                targetCallingCode = matcher.group(1);
            }

            if (targetCallingCode == null || targetCallingCode.trim().isEmpty()) {
                return "-1";
            }

            return "+" + targetCallingCode + " " + phoneNumber;

        } catch (Exception e) {
            return "-1";
        }
    }

    public static void main(String[] args) {
        System.out.println(getPhoneNumbers("Afghanistan", "656445445"));
        // Expected output: +93 656445445
    }
}
```

</details>

### Debugging checkpoints

1. Validate inputs before changing state.
2. Log the state transition for one representative operation.
3. Test repeated operations, empty state, capacity limits, and failure responses.
4. Check time and space cost under the stated maximum input.

---
