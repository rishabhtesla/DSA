package DSA.Google;

import java.util.*;

/**
 * ============================================================================
 * [02 / 04] - TOP N SIMILAR MOVIES (STATIC BFS + DYNAMIC DSU FOLLOW-UP)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * Given a graph of movies where each movie has a unique ID and a rating:
 *   - Two movies are "similar" if they belong to the same connected component
 *     (reachable via any path of similarity edges), excluding the queried movie.
 *   - Given a movie ID and an integer N, return the top N highest-rated
 *     similar movies.
 *   - Follow-up: New movies and edges keep arriving dynamically while the
 *     system serves queries.
 *
 *
 * 2. STATIC VS. DYNAMIC ARCHITECTURAL LOGIC:
 * ----------------------------------------------------------------------------
 * Static Graph Approach (BFS + Min-Heap):
 *   - Traverse the connected component of 'targetId' using BFS + 'visited' set.
 *   - Maintain a Min-Heap (PriorityQueue) of size N ordered by rating ascending.
 *   - For each neighbor, if heap.size() < N, offer; else if rating > peek(),
 *     poll and offer. Time: O(V + E log N) per query.
 *
 * Dynamic Follow-up Approach (Disjoint Set Union + Small-to-Large Merging):
 *   - Re-running BFS on every query in a dynamic graph is redundant.
 *   - Maintain a DSU where every component root owns a sorted TreeSet<Movie>
 *     (ordered by rating descending, then ID ascending).
 *   - addEdge(u, v): Find root1 and root2. Merge the SMALLER TreeSet into the
 *     LARGER TreeSet (Small-to-Large heuristic). Each movie moves at most
 *     O(log V) times across all unions!
 *   - getTopNSimilar(id, N): Lookup root = find(id) and read the first N items
 *     from root's TreeSet in O(N) time.
 *
 *
 * 3. DRY RUN TRACE:
 * ----------------------------------------------------------------------------
 * Movies Added:
 *   M1(rating=4.5), M2(rating=3.8), M3(rating=4.9), M4(rating=4.2)
 *   Initial DSU Sets: {M1}, {M2}, {M3}, {M4}
 *
 * Step 1: addEdge(1, 2)
 *   - Component 1: [M1(4.5), M2(3.8)]
 *
 * Step 2: addEdge(2, 3)
 *   - Merge {M3(4.9)} into Component 1 (smaller into larger)
 *   - Component 1: [M3(4.9), M1(4.5), M2(3.8)]
 *
 * Step 3: getTopNSimilar(id = 1, N = 2)
 *   - find(1) -> Root 1. Iterate sorted set skipping M1:
 *   - Picks M3(4.9), then M2(3.8). Returns [3, 2].
 *
 * Step 4: addEdge(3, 4)
 *   - Merge {M4(4.2)} into Component 1
 *   - Component 1: [M3(4.9), M1(4.5), M4(4.2), M2(3.8)]
 *
 * Step 5: getTopNSimilar(id = 1, N = 2)
 *   - find(1) -> Root 1. Iterate sorted set skipping M1:
 *   - Picks M3(4.9), then M4(4.2). Returns [3, 4].
 *
 *
 * 4. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - addMovie():       O(1)
 * - addEdge():        O(log^2 V) amortized via Small-to-Large TreeSet merging
 * - getTopNSimilar(): O(alpha(V) + N) ~ O(N)
 * - Space Complexity: O(V) across DSU maps and TreeSets
 */
public class P02_TopNSimilarMovies {

    static class Movie implements Comparable<Movie> {
        final int id;
        final double rating;

        Movie(int id, double rating) {
            this.id = id;
            this.rating = rating;
        }

        @Override
        public int compareTo(Movie other) {
            int cmp = Double.compare(other.rating, this.rating); // Descending rating
            if (cmp != 0) return cmp;
            return Integer.compare(this.id, other.id); // Deterministic tie-breaker
        }
    }

    static class DynamicMovieNetwork {
        private final Map<Integer, Integer> parent = new HashMap<>();
        private final Map<Integer, Movie> movies = new HashMap<>();
        private final Map<Integer, TreeSet<Movie>> componentSets = new HashMap<>();

        public void addMovie(int id, double rating) {
            if (movies.containsKey(id)) return;
            Movie m = new Movie(id, rating);
            movies.put(id, m);
            parent.put(id, id);

            TreeSet<Movie> set = new TreeSet<>();
            set.add(m);
            componentSets.put(id, set);
        }

        public int find(int id) {
            if (parent.get(id) != id) {
                parent.put(id, find(parent.get(id))); // Path compression
            }
            return parent.get(id);
        }

        public void addEdge(int id1, int id2) {
            if (!movies.containsKey(id1) || !movies.containsKey(id2)) return;
            int root1 = find(id1);
            int root2 = find(id2);
            if (root1 == root2) return;

            // Small-to-Large optimization: always merge smaller set into larger set
            if (componentSets.get(root1).size() < componentSets.get(root2).size()) {
                int temp = root1;
                root1 = root2;
                root2 = temp;
            }

            parent.put(root2, root1);
            componentSets.get(root1).addAll(componentSets.get(root2));
            componentSets.remove(root2);
        }

        public List<Integer> getTopNSimilar(int id, int N) {
            List<Integer> result = new ArrayList<>();
            if (!movies.containsKey(id) || N <= 0) return result;

            int root = find(id);
            for (Movie m : componentSets.get(root)) {
                if (m.id == id) continue; // Exclude queried movie
                result.add(m.id);
                if (result.size() == N) break;
            }
            return result;
        }
    }

    public static void main(String[] args) {
        DynamicMovieNetwork network = new DynamicMovieNetwork();
        network.addMovie(1, 4.5);
        network.addMovie(2, 3.8);
        network.addMovie(3, 4.9);
        network.addMovie(4, 4.2);

        network.addEdge(1, 2);
        network.addEdge(2, 3);
        System.out.println("Top 2 similar to Movie 1: " + network.getTopNSimilar(1, 2)); // Expected: [3, 2]

        network.addEdge(3, 4);
        System.out.println("Top 2 after adding edge (3,4): " + network.getTopNSimilar(1, 2)); // Expected: [3, 4]
    }
}