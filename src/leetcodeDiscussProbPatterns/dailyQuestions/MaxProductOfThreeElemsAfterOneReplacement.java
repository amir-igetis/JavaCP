package leetcodeDiscussProbPatterns.dailyQuestions;

import java.util.Arrays;

public class MaxProductOfThreeElemsAfterOneReplacement {
    public static void main(String[] args) {
        int[] nums = new int[]{-5, 7, 0};
        System.out.println(maxProduct(nums));
        System.out.println(maxProductI(nums));
    }

    // Greedy

    /// Let n be the length of the array nums.
    ///
    /// Time complexity: O(n).
    ///
    /// We only need to traverse the array once.
    ///
    /// Space complexity: O(1).
    ///
    /// We only need a constant number of additional variables.
    static long maxProduct(int[] nums) {
        long mx = 0;
        long mx2 = 0;
        for (int x : nums) {
            long v = Math.abs((long) x);
            if (v > mx) {
                mx2 = mx;
                mx = v;
            } else if (v > mx2) {
                mx2 = v;
            }
        }
        return mx * mx2 * 100000L;
    }

    // Soring by Absolute Value

    /// Let n be the length of the array nums.
    ///
    /// Time complexity: O(nlogn).
    ///
    /// Sorting nums takes O(nlogn) time.
    ///
    /// Space complexity: O(logn) or O(n).
    ///
    /// The auxiliary space depends on the language and sorting implementation: O(logn) stack space in C++ and Go, or O(n) temporary space in languages such as Python, JavaScript, Rust, and Java.
    static long maxProductI(int[] nums) {
        Integer[] arr = new Integer[nums.length];
        for (int i = 0; i < nums.length; i++) {
            arr[i] = nums[i];
        }
        Arrays.sort(arr, (a, b) -> Math.abs(b) - Math.abs(a));
        return 100000L * Math.abs((long) arr[0]) * Math.abs((long) arr[1]);
    }
}
