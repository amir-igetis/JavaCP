package leetcodeDiscussProbPatterns.dailyQuestions;

public class FirstMatchingFromBothEnds {
    public static void main(String[] args) {
        String s = "abcacbd";
        System.out.println(firstMatchingIndex(s));
    }

    // Traversal

    /// Let n be the length of s.
    ///
    /// Time complexity: O(n).
    ///
    /// The loop runs at most (n/2) + 1 times, and each iteration performs O(1) work.
    ///
    /// Space complexity: O(1).
    static int firstMatchingIndex(String s) {
        int n = s.length();
        for (int i = 0; i <= n / 2; i++) {
            if (s.charAt(i) == s.charAt(n - i - 1))
                return i;
        }
        return -1;
    }
}
