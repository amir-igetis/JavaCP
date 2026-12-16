package leetcodeDiscussProbPatterns.dailyQuestions;

public class LongestNonDecreasingSubArrAfterReplacingAtMostOneElem {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3, 1, 2};
        System.out.println(longestSubarray(nums));
    }

    // Enumerating Non-Decreasing Segments

    /// Let n be the length of the array nums.
    ///
    /// Time complexity: O(n).
    ///
    /// The segments are mutually disjoint, so scanning all segments takes O(n) total time, and checking whether each pair of adjacent segments can be merged takes O(1) time per pair.
    ///
    /// Space complexity: O(1).
    ///
    /// Only a constant number of extra variables are used.
    static int longestSubarray(int[] nums) {
        int n = nums.length;
        int ans = 1,
                pre = 0;
        int l = 0;
        while (l < n) {
            int r = l;
            while (r + 1 < n && nums[r] <= nums[r + 1]) {
                r++;
            }
            int length = r - l + 1;
            ans = Math.max(ans, Math.min(n, length + 1));
            if (
                    l > 0 &&
                            (pre == 1 ||
                                    length == 1 ||
                                    nums[l - 2] <= nums[l] ||
                                    nums[l - 1] <= nums[l + 1])
            ) {
                ans = Math.max(ans, pre + length);
            }
            pre = length;
            l = r + 1;
        }
        return ans;

    }
}
