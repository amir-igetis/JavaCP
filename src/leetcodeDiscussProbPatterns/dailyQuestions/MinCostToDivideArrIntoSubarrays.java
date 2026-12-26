package leetcodeDiscussProbPatterns.dailyQuestions;

import java.util.Arrays;

public class MinCostToDivideArrIntoSubarrays {
    public static void main(String[] args) {
        int[] nums = new int[]{3, 1, 4};
        int[] cost = new int[]{4, 6, 6};
        int k = 1;
        System.out.println(minimumCost(nums, cost, k));
        System.out.println(minimumCostI(nums, cost, k));
    }

    // Dynamic Programming with Cost Precomputation

    /// Let n be the length of nums. Arrays S and C are the prefix sums of nums and cost, respectively, and f is the dynamic programming array.
    ///
    /// Time complexity: O(n
    /// 2
    ///  ).
    ///
    /// Computing the prefix sums takes O(n). There are n dynamic programming states, and state i enumerates i transition points, for a total of O(n
    /// 2
    ///  ).
    ///
    /// Space complexity: O(n).
    ///
    /// The prefix sum arrays S and C, and the dynamic programming array f, each use O(n) space.
    static long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] s = new long[n + 1];
        long[] c = new long[n + 1];
        for (int i = 0; i < n; ++i) {
            s[i + 1] = s[i] + nums[i];
            c[i + 1] = c[i] + cost[i];
        }

        long[] f = new long[n + 1];
        Arrays.fill(f, Long.MAX_VALUE);
        f[0] = 0;
        for (int i = 1; i <= n; ++i) {
            for (int j = 0; j < i; ++j) {
                long val =
                        f[j] + s[i] * (c[i] - c[j]) + (long) k * (c[n] - c[j]);
                f[i] = Math.min(f[i], val);
            }
        }
        return f[n];
    }

    // Convex Hull Optimization with a Monotonic Queue

    /// Let n be the length of nums. Arrays S and C are the prefix sums of nums and cost, f is the dynamic programming array, and q is the monotonic queue that maintains the lower convex hull.
    ///
    /// Time complexity: O(n).
    ///
    /// Computing the prefix sums takes O(n) time. Each index i∈[0,n] is added to and removed from the monotonic queue at most once, so maintaining the hull and performing the dynamic programming transitions take O(n) time in total.
    ///
    /// Space complexity: O(n).
    ///
    /// The arrays S, C, and f, and the monotonic queue q, each use O(n) space.
    static long minimumCostI(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] s = new long[n + 1];
        long[] c = new long[n + 1];
        for (int i = 0; i < n; ++i) {
            s[i + 1] = s[i] + nums[i];
            c[i + 1] = c[i] + cost[i];
        }

        long[] f = new long[n + 1];
        int[] q = new int[n + 1];
        int head = 0,
                tail = 0;
        q[tail++] = 0;

        for (int i = 1; i <= n; ++i) {
            long slope = s[i] + k;
            while (tail - head >= 2) {
                int a = q[head],
                        b = q[head + 1];
                if (f[b] - f[a] <= slope * (c[b] - c[a])) {
                    ++head;
                } else {
                    break;
                }
            }

            int j = q[head];
            f[i] = f[j] + s[i] * (c[i] - c[j]) + (long) k * (c[n] - c[j]);

            while (tail - head >= 2) {
                int a = q[tail - 2],
                        b = q[tail - 1];
                if (
                        (f[b] - f[a]) * (c[i] - c[b]) >=
                                (f[i] - f[b]) * (c[b] - c[a])
                ) {
                    --tail;
                } else {
                    break;
                }
            }
            q[tail++] = i;
        }
        return f[n];
    }

}
