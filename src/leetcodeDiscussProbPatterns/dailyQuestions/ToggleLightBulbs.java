package leetcodeDiscussProbPatterns.dailyQuestions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ToggleLightBulbs {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(10, 30, 20, 10);
        List<Integer> ans = toggleLightBulbs(nums);
        for (Integer i : ans)
            System.out.print(i + " ");
        System.out.println();
    }

    // Simulating the Bulb States

    /// Let n be the length of bulbs, and let d=100 be the maximum bulb number.
    ///
    /// Time complexity: O(n+d).
    ///
    /// Traversing bulbs takes O(n) time, and iterating through on takes O(d) time. Since d is fixed at 100, this can also be considered O(n).
    ///
    /// Space complexity: O(d).
    ///
    /// The on array requires O(d) auxiliary space (excluding the space used for the output list ans). Since d is fixed at 100, the space complexity can also be considered O(1).
    static List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] on = new boolean[101];
        List<Integer> ans = new ArrayList<>();
        for (int bulb : bulbs) {
            on[bulb] = !on[bulb];
        }
        for (int i = 1; i <= 100; ++i) {
            if (on[i]) {
                ans.add(i);
            }
        }
        return ans;

    }

    // Counting State Changes per Bulb

    /// Let n be the length of bulbs.
    ///
    /// Time complexity: O(nlogn).
    ///
    /// Sorting bulbs takes O(nlogn) time, followed by a single O(n) pass to count consecutive occurrences.
    ///
    /// Space complexity: O(n) or O(logn).
    ///
    /// Excluding the output list ans, the extra space comes from sorting bulbs, which depends on the language's sorting implementation (for example, O(n) in Java, Python, and C#, where a new list is allocated, and O(logn) for typical in-place implementations such as C++'s std::sort).
    static List<Integer> toggleLightBulbsI(List<Integer> bulbs) {
        int cnt = 1;
        int n = bulbs.size();
        List<Integer> ans = new ArrayList<>();
        Collections.sort(bulbs);
        for (int i = 0; i < n - 1; ++i) {
            if (bulbs.get(i + 1).equals(bulbs.get(i))) {
                ++cnt;
            } else {
                if ((cnt & 1) != 0) {
                    ans.add(bulbs.get(i));
                }
                cnt = 1;
            }
        }
        if ((cnt & 1) != 0) {
            ans.add(bulbs.get(n - 1));
        }
        return ans;
    }
}
