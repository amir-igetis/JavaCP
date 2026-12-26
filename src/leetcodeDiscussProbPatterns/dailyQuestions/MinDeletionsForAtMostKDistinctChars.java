package leetcodeDiscussProbPatterns.dailyQuestions;

import java.util.Arrays;

public class MinDeletionsForAtMostKDistinctChars {
    public static void main(String[] args) {
        String s = "abc";
        int k = 2;
        System.out.println(minDeletion(
                s, k
        ));
    }

    // Greedy with Sorting

    /// Let n be the length of s, and let ∣Σ∣=26 be the size of the lowercase English alphabet.
    ///
    /// Time complexity: O(n+∣Σ∣log∣Σ∣), which simplifies to O(n) since ∣Σ∣=26 is constant.
    ///
    /// Counting character frequencies takes O(n) time, and sorting at most ∣Σ∣ frequencies takes O(∣Σ∣log∣Σ∣) time.
    ///
    /// Space complexity: O(∣Σ∣), which simplifies to O(1) since ∣Σ∣=26 is constant.
    ///
    /// The frequency array or hash table stores at most ∣Σ∣ frequencies, and sorting takes at most O(∣Σ∣) auxiliary space depending on the language's sorting algorithm.
    static int minDeletion(String s, int k) {
        int[] cnt = new int[26];
        for (int i = 0; i < s.length(); i++) {
            cnt[s.charAt(i) - 'a']++;
        }
        Arrays.sort(cnt);
        int sum = 0;
        for (int i = 0; i < 26 - k; i++) {
            sum += cnt[i];
        }
        return sum;
    }
}
