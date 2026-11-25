package DSA.Google;

import java.util.*;

/**
 * ============================================================================
 * [04 / 04] - MERGE TWO N-ARY TREES (KEY-VALUE OVERRIDE & ORDERED CHILDREN)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * Given the roots of two N-ary trees A and B, where every node contains a
 * unique 'key' (relative to its siblings) and an integer 'value', merge them
 * into a single N-ary tree according to three rules:
 *   1) Value Override: If a node with the same key exists at the corresponding
 *      position in both trees, B's value overwrites A's value.
 *   2) Recursive Merge: Matching nodes recursively merge their children using
 *      the exact same rules.
 *   3) Child Ordering: For any merged node, list all of A's children first (in
 *      their original relative order, updated if matched in B), followed by
 *      B's unmatched leftover children (in their original relative order).
 *
 *
 * 2. RECURSION & LINKEDHASHMAP LOGIC:
 * ----------------------------------------------------------------------------
 * At each recursive call merge(nodeA, nodeB):
 *   - Base Cases:
 *     * If nodeA == null -> return deep clone of nodeB.
 *     * If nodeB == null -> return deep clone of nodeA.
 *
 *   - Step 1 (Create Merged Root):
 *     * Create Node(nodeA.key, nodeB.val) since B wins on conflict.
 *
 *   - Step 2 (Index B's Children in O(C_B)):
 *     * Store B's children in a LinkedHashMap<String, Node> ('bChildMap').
 *     * LinkedHashMap gives O(1) key lookup AND preserves insertion order so
 *       remaining entries after removals are automatically in B's original order!
 *
 *   - Step 3 (Process A's Children First):
 *     * Iterate through nodeA.children:
 *       - If bChildMap contains childA.key:
 *         Remove childB from bChildMap and add merge(childA, childB).
 *       - Else:
 *         Add cloneTree(childA).
 *
 *   - Step 4 (Append B's Leftover Children):
 *     * Iterate through remaining values in bChildMap and add cloneTree(childB).
 *
 *
 * 3. DRY RUN TRACE:
 * ----------------------------------------------------------------------------
 * Tree A:                 Tree B:
 *      root:1                  root:10
 *      /    \                  /     \
 *    a:2    b:3              b:30    d:40
 *    /                       /
 *  c:4                     e:50
 *
 * Call 1: merge(A.root[1], B.root[10])
 *   - Conflict on "root": B wins -> merged root = Node("root", 10).
 *   - bChildMap = {"b" -> B.b[30], "d" -> B.d[40]}.
 *   - Iterate A.root.children = [A.a[2], A.b[3]]:
 *       1) childA = "a": Not in bChildMap -> clone A.a[2] (with child c:4).
 *       2) childA = "b": Found in bChildMap! Remove "b" from bChildMap.
 *          Recurse -> merge(A.b[3], B.b[30]):
 *            * Conflict on "b": B wins -> Node("b", 30).
 *            * A.b has no children; B.b has leftover [e:50] -> clone e:50.
 *            * Returns Node("b", 30) -> [e:50].
 *   - Leftovers in bChildMap: ["d" -> B.d[40]] -> clone B.d[40].
 *
 * Final Merged Tree (Pre-order):
 *        root:10
 *       /   |   \
 *     a:2  b:30  d:40
 *     /     |
 *   c:4    e:50
 *
 *
 * 4. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(|A| + |B|) - Every node in both trees is visited once
 *                     and hashed/cloned in O(1) amortized time.
 * - Space Complexity: O(|A| + |B|) for the new merged tree and recursion stack
 *                     O(H) where H is the maximum height of the trees.
 */
public class P04_MergeTwoNAryTrees {

    static class Node {
        String key;
        int val;
        List<Node> children = new ArrayList<>();

        Node(String key, int val) {
            this.key = key;
            this.val = val;
        }
    }

    public static Node mergeTrees(Node nodeA, Node nodeB) {
        if (nodeA == null) return cloneTree(nodeB);
        if (nodeB == null) return cloneTree(nodeA);

        // Rule 1: Same key -> B's value wins
        Node merged = new Node(nodeA.key, nodeB.val);

        // LinkedHashMap preserves B's child insertion order while providing O(1) lookup
        Map<String, Node> bChildMap = new LinkedHashMap<>();
        for (Node childB : nodeB.children) {
            bChildMap.put(childB.key, childB);
        }

        // Rule 2: Process A's children first
        for (Node childA : nodeA.children) {
            if (bChildMap.containsKey(childA.key)) {
                Node matchingB = bChildMap.remove(childA.key);
                merged.children.add(mergeTrees(childA, matchingB));
            } else {
                merged.children.add(cloneTree(childA));
            }
        }

        // Rule 3: Append B's unmatched leftover children in original order
        for (Node leftoverB : bChildMap.values()) {
            merged.children.add(cloneTree(leftoverB));
        }

        return merged;
    }

    private static Node cloneTree(Node root) {
        if (root == null) return null;
        Node copy = new Node(root.key, root.val);
        for (Node child : root.children) {
            copy.children.add(cloneTree(child));
        }
        return copy;
    }

    private static void printPreOrder(Node root, String indent) {
        if (root == null) return;
        System.out.println(indent + root.key + ":" + root.val);
        for (Node child : root.children) {
            printPreOrder(child, indent + "  ");
        }
    }

    public static void main(String[] args) {
        // Construct Tree A
        Node rootA = new Node("root", 1);
        Node a = new Node("a", 2);
        a.children.add(new Node("c", 4));
        Node bA = new Node("b", 3);
        rootA.children.add(a);
        rootA.children.add(bA);

        // Construct Tree B
        Node rootB = new Node("root", 10);
        Node bB = new Node("b", 30);
        bB.children.add(new Node("e", 50));
        Node d = new Node("d", 40);
        rootB.children.add(bB);
        rootB.children.add(d);

        Node merged = mergeTrees(rootA, rootB);
        System.out.println("Merged N-ary Tree (Pre-Order):");
        printPreOrder(merged, "");
    }
}