package leetcodeDiscussProbPatterns.dailyQuestions;

public class ResultingStringAfterAdjacentRemovals {
    public static void main(String[] args) {
        String s = "abc";
        System.out.println(resultingString(s));
    }

    // Stack

    /// Let n be the length of the input string s.
    ///
    /// Time complexity: O(n).
    ///
    /// Each character is pushed onto and popped from the stack at most once.
    ///
    /// Space complexity: O(n).
    ///
    /// In the worst case, all characters remain in the stack.
    static String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        for (char ch : s.toCharArray()) {
            if (!sb.isEmpty()) {
                int t = Math.abs(sb.charAt(sb.length() - 1) - ch);
                if (t == 1 || t == 25) {
                    sb.deleteCharAt(sb.length() - 1);
                    continue;
                }
            }
            sb.append(ch);
        }
        return sb.toString();
    }
}
