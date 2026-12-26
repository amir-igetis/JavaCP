package leetcodeDiscussProbPatterns.dailyQuestions;

import java.util.Arrays;

public class TotalAppealOfAString {
    public static void main(String[] args) {
        String s = "abbca";
        System.out.println(appealSum(s));
    }

    // Contribution Method

    /// Let n be the length of s, and let ∣Σ∣=26 be the size of the character set.
    ///
    /// Time complexity: O(n).
    ///
    /// We traverse the string once.
    ///
    /// Space complexity: O(∣Σ∣).
    ///
    /// The array last stores the previous index of each character.
    static long appealSum(String s) {
        int[] last = new int[26];
        Arrays.fill(last, -1);
        int n = s.length();
        long ans = 0;
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            ans += (long) (i - last[c]) * (n - i);
            last[c] = i;
        }
        return ans;

    }

    // Incremental Method

    /// Let n be the length of s, and let ∣Σ∣=26 be the size of the character set.
    ///
    /// Time complexity: O(n).
    ///
    /// We traverse the string once.
    ///
    /// Space complexity: O(∣Σ∣).
    ///
    /// The array last stores the previous index of each character.
    static long appealSumI(String s) {
        int[] last = new int[26];
        Arrays.fill(last, -1);
        long ans = 0;
        int sum = 0;
        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            sum += i - last[c];
            ans += sum;
            last[c] = i;
        }
        return ans;
    }
}
