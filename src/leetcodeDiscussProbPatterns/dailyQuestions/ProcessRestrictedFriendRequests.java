package leetcodeDiscussProbPatterns.dailyQuestions;

import java.util.Arrays;

public class ProcessRestrictedFriendRequests {
    public static void main(String[] args) {
        int n = 3;
        int[][] restrictions = new int[][]{{0, 1}};
        int[][] requests = new int[][]{{0, 2}, {2, 1}};
        System.out.println(Arrays.toString(friendRequests(n, restrictions, requests)));
    }

    // Union Find

    /// Let n be the number of people, m be the length of restrictions, q be the length of requests, and α(⋅) be the inverse Ackermann function, which represents the amortized time complexity of a union-find operation with path compression and union by rank.
    ///
    /// Time complexity: O(n+q⋅m⋅α(n)).
    ///
    /// Initializing the union-find structure takes O(n) time. For each of the q requests, in the worst case we iterate through all m restrictions and perform findset operations, which take O(α(n)) time each.
    ///
    /// Space complexity: O(n).
    ///
    /// This is the auxiliary space required by the union-find structure (parent and size arrays).
    static boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        UnionFind uf = new UnionFind(n);
        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int[] req = requests[i];
            int x = uf.findset(req[0]),
                    y = uf.findset(req[1]);
            if (x != y) {
                boolean check = true;
                for (int[] res : restrictions) {
                    int u = uf.findset(res[0]),
                            v = uf.findset(res[1]);
                    if ((x == u && y == v) || (x == v && y == u)) {
                        check = false;
                        break;
                    }
                }
                if (check) {
                    ans[i] = true;
                    uf.unite(x, y);
                } else {
                    ans[i] = false;
                }
            } else {
                ans[i] = true;
            }
        }
        return ans;
    }

    // Union-find template
    private static class UnionFind {

        int[] parent;
        int[] size;
        int n;
        int setCount;

        public UnionFind(int _n) {
            n = _n;
            setCount = _n;
            parent = new int[n];
            size = new int[n];
            Arrays.fill(size, 1);
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        public int findset(int x) {
            if (parent[x] != x) {
                parent[x] = findset(parent[x]);
            }
            return parent[x];
        }

        public boolean unite(int x, int y) {
            x = findset(x);
            y = findset(y);
            if (x == y) {
                return false;
            }
            if (size[x] < size[y]) {
                int temp = x;
                x = y;
                y = temp;
            }
            parent[y] = x;
            size[x] += size[y];
            setCount--;
            return true;
        }

        public boolean connected(int x, int y) {
            x = findset(x);
            y = findset(y);
            return x == y;
        }
    }
}
