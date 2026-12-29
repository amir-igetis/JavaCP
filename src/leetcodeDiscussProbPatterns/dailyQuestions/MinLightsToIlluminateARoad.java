package leetcodeDiscussProbPatterns.dailyQuestions;

public class MinLightsToIlluminateARoad {
    public static void main(String[] args) {
        int[] lights = new int[]{0, 0, 0, 2, 0};
        System.out.println(minLights(lights));
    }

    // Difference Array + Greedy

    /// Let n be the length of the array lights.
    ///
    /// Time complexity: O(n).
    ///
    /// Building the difference array and traversing it to update the answer both take O(n) time.
    ///
    /// Space complexity: O(n).
    ///
    /// The difference array diff of length n+1 requires O(n) space.
    static int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                diff[Math.max(0, i - v)] += 1;
                diff[Math.min(n, i + v + 1)] -= 1;
            }
        }
        diff[n] += 1;

        int isLit = 0,
                len = 0;
        int ans = 0;
        for (int i = 0; i <= n; i++) {
            isLit += diff[i];

            if (isLit > 0) {
                ans += (len + 2) / 3;
                len = 0;
            } else {
                len++;
            }
        }

        return ans;
    }
}
