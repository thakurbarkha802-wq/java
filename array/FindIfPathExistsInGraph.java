import java.util.*;

class FindIfPathExistsInGraph {

    public boolean validPath(
            int n,
            int[][] edges,
            int source,
            int destination) {

        // Build adjacency list
        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        // BFS initialization
        boolean[] visited = new boolean[n];

        Queue<Integer> queue = new LinkedList<>();

        queue.offer(source);
        visited[source] = true;

        // BFS traversal
        while (!queue.isEmpty()) {

            int node = queue.poll();

            if (node == destination) {
                return true;
            }

            for (int neighbor : graph.get(node)) {

                if (!visited[neighbor]) {

                    visited[neighbor] = true;

                    queue.offer(neighbor);
                }
            }
        }

        return false;
    }
}