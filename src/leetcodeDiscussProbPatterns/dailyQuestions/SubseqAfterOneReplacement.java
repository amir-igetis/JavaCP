package leetcodeDiscussProbPatterns.dailyQuestions;

import java.util.Arrays;

public class SubseqAfterOneReplacement {
    public static void main(String[] args) {
        String s = "cat", t = "chat";
        System.out.println(canMakeSubsequence(s, t));
    }

    // Dynamic Programming + Traversing the Source String

    /// Let n and m be the lengths of s and t, respectively.
    ///
    /// Time complexity: O(n+m).
    ///
    /// The outer loop runs n times. Pointer a increases monotonically and scans at most m positions. Pointer b can move back to a+1 only after scanning beyond the previous position of a. In that case, a then advances to at least the same position, so the total number of positions scanned by b is also O(m).
    ///
    /// Space complexity: O(1).
    ///
    /// Only a constant number of variables are used.
    static boolean canMakeSubsequence(String s, String t) {
        int n = s.length(),
                m = t.length();
        if (n > m) {
            return false;
        }

        int a = -1;
        int b = -1;

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            while (b + 1 < m && t.charAt(b + 1) != ch) {
                b++;
            }
            b = Math.min(a + 1, b + 1);

            while (a + 1 < m && t.charAt(a + 1) != ch) {
                a++;
            }
            a++;

            if (b >= m) {
                return false;
            }
        }

        return true;
    }

    // Dynamic Programming + Traversing the Target String

    /// Let m be the length of t.
    ///
    /// Time complexity: O(m).
    ///
    /// We traverse t once, and each transition takes O(1) time.
    ///
    /// Space complexity: O(1).
    ///
    /// Only a constant number of variables are used.
    static boolean canMakeSubsequenceI(String s, String t) {
        int n = s.length(),
                m = t.length();
        if (n > m) {
            return false;
        }

        int a = 0;
        int b = 0;

        for (int i = 0; i < m; i++) {
            char ch = t.charAt(i);
            b = Math.max(a + 1, b < n && ch == s.charAt(b) ? b + 1 : b);

            if (a < n && ch == s.charAt(a)) {
                a++;
            }
        }

        return b >= n;
    }

    // Prefix and Suffix Decomposition

    /// Let n and m be the lengths of s and t, respectively.
    ///
    /// Time complexity: O(n+m).
    ///
    /// When precomputing the rightmost suffix matching positions in suf, pointer j decreases monotonically from m−1, taking O(n+m) time. When enumerating replacement positions forward and maintaining the earliest prefix ending position pre, this pointer increases monotonically from −1, also taking O(n+m) time.
    ///
    /// Space complexity: O(n).
    ///
    /// The array suf of rightmost suffix matching positions requires O(n) space.
    static boolean canMakeSubsequenceII(String s, String t) {
        int n = s.length(),
                m = t.length();
        if (n > m) {
            return false;
        }

        int[] suf = new int[n + 1];
        Arrays.fill(suf, -1);
        suf[n] = m;
        int j = m - 1;
        for (int i = n - 1; i >= 1; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j < 0) {
                break;
            }
            suf[i] = j;
            j--;
        }

        int pre = -1;
        for (int i = 0; i < n; i++) {
            if (suf[i + 1] - pre >= 2) {
                return true;
            }
            pre++;
            while (pre < m && t.charAt(pre) != s.charAt(i)) {
                pre++;
            }
            if (pre >= m) {
                break;
            }
        }

        return false;
    }
}
