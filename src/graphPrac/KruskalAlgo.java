
package graphPrac;

import java.util.ArrayList;
import java.util.Collections;

public class KruskalAlgo {

    static class Edge implements Comparable<Edge> {
        int src, dest, weight;

        Edge(int src, int dest, int weight) {
            this.src = src;
            this.dest = dest;
            this.weight = weight;
        }

        public int compareTo(Edge other) {
            return this.weight - other.weight;
        }
    }

    // Find operation with path compression
    static int find(int[] parent, int node) {
        if (parent[node] == node) {
            return node;
        }

        return parent[node] = find(parent, parent[node]);
    }

    // Union operation
    static void union(int[] parent, int[] rank, int u, int v) {
        int rootU = find(parent, u);
        int rootV = find(parent, v);

        if (rootU == rootV) return;

        if (rank[rootU] < rank[rootV]) {
            parent[rootU] = rootV;
        } else if (rank[rootU] > rank[rootV]) {
            parent[rootV] = rootU;
        } else {
            parent[rootV] = rootU;
            rank[rootU]++;
        }
    }

    static int spanningTree(int v, ArrayList<ArrayList<int[]>> adj) {

        ArrayList<Edge> edges = new ArrayList<>();

        // Convert adjacency list into edge list
        for (int i = 0; i < v; i++) {
            for (int[] edge : adj.get(i)) {
                int node = edge[0];
                int weight = edge[1];

                // Avoid adding duplicate undirected edges
                if (i < node) {
                    edges.add(new Edge(i, node, weight));
                }
            }
        }

        // Sort edges by weight
        Collections.sort(edges);

        int[] parent = new int[v];
        int[] rank = new int[v];

        for (int i = 0; i < v; i++) {
            parent[i] = i;
        }

        int mstWeight = 0;
        int count = 0;

        // Kruskal's Algorithm
        for (Edge edge : edges) {

            int u = edge.src;
            int w = edge.dest;

            if (find(parent, u) != find(parent, w)) {

                mstWeight += edge.weight;

                union(parent, rank, u, w);

                count++;

                if (count == v - 1) {
                    break;
                }
            }
        }

        return mstWeight;
    }

    public static void main(String[] args) {

        int v = 6;

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for (int i = 0; i < v; i++) {
            adj.add(new ArrayList<>());
        }

        // Undirected weighted graph
        adj.get(0).add(new int[]{1, 4});
        adj.get(1).add(new int[]{0, 4});

        adj.get(0).add(new int[]{2, 4});
        adj.get(2).add(new int[]{0, 4});

        adj.get(1).add(new int[]{2, 2});
        adj.get(2).add(new int[]{1, 2});

        adj.get(1).add(new int[]{3, 5});
        adj.get(3).add(new int[]{1, 5});

        adj.get(2).add(new int[]{3, 5});
        adj.get(3).add(new int[]{2, 5});

        adj.get(2).add(new int[]{4, 11});
        adj.get(4).add(new int[]{2, 11});

        adj.get(3).add(new int[]{4, 2});
        adj.get(4).add(new int[]{3, 2});

        adj.get(3).add(new int[]{5, 6});
        adj.get(5).add(new int[]{3, 6});

        adj.get(4).add(new int[]{5, 1});
        adj.get(5).add(new int[]{4, 1});

        System.out.println("Minimum Spanning Tree Weight: "
                + spanningTree(v, adj));
    }
}
