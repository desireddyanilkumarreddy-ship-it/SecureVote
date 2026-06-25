package dsa;

import java.util.*;

public class GraphAlgorithms {

    private int vertices;
    private List<List<Integer>> graph;

    public GraphAlgorithms(int vertices) {

        this.vertices = vertices;

        graph = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            graph.add(new ArrayList<>());
        }
    }

    public void addEdge(int source, int destination) {
        graph.get(source).add(destination);
    }

    // =====================
    // BFS
    // =====================

    public void bfs(int start) {

        boolean[] visited = new boolean[vertices];

        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;

        queue.add(start);

        while (!queue.isEmpty()) {

            int node = queue.poll();

            System.out.print(node + " ");

            for (int neighbor : graph.get(node)) {

                if (!visited[neighbor]) {

                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }

        System.out.println();
    }

    // =====================
    // DFS
    // =====================

    public void dfs(int start) {

        boolean[] visited = new boolean[vertices];

        dfsUtil(start, visited);

        System.out.println();
    }

    private void dfsUtil(int node,
                         boolean[] visited) {

        visited[node] = true;

        System.out.print(node + " ");

        for (int neighbor : graph.get(node)) {

            if (!visited[neighbor]) {
                dfsUtil(neighbor, visited);
            }
        }
    }

    // =====================
    // Dijkstra
    // =====================

    public int[] dijkstra(int[][] graph,
                          int source) {

        int n = graph.length;

        int[] distance = new int[n];

        boolean[] visited = new boolean[n];

        Arrays.fill(distance,
                Integer.MAX_VALUE);

        distance[source] = 0;

        for (int count = 0;
             count < n - 1;
             count++) {

            int u = minDistance(
                    distance,
                    visited);

            visited[u] = true;

            for (int v = 0; v < n; v++) {

                if (!visited[v]
                        && graph[u][v] != 0
                        && distance[u]
                        != Integer.MAX_VALUE
                        && distance[u]
                        + graph[u][v]
                        < distance[v]) {

                    distance[v] =
                            distance[u]
                                    + graph[u][v];
                }
            }
        }

        return distance;
    }

    private int minDistance(
            int[] distance,
            boolean[] visited) {

        int min = Integer.MAX_VALUE;
        int minIndex = -1;

        for (int i = 0;
             i < distance.length;
             i++) {

            if (!visited[i]
                    && distance[i] <= min) {

                min = distance[i];
                minIndex = i;
            }
        }

        return minIndex;
    }

    // =====================
    // Topological Sort
    // =====================

    public void topologicalSort() {

        boolean[] visited =
                new boolean[vertices];

        Stack<Integer> stack =
                new Stack<>();

        for (int i = 0;
             i < vertices;
             i++) {

            if (!visited[i]) {

                topoUtil(
                        i,
                        visited,
                        stack);
            }
        }

        while (!stack.isEmpty()) {
            System.out.print(
                    stack.pop() + " ");
        }

        System.out.println();
    }

    private void topoUtil(
            int vertex,
            boolean[] visited,
            Stack<Integer> stack) {

        visited[vertex] = true;

        for (int neighbor :
                graph.get(vertex)) {

            if (!visited[neighbor]) {

                topoUtil(
                        neighbor,
                        visited,
                        stack);
            }
        }

        stack.push(vertex);
    }
}