package DSA.Google;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.TreeMap;

/**
 * ============================================================================
 * [01 / 04] - MOVING AVERAGE FROM DATA STREAM (WITH TOP-K EXCLUSION)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * Design a data structure that processes a continuous stream of floating-point
 * numbers and supports two operations:
 *   - add(val): Inserts a new float value into the stream.
 *   - getMean(): Returns the arithmetic mean of the last N values after
 *     excluding the K highest values among them.
 *
 * Edge Cases & Constraints:
 *   - 0 <= K < N
 *   - If fewer than N elements have arrived so far (size = M < N), drop the K
 *     highest from those M elements. If M <= K, return 0.0.
 *
 *
 * 2. DECISION & DATA STRUCTURE LOGIC:
 * ----------------------------------------------------------------------------
 * Base Case (K == 0):
 *   - Use a FIFO Queue (ArrayDeque) of capacity N and maintain a 'runningSum'.
 *   - When size exceeds N, poll the oldest element and subtract it from
 *     'runningSum'. Mean = runningSum / queue.size() in O(1) time.
 *
 * Follow-up (K > 0 - Why NOT a plain PriorityQueue?):
 *   - A standard binary heap does not support O(log N) deletion of an arbitrary
 *     expired element sliding out of the window (it requires O(N) linear scan).
 *   - Instead, partition the active window of size N into two Balanced BSTs
 *     (TreeMap<Double, Integer> mapping Value -> Frequency to handle duplicates):
 *
 *     Partition 1 ('topK'):
 *       - Stores the largest K elements in the current window.
 *       - Smallest element in this set is accessed via topK.firstKey().
 *
 *     Partition 2 ('rest'):
 *       - Stores the remaining (N - K) smallest elements in the window.
 *       - Largest element in this set is accessed via rest.lastKey().
 *       - Tracks 'restSum' and 'restCount' for instant O(1) mean queries.
 *
 *     Eviction Tracker ('window' - ArrayDeque<Double>):
 *       - Tracks insertion order so we know which exact value expires when
 *         window.size() > N.
 *
 *
 * 3. REBALANCING INVARIANT (DUAL-BST PARTITIONING):
 * ----------------------------------------------------------------------------
 * After inserting the new value and evicting any expired element:
 *   - Let targetTopK = Math.min(K, window.size())
 *   - Invariant 1: topKCount == targetTopK
 *   - Invariant 2: Every element in 'rest' <= topK.firstKey()
 *
 * Rebalance transitions:
 *   - While topKCount > targetTopK: move topK.firstKey() -> rest (add to restSum)
 *   - While topKCount < targetTopK: move rest.lastKey() -> topK (subtract from restSum)
 *
 *
 * 4. DRY RUN TRACE (N = 4, K = 1):
 * ----------------------------------------------------------------------------
 * Initial State: window = [], topK = {}, rest = {}, restSum = 0.0, restCount = 0
 *
 * Op 1: add(10.0)
 *   - Insert 10.0 into topK (since topKCount 0 < K=1).
 *   - State: window=[10.0], topK={10.0}, rest={}, restSum=0.0, restCount=0
 *
 * Op 2: add(20.0)
 *   - 20.0 > topK.firstKey() (10.0) -> Insert 20.0 into topK (topKCount = 2).
 *   - Rebalance (targetTopK = 1): Move topK.firstKey() (10.0) -> rest.
 *   - State: window=[10.0, 20.0], topK={20.0}, rest={10.0}, restSum=10.0, restCount=1
 *
 * Op 3: add(30.0)
 *   - 30.0 > topK.firstKey() (20.0) -> Insert 30.0 into topK.
 *   - Rebalance: Move 20.0 -> rest.
 *   - State: window=[10.0, 20.0, 30.0], topK={30.0}, rest={10.0, 20.0}, restSum=30.0, restCount=2
 *
 * Op 4: getMean()
 *   - Returns restSum / restCount = 30.0 / 2 = 15.0
 *
 * Op 5: add(40.0)
 *   - 40.0 > 30.0 -> Insert 40.0 into topK; rebalance moves 30.0 -> rest.
 *   - State: window=[10.0, 20.0, 30.0, 40.0], topK={40.0}, rest={10.0, 20.0, 30.0}, restSum=60.0, restCount=3
 *
 * Op 6: getMean()
 *   - Returns restSum / restCount = 60.0 / 3 = 20.0
 *
 * Op 7: add(5.0) -> Window size becomes 5 (> N=4)
 *   - 5.0 <= 40.0 -> Insert 5.0 into rest (restSum = 65.0, restCount = 4).
 *   - Evict oldest from window: pollFirst() = 10.0.
 *   - 10.0 is in 'rest' -> Remove 10.0 from rest (restSum = 55.0, restCount = 3).
 *   - State: window=[20.0, 30.0, 40.0, 5.0], topK={40.0}, rest={5.0, 20.0, 30.0}
 *
 * Op 8: getMean()
 *   - Returns 55.0 / 3 = 18.3333...
 *
 *
 * 5. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(log N) per add() (TreeMap insert/delete/rebalance)
 *                     O(1) per getMean()
 * - Space Complexity: O(N) to store at most N elements across window & maps
 */
public class P01_MovingAverageTopKExcluded {

    static class StreamWindow {
        private final int N;
        private final int K;
        private final Deque<Double> window = new ArrayDeque<>();
        private final TreeMap<Double, Integer> topK = new TreeMap<>();
        private final TreeMap<Double, Integer> rest = new TreeMap<>();

        private int topKCount = 0;
        private int restCount = 0;
        private double restSum = 0.0;

        public StreamWindow(int N, int K) {
            this.N = N;
            this.K = K;
        }

        private void addMap(TreeMap<Double, Integer> map, double val) {
            map.put(val, map.getOrDefault(val, 0) + 1);
        }

        private void removeMap(TreeMap<Double, Integer> map, double val) {
            int count = map.get(val);
            if (count == 1) {
                map.remove(val);
            } else {
                map.put(val, count - 1);
            }
        }

        public void add(double val) {
            window.offerLast(val);

            // Step 1: Route incoming value to topK or rest
            if (K > 0 && (topKCount < K || val > topK.firstKey())) {
                addMap(topK, val);
                topKCount++;
            } else {
                addMap(rest, val);
                restCount++;
                restSum += val;
            }

            // Step 2: Evict oldest value if window exceeds N
            if (window.size() > N) {
                double expired = window.pollFirst();
                if (topK.containsKey(expired)) {
                    removeMap(topK, expired);
                    topKCount--;
                } else {
                    removeMap(rest, expired);
                    restCount--;
                    restSum -= expired;
                }
            }

            // Step 3: Rebalance partitions so topK holds min(K, window.size()) items
            int targetTopK = Math.min(K, window.size());
            while (topKCount > targetTopK) {
                double smallestTop = topK.firstKey();
                removeMap(topK, smallestTop);
                topKCount--;

                addMap(rest, smallestTop);
                restCount++;
                restSum += smallestTop;
            }
            while (topKCount < targetTopK && restCount > 0) {
                double largestRest = rest.lastKey();
                removeMap(rest, largestRest);
                restCount--;
                restSum -= largestRest;

                addMap(topK, largestRest);
                topKCount++;
            }
        }

        public double getMean() {
            return restCount == 0 ? 0.0 : restSum / restCount;
        }
    }

    public static void main(String[] args) {
        StreamWindow stream = new StreamWindow(4, 1);
        stream.add(10.0);
        stream.add(20.0);
        stream.add(30.0);
        System.out.printf("Mean after [10, 20, 30] (drop top 1): %.2f%n", stream.getMean()); // Expected: 15.00

        stream.add(40.0);
        System.out.printf("Mean after [10, 20, 30, 40] (drop top 1): %.2f%n", stream.getMean()); // Expected: 20.00

        stream.add(5.0);
        System.out.printf("Mean after [20, 30, 40, 5] (drop top 1): %.2f%n", stream.getMean()); // Expected: 18.33
    }
}