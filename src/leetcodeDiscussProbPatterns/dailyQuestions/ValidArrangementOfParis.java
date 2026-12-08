package leetcodeDiscussProbPatterns.dailyQuestions;

import java.util.*;

public class ValidArrangementOfParis {
    public static void main(String[] args) {
        int[][] pairs = new int[][]{{5, 1}, {4, 5}, {11, 9}, {9, 4}};
        int[][] ans = validArrangement(pairs);
        int[][] res = validArrangementI(pairs);
        for (int[] i : ans)
            for (int j : i)
                System.out.print(j + " ");
        System.out.println();
        System.out.println("another method ");
        for (int[] i : res)
            for (int j : i)
                System.out.print(j + " ");
        System.out.println();
    }

    // Eulerian Path (Recursive)

    /// Let n be the number of pairs in the input pairs, V be the number of unique vertices in the graph formed by these pairs, and E be the number of edges in the graph, which equals n since each pair represents an edge.
    ///
    /// Time Complexity: O(V+E)
    ///
    /// Building the adjacency list and tracking degrees involves iterating through each pair once. For each pair, we perform constant-time operations to update the adjacency list and degree maps. This step takes O(n) time.
    ///
    /// To find the start node, we iterate through the outDegree map, which has at most V entries. For each entry, we perform constant-time operations. This step takes O(V) time.
    ///
    /// In the DFS traversal, we visit each edge exactly once. Since there are E edges, the DFS traversal itself takes O(E) time. During the traversal, we perform constant-time operations per edge, like popping from the deque and pushing to the result array.
    ///
    /// Reversing the result array takes O(V) time because it contains V vertices. Finally, constructing the result pairs requires iterating through the result array once, performing constant-time operations for each vertex. This step also takes O(V) time.
    ///
    /// Overall, the dominant term in the time complexity is O(V+E). Given that E=n, the time complexity can be expressed as O(V+n).
    ///
    /// Space Complexity: O(V+E)
    ///
    /// The adjacency list stores E edges, with each edge stored in a deque associated with a vertex. Thus, the total space used by the adjacency list is O(V+E).
    ///
    /// The degree maps, both inDegree and outDegree, store one entry per unique vertex. Therefore, they take O(V) space.
    ///
    /// The result array stores V vertices, requiring O(V) space.
    ///
    /// The maximum depth of the recursive stack during DFS is V, so the recursive stack requires O(V) space.
    ///
    /// Overall, the space complexity is dominated by the adjacency list, resulting in O(V+E). Given that E=n, the space complexity can be expressed as O(V+n).
    static int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adjacencyMatrix = new HashMap<>();
        Map<Integer, Integer> inDegree = new HashMap<>();
        Map<Integer, Integer> outDegree = new HashMap<>();

        // Build the adjacency list and track in-degrees and out-degrees
        for (int[] pair : pairs) {
            int start = pair[0], end = pair[1];
            adjacencyMatrix
                    .computeIfAbsent(start, k -> new ArrayDeque<>())
                    .add(end);
            outDegree.put(start, outDegree.getOrDefault(start, 0) + 1);
            inDegree.put(end, inDegree.getOrDefault(end, 0) + 1);
        }

        List<Integer> result = new ArrayList<>();

        // Find the start node (outDegree == inDegree + 1)
        int startNode = -1;
        for (int node : outDegree.keySet()) {
            if (outDegree.get(node) == inDegree.getOrDefault(node, 0) + 1) {
                startNode = node;
                break;
            }
        }

        // If no such node exists, start from the first pair's first element
        if (startNode == -1) {
            startNode = pairs[0][0];
        }

        // Start DFS traversal
        visit(startNode, adjacencyMatrix, result);

        // Reverse the result since DFS gives us the path in reverse
        Collections.reverse(result);

        // Construct the result pairs
        int[][] pairedResult = new int[result.size() - 1][2];
        for (int i = 1; i < result.size(); i++) {
            pairedResult[i - 1] = new int[]{
                    result.get(i - 1),
                    result.get(i),
            };
        }

        return pairedResult;
    }

    private static void visit(
            int node,
            Map<Integer, Deque<Integer>> adjMatrix,
            List<Integer> res
    ) {
        Deque<Integer> neighbors = adjMatrix.get(node);
        while (neighbors != null && !neighbors.isEmpty()) {
            int nextNode = neighbors.pollFirst();
            visit(nextNode, adjMatrix, res);
        }
        res.add(node);

    }

    // Hierholzer's Algorithm (Iterative)

    /// Let n be the number of pairs in the input pairs, V be the number of unique vertices in the graph formed by these pairs, and E be the number of edges in the graph, which equals n since each pair represents an edge.
    ///
    /// Time Complexity: O(V+E)
    ///
    /// Building the adjacency list and tracking in-degrees and out-degrees requires iterating through each pair once. For each pair, we perform constant-time operations to update the adjacency list and the degree maps. This step takes O(n) time.
    ///
    /// To find the start node, we iterate through the outDegree map, which has at most V entries. For each entry, we perform constant-time operations. This step takes O(V) time.
    ///
    /// The DFS traversal (implemented iteratively with a stack) visits each edge exactly once. Since there are E edges, the DFS traversal itself takes O(E) time. During the traversal, we perform constant-time operations for each edge, such as popping from the deque and pushing to the result array.
    ///
    /// Reversing the result array takes O(V) time, as it contains V vertices. Constructing the result pairs involves iterating through the result array once, performing constant-time operations for each vertex. This step also takes O(V) time.
    ///
    /// Overall, the dominant term in the time complexity is O(V+E). Since E=n, the time complexity can also be expressed as O(V+n).
    ///
    /// Space Complexity: O(V+E)
    ///
    /// The adjacency matrix stores E edges, with each edge stored in a deque associated with a vertex. The total space used by the adjacency matrix is O(V+E).
    ///
    /// The inDegree and outDegree maps store one entry per unique vertex. Thus, both maps together take O(V) space.
    ///
    /// The result array stores V vertices, which require O(V) space.
    ///
    /// The maximum depth of the stack during the DFS traversal is V, as it corresponds to the number of vertices. Thus, the stack uses O(V) space.
    ///
    /// Overall, the space complexity is dominated by the adjacency matrix, resulting in O(V+E). Since E=n, the space complexity can be expressed as O(V+n).
    static int[][] validArrangementI(int[][] pairs) {
        HashMap<Integer, LinkedList<Integer>> adjacencyMatrix = new HashMap<>();
        HashMap<Integer, Integer> inDegree = new HashMap<>(), outDegree =
                new HashMap<>();

        // Build the adjacency list and track in-degrees and out-degrees
        for (int[] pair : pairs) {
            int start = pair[0], end = pair[1];
            adjacencyMatrix.putIfAbsent(start, new LinkedList<>());
            adjacencyMatrix.get(start).add(end);
            outDegree.put(start, outDegree.getOrDefault(start, 0) + 1);
            inDegree.put(end, inDegree.getOrDefault(end, 0) + 1);
        }

        ArrayList<Integer> result = new ArrayList<>();

        // Find the start node (outDegree == inDegree + 1)
        int startNode = -1;
        for (int node : outDegree.keySet()) {
            if (outDegree.get(node) == inDegree.getOrDefault(node, 0) + 1) {
                startNode = node;
                break;
            }
        }

        // If no such node exists, start from the first pair's first element
        if (startNode == -1) {
            startNode = pairs[0][0];
        }

        Stack<Integer> nodeStack = new Stack<>();
        nodeStack.push(startNode);

        // Iterative DFS using stack
        while (!nodeStack.empty()) {
            int node = nodeStack.peek();
            if (
                    adjacencyMatrix.getOrDefault(node, new LinkedList<>()).size() >
                            0
            ) {
                // Visit the next node
                int nextNode = adjacencyMatrix.get(node).removeFirst();
                nodeStack.push(nextNode);
            } else {
                // No more neighbors to visit, add node to result
                result.add(node);
                nodeStack.pop();
            }
        }

        // Reverse the result since we collected nodes in reverse order
        Collections.reverse(result);

        // Construct the result pairs
        int[][] pairedResult = new int[result.size() - 1][2];
        for (int i = 1; i < result.size(); ++i) {
            pairedResult[i - 1][0] = result.get(i - 1);
            pairedResult[i - 1][1] = result.get(i);
        }

        return pairedResult;
    }

}
