import java.util.*;

class NumberOfOperationsToMakeNetworkConnected {

    public int makeConnected(int n, int[][] connections) {

        // Check whether enough cables exist
        if (connections.length < n - 1) {
            return -1;
        }

        // Build adjacency list
        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] connection : connections) {

            int u = connection[0];
            int v = connection[1];

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        boolean[] visited = new boolean[n];

        int components = 0;

        // Count connected components
        for (int i = 0; i < n; i++) {

            if (!visited[i]) {

                dfs(i, graph, visited);

                components++;
            }
        }

        // Minimum operations required
        return components - 1;
    }

    private void dfs(
            int node,
            List<List<Integer>> graph,
            boolean[] visited) {

        visited[node] = true;

        for (int neighbor : graph.get(node)) {

            if (!visited[neighbor]) {
                dfs(neighbor, graph, visited);
            }
        }
    }
}