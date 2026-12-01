package leetcodeDiscussProbPatterns.dailyQuestions;

import java.util.Arrays;

public class MaxNumOfItemsFromSaleII {
    public static void main(String[] args) {
        int[][] items = new int[][]{{1, 6}, {2, 4}, {3, 5}};
        int budget = 19;
        System.out.println(maximumSaleItems(items, budget));
    }

    // Harmonic Series + Greedy

    /// Let n be the length of the array items, and let M=max_ifactor_i ≤ n be the maximum factor value.
    ///
    /// Time complexity: O(nlogn+MlogM).
    ///
    /// Sorting the array by price takes O(nlogn) time, enumerating multiples according to the harmonic series takes O(MlogM) time, and the final greedy traversal takes O(n) time.
    ///
    /// Space complexity: O(M+logn) or O(n).
    ///
    /// The frequency array freq requires O(M) space. Sorting requires O(logn) auxiliary stack space in C++ and Rust, or up to O(n) auxiliary space in languages such as Python, Java, and JavaScript where Timsort is used.
    static int maximumSaleItems(int[][] items, int budget) {
        Arrays.sort(items, (a, b) -> Integer.compare(a[1], b[1]));
        int mx = 0;
        for (int[] item : items) {
            mx = Math.max(mx, item[0]);
        }
        int[] freq = new int[mx + 1];
        for (int[] item : items) {
            freq[item[0]]++;
        }
        for (int i = 1; i <= mx; i++) {
            if (freq[i] > 0) {
                for (int j = i * 2; j <= mx; j += i) {
                    freq[i] += freq[j];
                }
            }
        }

        int mn = items[0][1];
        int ans = 0;
        for (int[] item : items) {
            int factor = item[0],
                    price = item[1];
            if (price - mn > mn) {
                break;
            }
            int cnt = freq[factor] - 1;
            int take = Math.min(cnt, budget / price);
            ans += take * 2;
            budget -= take * price;
        }
        ans += budget / mn;
        return ans;
    }
}
