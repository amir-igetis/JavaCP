package leetcodeDiscussProbPatterns.dailyQuestions;

import java.util.*;

public class SmallestStringWithSwaps {
    public static void main(String[] args) {
        String s = "dcab";
        List<List<Integer>> pairs = new ArrayList<>(List.of(
                new ArrayList<>(List.of(0, 3)),
                new ArrayList<>(List.of(1, 2))
        ));
        System.out.println(smallestStringWithSwaps(s, pairs));
    }

    static String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        DisjointSet ds = new DisjointSet(n);

        // 1. Union all connected indices
        for (List<Integer> pair : pairs) {
            ds.unionBySize(pair.get(0), pair.get(1));
        }

        // 2. Group characters by their component's ultimate parent in a min-heap
        Map<Integer, PriorityQueue<Character>> componentMap = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = ds.findUPar(i);
            componentMap.computeIfAbsent(root, k -> new PriorityQueue<>()).offer(s.charAt(i));
        }

        // 3. Build the smallest string by polling the smallest available char for each index's component
        StringBuilder result = new StringBuilder(n);
        for (int i = 0; i < n; i++) {
            int root = ds.findUPar(i);
            result.append(componentMap.get(root).poll());
        }

        return result.toString();
    }

    private static class DisjointSet {
        private int[] parent;
        private int[] size;

        public DisjointSet(int n) {
            parent = new int[n];
            size = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        public int findUPar(int node) {
            if (node == parent[node]) {
                return node;
            }
            return parent[node] = findUPar(parent[node]); // Path compression
        }

        public void unionBySize(int u, int v) {
            int ulpU = findUPar(u);
            int ulpV = findUPar(v);
            if (ulpU == ulpV) return;

            if (size[ulpU] < size[ulpV]) {
                parent[ulpU] = ulpV;
                size[ulpV] += size[ulpU];
            } else {
                parent[ulpV] = ulpU;
                size[ulpU] += size[ulpV];
            }
        }
    }
}
