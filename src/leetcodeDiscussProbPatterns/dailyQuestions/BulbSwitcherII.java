package leetcodeDiscussProbPatterns.dailyQuestions;

import java.util.HashSet;
import java.util.Set;

public class BulbSwitcherII {
    public static void main(String[] args) {
        int n = 1, presses = 1;
        System.out.println(flipLights(n, presses));
    }

    // Reduce Search Space [Accepted]

    /// Complexity Analysis
    /// Time Complexity: O(1). Our checks are bounded by a constant.
    ///
    /// Space Complexity: O(1), the size of the data structures used.
    static int flipLights(int n, int m) {
        Set<Integer> seen = new HashSet();
        n = Math.min(n, 6);
        int shift = Math.max(0, 6 - n);
        for (int cand = 0; cand < 16; ++cand) {
            int bcount = Integer.bitCount(cand);
            if (bcount % 2 == m % 2 && bcount <= m) {
                int lights = 0;
                if (((cand >> 0) & 1) > 0) lights ^= 0b111111 >> shift;
                if (((cand >> 1) & 1) > 0) lights ^= 0b010101 >> shift;
                if (((cand >> 2) & 1) > 0) lights ^= 0b101010 >> shift;
                if (((cand >> 3) & 1) > 0) lights ^= 0b100100 >> shift;
                seen.add(lights);
            }
        }
        return seen.size();

    }

    // Mathematical [Accepted]

    ///
    ///    Complexity Analysis
    ///    Time and Space Complexity: O(1). The entire program uses constants.
    static int flipLightsI(int n, int m) {
        n = Math.min(n, 3);
        if (m == 0) return 1;
        if (m == 1) return n == 1 ? 2 : n == 2 ? 3 : 4;
        if (m == 2) return n == 1 ? 2 : n == 2 ? 4 : 7;
        return n == 1 ? 2 : n == 2 ? 4 : 8;
    }
}
