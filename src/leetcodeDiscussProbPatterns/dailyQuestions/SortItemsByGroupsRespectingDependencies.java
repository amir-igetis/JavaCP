package leetcodeDiscussProbPatterns.dailyQuestions;

import java.util.*;

public class SortItemsByGroupsRespectingDependencies {
    public static void main(String[] args) {
        int n = 8;
        int m = 2;
        int[] group = new int[]{-1, -1, 1, 0, 0, 1, 0, -1};
        List<List<Integer>> beforeItems = new ArrayList<>(Arrays.asList(new ArrayList<Integer>(), new java.util.ArrayList<Integer>(java.util.Arrays.asList(6)), new java.util.ArrayList<Integer>(java.util.Arrays.asList(5)), new java.util.ArrayList<Integer>(java.util.Arrays.asList(6)), new java.util.ArrayList<Integer>(java.util.Arrays.asList(3, 6)), new java.util.ArrayList<Integer>(), new java.util.ArrayList<Integer>(), new java.util.ArrayList<Integer>()));
        System.out.println(Arrays.toString(sortItems(n, m, group, beforeItems)));
    }

    // Topo Sort
    /// Time Complexity: $O(n + m + E)$, where $E$ is the total number of dependency edges across all beforeItems lists. Both topological sorts visit every node and edge once.
    ///
    /// Space Complexity: $O(n + m + E)$ for the adjacency lists, indegree arrays, queues, and grouped item buckets.
    static int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // 1. Give ungrouped items (-1) their own unique group ID
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Build item graph and group graph
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }
        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        // For each item i, every prev in beforeItems[i] must come BEFORE i
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {
                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

                int prevGroup = group[prev];
                int currGroup = group[i];
                if (prevGroup != currGroup) {
                    groupGraph.get(prevGroup).add(currGroup);
                    groupIndegree[currGroup]++;
                }
            }
        }

        // 2. Topological sort on items and groups
        List<Integer> sortedItems = topoSort(itemGraph, itemIndegree, n);
        List<Integer> sortedGroups = topoSort(groupGraph, groupIndegree, m);

        if (sortedItems.isEmpty() || sortedGroups.isEmpty()) {
            return new int[0];
        }

        // 3. Group sorted items according to their item topological order
        Map<Integer, List<Integer>> groupToItems = new HashMap<>();
        for (int item : sortedItems) {
            groupToItems.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        // 4. Assemble final answer following sorted group order
        int[] result = new int[n];
        int idx = 0;
        for (int grp : sortedGroups) {
            List<Integer> itemsInGroup = groupToItems.get(grp);
            if (itemsInGroup != null) {
                for (int item : itemsInGroup) {
                    result[idx++] = item;
                }
            }
        }

        return result;
    }

    private static List<Integer> topoSort(List<List<Integer>> graph, int[] indegree, int totalNodes) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < totalNodes; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);
            for (int next : graph.get(curr)) {
                if (--indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order.size() == totalNodes ? order : Collections.emptyList();
    }
}
