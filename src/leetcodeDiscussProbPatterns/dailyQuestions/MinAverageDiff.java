package leetcodeDiscussProbPatterns.dailyQuestions;

public class MinAverageDiff {
    public static void main(String[] args) {
        int[] nums = new int[]{2, 5, 3, 9, 5, 3};
        System.out.println(minimumAverageDifference(nums));
    }

    // Prefix sum

    /// Time Complexity: O(n)
    ///
    /// Calculating the total sum takes O(n).
    ///
    /// Traversing the array takes O(n).
    ///
    /// Overall: O(n) + O(n) = O(n).
    ///
    /// Space Complexity: O(1)
    ///
    /// We use only a few extra variables.
    ///
    /// No additional arrays or data structures are used.
    static int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long totalSum = 0;

        // Calculate total sum
        for (int num : nums) {
            totalSum += num;
        }

        long prefixSum = 0;
        long minDiff = Long.MAX_VALUE;
        int result = 0;

        for (int i = 0; i < n; i++) {
            prefixSum += nums[i];

            // Average of left part
            long leftAvg = prefixSum / (i + 1);

            // Average of right part
            long rightAvg = 0;

            if (i != n - 1) {
                rightAvg = (totalSum - prefixSum) / (n - i - 1);
            }

            // Calculate absolute difference
            long diff = Math.abs(leftAvg - rightAvg);

            // Update minimum difference
            if (diff < minDiff) {
                minDiff = diff;
                result = i;
            }
        }

        return result;

    }
}
