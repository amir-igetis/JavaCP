package leetcodeDiscussProbPatterns.dailyQuestions;

public class MaxProfitFromValidTopologicalOrderInDAG {
    public static void main(String[] args) {
        int n = 3;
        int[][] edges = new int[][]{{0, 1}, {0, 2}};
        int[] score = new int[]{1, 6, 3};
        System.out.println(maxProfit(n, edges, score));
    }

    // Bitmask Dynamic Programming

    /// Time complexity: O(n×2^n), where n is the number of nodes.
    ///
    /// Preprocessing the predecessor bitmasks takes O(n+m) time, where m=∣edges∣≤ (n(n - 1)) / 2
    ///  , so this step is O(n^2
    ///  ). There are 2^n
    ///   states, and for each reachable state we iterate over all n nodes, performing O(1) work per node.
    ///
    /// Space complexity: O(2^n)
    ///
    /// The dynamic programming array f requires O(2^n) space, and the predecessor set array pre requires O(n) space.
    static int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];
        for (int[] e : edges) {
            pre[e[1]] |= 1 << e[0];
        }

        int[] f = new int[1 << n];
        java.util.Arrays.fill(f, -1);
        f[0] = 0;
        for (int s = 0; s < 1 << n; ++s) {
            if (f[s] == -1) {
                continue;
            }
            int pos = Integer.bitCount(s) + 1;
            for (int v = 0; v < n; ++v) {
                if (((s >> v) & 1) == 1 || (s & pre[v]) != pre[v]) {
                    continue;
                }
                int t = s | (1 << v);
                f[t] = Math.max(f[t], f[s] + pos * score[v]);
            }
        }
        return f[(1 << n) - 1];
    }
}
