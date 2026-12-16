package leetcodeDiscussProbPatterns.dailyQuestions;

public class ReplaceAllDigitsWithChars {
    public static void main(String[] args) {
        String s = "a1c1e1";
        System.out.println(replaceDigits(s));
    }

    // Simulation

    /// Let n be the length of the string s.
    ///
    /// Time complexity: O(n).
    ///
    /// We iterate over the odd indices of the string once, performing O(1) work at each step. In languages with immutable strings, converting the string to a mutable array and back also takes O(n) time.
    ///
    /// Space complexity: O(1) for C and C++, and O(n) for the other languages.
    ///
    /// In C and C++, we modify the input string in place without allocating extra space. In the remaining languages, strings are immutable, so we allocate a mutable character or byte array of size n to build the result, requiring O(n) space.
    static String replaceDigits(String s) {
        char[] arr = s.toCharArray();
        for (int i = 1; i < arr.length; i += 2) {
            arr[i] = (char) (arr[i - 1] + (arr[i] - '0'));
        }
        return new String(arr);
    }
}
