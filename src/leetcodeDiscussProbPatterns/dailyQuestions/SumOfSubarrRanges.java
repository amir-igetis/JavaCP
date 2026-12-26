package leetcodeDiscussProbPatterns.dailyQuestions;

import java.util.Stack;

public class SumOfSubarrRanges {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3};
        System.out.println(subArrayRanges(nums));
        System.out.println("Second Method : ");
        System.out.println(subArrayRangesI(nums));
    }


    // Two Loops

    /// Let n be the size of the input array nums.
    ///
    /// Time complexity: O(n^2)
    ///
    /// We have two nested iterations over nums.
    /// In each step, we update minVal, maxVal and answer, it takes constant time.
    /// To sum up, the overall time complexity is O(n^2).
    /// Space complexity: O(1)
    ///
    /// We only need to update three variables minVal, maxVal and answer.
    static long subArrayRanges(int[] nums) {
        int n = nums.length;
        long answer = 0;

        for (int left = 0; left < n; ++left) {
            int minVal = nums[left], maxVal = nums[left];
            for (int right = left; right < n; ++right) {
                minVal = Math.min(minVal, nums[right]);
                maxVal = Math.max(maxVal, nums[right]);
                answer += maxVal - minVal;
            }
        }
        return answer;

    }

    // Monotonic Stack

    /// Let n be the size of the input array nums.
    ///
    /// Time complexity: O(n)
    ///
    /// To find the total sum of minVal, we only need one iteration over nums, and each number will be added to and popped from stack once, these also apply for finding maxVal.
    /// Therefore the overall time complexity is O(n).
    /// Space complexity: O(n)
    ///
    /// We use a (monotonic) stack to keep the increasing (decreasing) sequence, in the worst-case scenario, there may be O(n) numbers in the stack, which takes O(n) space.
    static long subArrayRangesI(int[] nums) {
        int n = nums.length;
        long answer = 0;
        Stack<Integer> stack = new Stack<>();

        // Find the sum of all the minimum.
        for (int right = 0; right <= n; ++right) {
            while (
                    !stack.isEmpty() &&
                            (right == n || nums[stack.peek()] >= nums[right])
            ) {
                int mid = stack.peek();
                stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                answer -= (long) nums[mid] * (right - mid) * (mid - left);
            }
            stack.add(right);
        }

        // Find the sum of all the maximum.
        stack.clear();
        for (int right = 0; right <= n; ++right) {
            while (
                    !stack.isEmpty() &&
                            (right == n || nums[stack.peek()] <= nums[right])
            ) {
                int mid = stack.peek();
                stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                answer += (long) nums[mid] * (right - mid) * (mid - left);
            }
            stack.add(right);
        }
        return answer;
    }
}
