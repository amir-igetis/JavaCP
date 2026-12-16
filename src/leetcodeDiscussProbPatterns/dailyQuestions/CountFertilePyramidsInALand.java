package leetcodeDiscussProbPatterns.dailyQuestions;

public class CountFertilePyramidsInALand {
    public static void main(String[] args) {
        int[][] grid = new int[][]{{0, 1, 1, 0}, {1, 1, 1, 1}};
        System.out.println(countPyramids(grid));
    }

    // DP

    /// Let m and n be the number of rows and columns in grid, respectively.
    ///
    /// Time complexity: O(mn).
    ///
    /// We traverse the m×n grid twice, performing O(1) work at each cell.
    ///
    /// Space complexity: O(mn).
    ///
    /// This is the space required to store the DP table f. In each pass, f[i,j] depends only on the immediately adjacent row (i+1 for upright pyramids and i−1 for inverse pyramids). Therefore, we can alternate between two one-dimensional arrays of length n, reducing the space complexity to O(n)
    static int countPyramids(int[][] grid) {
        int m = grid.length,
                n = grid[0].length;
        int[][] f = new int[m][n];
        int ans = 0;

        // Upright pyramids
        for (int i = m - 1; i >= 0; --i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 0) {
                    f[i][j] = -1;
                } else if (i == m - 1 || j == 0 || j == n - 1) {
                    f[i][j] = 0;
                } else {
                    f[i][j] =
                            Math.min(
                                    Math.min(f[i + 1][j - 1], f[i + 1][j]),
                                    f[i + 1][j + 1]
                            ) + 1;
                    ans += f[i][j];
                }
            }
        }

        // Inverse pyramids
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 0) {
                    f[i][j] = -1;
                } else if (i == 0 || j == 0 || j == n - 1) {
                    f[i][j] = 0;
                } else {
                    f[i][j] =
                            Math.min(
                                    Math.min(f[i - 1][j - 1], f[i - 1][j]),
                                    f[i - 1][j + 1]
                            ) + 1;
                    ans += f[i][j];
                }
            }
        }

        return ans;
    }
}
