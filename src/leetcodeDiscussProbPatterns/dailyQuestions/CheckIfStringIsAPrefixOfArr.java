package leetcodeDiscussProbPatterns.dailyQuestions;

public class CheckIfStringIsAPrefixOfArr {
    public static void main(String[] args) {
        String s = "iloveleetcode";
        String[] words = new String[]{"i", "love", "leetcode", "apples"};
        System.out.println(isPrefixString(s, words));
    }

    // Character-by-Character Comparison

    /// Let n be the length of s, and let m be the total length of all strings in words.
    ///
    /// Time complexity: O(min(n,m)).
    ///
    /// Since every string in words is non-empty, we inspect at most n characters (stopping as soon as s is matched or a mismatch occurs) and at most m characters in total across words, doing O(1) work per character.
    ///
    /// Space complexity: O(1).
    ///
    /// We only use a constant number of scalar variables.
    static boolean isPrefixString(String s, String[] words) {
        int i = 0;
        int n = s.length();
        for (String word : words) {
            for (int j = 0; j < word.length(); j++) {
                if (i < n && word.charAt(j) == s.charAt(i)) {
                    ++i;
                } else {
                    // s ended early or the current character does not match
                    return false;
                }
            }
            if (i == n) {
                // The prefix condition is satisfied
                return true;
            }
        }
        // s still has characters left after all words have been traversed
        return false;
    }
}
