package DSA.Google;

/**
 * ============================================================================
 * [03 / 04] - MINIMUM WINDOW SUBSTRING (LEETCODE 76)
 * ============================================================================
 *
 * 1. PROBLEM STATEMENT:
 * ----------------------------------------------------------------------------
 * Given two strings 's' and 't' of lengths M and N respectively, return the
 * minimum window substring of 's' such that every character in 't' (including
 * duplicates) is included in the window. If no such substring exists, return
 * the empty string "".
 *
 *
 * 2. SLIDING WINDOW & FREQUENCY INVARIANT LOGIC:
 * ----------------------------------------------------------------------------
 * Instead of comparing two frequency maps in O(52) on every step, use a
 * single integer array 'need[128]' and a single counter 'missing':
 *
 *   - Initialization:
 *     Populate 'need[c]++' for every character 'c' in 't'.
 *     Set 'missing = t.length()'.
 *
 *   - Meaning of need[c]:
 *     * need[c] > 0  : We still NEED 'need[c]' more occurrences of 'c'.
 *     * need[c] == 0 : We have the EXACT required count of 'c' in window.
 *     * need[c] < 0  : We have EXCESS occurrences of 'c' in window.
 *
 *   - Phase 1: Expand Window (Move 'right' forward):
 *     * If need[s[right]] > 0, this character fulfills a requirement -> missing--.
 *     * Decrement need[s[right]]-- and advance right++.
 *
 *   - Phase 2: Contract Window (While missing == 0):
 *     * All characters of 't' are inside s[left ... right - 1].
 *     * Update global minimum window [minStart, minLen].
 *     * Release s[left]: increment need[s[left]]++.
 *     * If need[s[left]] > 0, a mandatory character just exited -> missing++.
 *     * Advance left++.
 *
 *
 * 3. DRY RUN TRACE:
 * ----------------------------------------------------------------------------
 * Input: s = "ADOBECODEBANC", t = "ABC"
 * Initial: need['A']=1, need['B']=1, need['C']=1, missing = 3
 *
 * Pass 1 (Expand right: 0 -> 6, window = "ADOBEC"):
 *   - right=0 ('A'): need['A'] 1->0, missing=2
 *   - right=3 ('B'): need['B'] 1->0, missing=1
 *   - right=5 ('C'): need['C'] 1->0, missing=0 (VALID WINDOW!)
 *
 * Contract left (while missing == 0):
 *   - left=0: Window "ADOBEC" (len=6) -> minLen=6, minStart=0.
 *   - Release 'A': need['A'] 0->1 (>0) -> missing=1. Loop pauses at left=1.
 *
 * Pass 2 (Expand right: 6 -> 11, window = "DOBECODEBA"):
 *   - right=9  ('B'): need['B'] 0->-1 (excess B, missing stays 1)
 *   - right=10 ('A'): need['A'] 1->0, missing=0 (VALID WINDOW!)
 *
 * Contract left (1 -> 6):
 *   - left=1..4 ("DOBE"): need becomes 0, missing stays 0.
 *   - left=5: Window "CODEBA" (len=6 == minLen).
 *   - Release 'C': need['C'] 0->1 (>0) -> missing=1. Loop pauses at left=6.
 *
 * Pass 3 (Expand right: 11 -> 13, window = "ODEBANC"):
 *   - right=12 ('C'): need['C'] 1->0, missing=0 (VALID WINDOW!)
 *
 * Contract left (6 -> 10):
 *   - left=6..8 ("ODE"): need becomes 0, missing stays 0.
 *   - left=9: Window "BANC" (len=4 < 6) -> minLen=4, minStart=9.
 *   - Release 'B': need['B'] 0->1 (>0) -> missing=1. Loop ends.
 *
 * Final Result: s.substring(9, 13) = "BANC"
 *
 *
 * 4. COMPLEXITY:
 * ----------------------------------------------------------------------------
 * - Time Complexity:  O(|S| + |T|) - Each pointer ('left' and 'right') visits
 *                     each character of 's' at most once.
 * - Space Complexity: O(1) - Fixed integer array of size 128 (ASCII).
 */
public class P03_MinimumWindowSubstring {

    public static String minWindow(String s, String t) {
        if (s == null || t == null || s.length() < t.length()) {
            return "";
        }

        int[] need = new int[128];
        for (char c : t.toCharArray()) {
            need[c]++;
        }

        int left = 0;
        int right = 0;
        int missing = t.length();
        int minStart = 0;
        int minLen = Integer.MAX_VALUE;

        while (right < s.length()) {
            char rChar = s.charAt(right);
            if (need[rChar] > 0) {
                missing--;
            }
            need[rChar]--;
            right++;

            // Shrink from the left as long as the window remains valid
            while (missing == 0) {
                if (right - left < minLen) {
                    minLen = right - left;
                    minStart = left;
                }

                char lChar = s.charAt(left);
                need[lChar]++;
                if (need[lChar] > 0) {
                    missing++;
                }
                left++;
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(minStart, minStart + minLen);
    }

    public static void main(String[] args) {
        String s = "ADOBECODEBANC";
        String t = "ABC";
        System.out.println("Minimum Window Substring: \"" + minWindow(s, t) + "\""); // Expected: "BANC"
    }
}