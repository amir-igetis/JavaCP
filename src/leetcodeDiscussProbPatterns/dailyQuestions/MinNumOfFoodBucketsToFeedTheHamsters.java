package leetcodeDiscussProbPatterns.dailyQuestions;

public class MinNumOfFoodBucketsToFeedTheHamsters {
    public static void main(String[] args) {
        String hamsters = "H..H";
        System.out.println(minimumBuckets(hamsters));
    }

    // Greedy

    /// Let n be the length of the input string hamsters.
    ///
    /// Time complexity: O(n).
    ///
    /// We traverse the string hamsters once, performing O(1) work per visited position.
    ///
    /// Space complexity: O(1).
    ///
    /// Only a constant number of auxiliary variables are used.
    static int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int ans = 0;
        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    ans++;
                    // Skip the next two positions
                    i += 2;
                } else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.')
                    ans++;
                else return -1;
            }
        }
        return ans;
    }
}
