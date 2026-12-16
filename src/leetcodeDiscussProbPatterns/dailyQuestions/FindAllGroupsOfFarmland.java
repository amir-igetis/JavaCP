package leetcodeDiscussProbPatterns.dailyQuestions;

import java.util.*;

public class FindAllGroupsOfFarmland {
    public static void main(String[] args) {
        int[][] land = new int[][]{{1, 0, 0}, {0, 1, 1}, {0, 1, 1}};
        int[][] res = findFarmland(
                land
        );
        int[][] resI = findFarmlandI(
                land
        );
        int[][] resII = findFarmlandII(
                land
        );
        for (int[] i : res) {
            for (int j : i)
                System.out.print(j + " ");
            System.out.println();
        }
        System.out.println();

        // BFS
        for (int[] i : resI) {
            for (int j : i)
                System.out.print(j + " ");
            System.out.println();
        }
        System.out.println();

        // Greedy
        for (int[] i : resII) {
            for (int j : i)
                System.out.print(j + " ");
            System.out.println();
        }
        System.out.println();
    }

    // DFS

    /// Here, M is the number of rows in the matrix and N is the number of columns in the matrix.
    ///
    /// Time complexity: O(M⋅N)
    ///
    /// We will iterate over each cell in the matrix at most once because we used the visited array to prevent re-processing cells. All other helper functions like isWithinFarm are O(1). Hence, the total time complexity is O(M⋅N).
    ///
    /// Space complexity: O(M⋅N)
    ///
    /// The array visited is of size M⋅N; also, there will be stack space consumed by DFS that will be equal to the maximum number of active stack calls, which will be equal to M∗N if all cells are 1 in the matrix. Apart from this, there is also array ans, but the space used to store the result isn't considered part of space complexity. Hence, the total space complexity is O(M⋅N).
    static int[][] findFarmland(int[][] land) {
        boolean[][] visited = new boolean[land.length][land[0].length];
        List<int[]> ans = new ArrayList<>();

        for (int row1 = 0; row1 < land.length; row1++) {
            for (int col1 = 0; col1 < land[0].length; col1++) {
                if (land[row1][col1] == 1 && !visited[row1][col1]) {
                    row2 = 0;
                    col2 = 0;

                    DFS(land, visited, row1, col1);

                    int[] arr = new int[]{row1, col1, row2, col2};
                    ans.add(arr);
                }
            }
        }

        return ans.stream().toArray(int[][]::new);

    }

    // The four directions in which traversal will be done.
    private static int[][] dirs = {{-1, 0}, {0, -1}, {0, 1}, {1, 0}};
    // Global variables with 0 value initially.
    private static int row2, col2;

    // Returns true if the coordinate is within the boundary of the matrix.
    private static boolean isWithinFarm(int x, int y, int N, int M) {
        return x >= 0 && x < N && y >= 0 && y < M;
    }

    private static void DFS(int[][] land, boolean[][] visited, int x, int y) {
        visited[x][y] = true;
        // Maximum x and y for the bottom right cell.
        row2 = Math.max(row2, x);
        col2 = Math.max(col2, y);

        for (int[] dir : dirs) {
            // Neighbor cell coordinates.
            int newX = x + dir[0], newY = y + dir[1];

            // If the neighbor is within the matrix and is a farmland cell and is not visited yet.
            if (isWithinFarm(newX, newY, land.length, land[0].length) && !visited[newX][newY]
                    && land[newX][newY] == 1) {
                DFS(land, visited, newX, newY);
            }
        }
    }

    // BFS
    // Uses same dirs arr

    /// Here, M is the number of rows in the matrix and N is the number of columns in the matrix.
    ///
    /// Time complexity: O(M⋅N)
    ///
    /// We will iterate over each cell in the matrix at most once because of the visited array. All other helper functions like isWithinFarm are O(1). Hence, the total time complexity is O(M⋅N).
    ///
    /// Space complexity: O(M⋅N)
    ///
    /// The array visited is of size M⋅N, also there will be space consumed by the queue that can be equal to M∗N if all cells are 1 in the matrix. Apart from this, there is also array ans, but the space used to store the result isn't considered as part of the space complexity. Hence, the total space complexity is O(M⋅N).

    static int[][] findFarmlandI(int[][] land) {
        boolean[][] visited = new boolean[land.length][land[0].length];
        List<int[]> ans = new ArrayList<>();

        for (int row1 = 0; row1 < land.length; row1++) {
            for (int col1 = 0; col1 < land[0].length; col1++) {
                if (land[row1][col1] == 1 && !visited[row1][col1]) {
                    Queue<Pair<Integer, Integer>> q = new LinkedList<>();
                    q.add(new Pair<>(row1, col1));
                    visited[row1][col1] = true;

                    Pair<Integer, Integer> last = BFS(q, land, visited);

                    int[] arr = new int[]{row1, col1, last.getKey(), last.getValue()};
                    ans.add(arr);
                }
            }
        }

        return ans.toArray(new int[0][]);
    }

    private static boolean isWithinFarmI(int x, int y, int N, int M) {
        return x >= 0 && x < N && y >= 0 && y < M;
    }

    private static Pair<Integer, Integer> BFS(Queue<Pair<Integer, Integer>> q, int[][] land,
                                              boolean[][] visited) {
        Pair<Integer, Integer> curr = new Pair<>(0, 0);

        while (!q.isEmpty()) {
            curr = q.remove();
            int x = curr.getKey();
            int y = curr.getValue();

            for (int[] dir : dirs) {
                int newX = x + dir[0], newY = y + dir[1];

                if (isWithinFarmI(newX, newY, land.length, land[0].length)
                        && !visited[newX][newY] && land[newX][newY] == 1) {
                    visited[newX][newY] = true;
                    q.add(new Pair<>(newX, newY));
                }
            }
        }

        return curr;
    }

    private static class Pair<K, V> {
        private final K key;
        private final V value;

        Pair(K key, V value) {
            this.key = key;
            this.value = value;
        }

        K getKey() {
            return key;
        }

        V getValue() {
            return value;
        }
    }


    // Greedy

    /// Here, M is the number of rows in the matrix and N is the number of columns in the matrix.
    ///
    /// Time complexity: O(M⋅N)
    ///
    /// We will iterate over each cell in the matrix at most once because we mark the visited cells in the land array. Hence, the total time complexity is O(M⋅N).
    ///
    /// Space complexity: O(1)
    ///
    /// The only space required is ans but the space used to store the result isn't considered as part of space complexity. Hence, the total space complexity is constant.
    static int[][] findFarmlandII(int[][] land) {
        int N = land.length, M = land[0].length;
        List<int[]> ans = new ArrayList<>();

        for (int row1 = 0; row1 < N; row1++) {
            for (int col1 = 0; col1 < M; col1++) {
                if (land[row1][col1] == 1) {
                    int x = row1, y = col1;

                    for (x = row1; x < N && land[x][col1] == 1; x++) {
                        for (y = col1; y < M && land[x][y] == 1; y++) {
                            land[x][y] = 0;
                        }
                    }

                    int[] arr = new int[]{row1, col1, x - 1, y - 1};
                    ans.add(arr);
                }
            }
        }
        return ans.stream().toArray(int[][]::new);
    }


}
