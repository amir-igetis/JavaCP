package leetcodeDiscussProbPatterns.dailyQuestions;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MatchSubstringAfterReplacement {
    public static void main(String[] args) {
        String s = "fool3e7bar";
        String sub = "leet";
        char[][] mappings = new char[][]{{'e', '3'}, {'t', '7'}, {'t', '8'}};
        System.out.println(matchReplacement(s, sub, mappings));
        System.out.println(matchReplacementI(s, sub, mappings));
    }

    // Hash Table Preprocessing + Brute Force

    /// Let n and m be the lengths of s and sub, respectively, q be the length of mappings, and Σ be the character set. The problem fixes ∣Σ∣=62.
    ///
    /// Time complexity: O(q+nm) on average.
    ///
    /// Preprocessing takes O(q) time. There are n−m+1=O(n) candidate substrings, each requiring at most m character checks, and a hash table lookup takes O(1) time on average.
    ///
    /// Space complexity: O(∣Σ∣+min(q,∣Σ∣^2)).
    ///
    /// The hash table stores at most ∣Σ∣ outer keys and at most min(q,∣Σ∣^2) unique replacement pairs (and since ∣Σ∣=62 is fixed, the space used is constant in practice).
    static boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        Map<Character, Set<Character>> mapping = new HashMap<>();
        for (char[] p : mappings) {
            mapping.computeIfAbsent(p[0], c -> new HashSet<>()).add(p[1]);
        }
        for (int i = 0; i < n - m + 1; i++) {
            for (int j = 0; j < m; j++) {
                if (
                        s.charAt(i + j) != sub.charAt(j) &&
                                (!mapping.containsKey(sub.charAt(j)) ||
                                        !mapping.get(sub.charAt(j)).contains(s.charAt(i + j)))
                ) {
                    break;
                }
                if (j == m - 1) {
                    return true;
                }
            }
        }
        return false;

    }

    // Bit Manipulation + Brute force

    /// Let n and m be the lengths of s and sub, respectively, q be the length of mappings, and Σ be the character set. Here, ∣Σ∣=62.
    ///
    /// Time complexity: O(q+nm).
    ///
    /// Initializing the 62 bitmasks takes O(∣Σ∣)=O(1) time, and recording the replacement rules takes O(q) time. There are n−m+1=O(n) candidate substrings, each requiring at most m character checks, and computing the index and performing the bit operations at each position takes O(1) time.
    ///
    /// Space complexity: O(∣Σ∣) (or O(1) since ∣Σ∣=62 is fixed).
    ///
    /// We store one bitmask of 62 bits per character, which fits in a single 64-bit integer (or BigInt in JavaScript/TypeScript).

    static boolean matchReplacementI(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        long[] allowed = new long[62];
        for (int i = 0; i < 62; i++) {
            allowed[i] = 1L << i;
        }
        for (char[] p : mappings) {
            allowed[id(p[0])] |= 1L << id(p[1]);
        }
        for (int i = 0; i < n - m + 1; i++) {
            for (int j = 0; j < m; j++) {
                if (
                        (allowed[id(sub.charAt(j))] &
                                (1L << id(s.charAt(i + j)))) ==
                                0
                ) {
                    break;
                }
                if (j == m - 1) {
                    return true;
                }
            }
        }
        return false;
    }

    private static int id(char c) {
        if ('0' <= c && c <= '9') {
            return c - '0';
        }
        if ('A' <= c && c <= 'Z') {
            return c - 'A' + 10;
        }
        return c - 'a' + 36;
    }

}

