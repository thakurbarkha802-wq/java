import java.util.*;

class EvaluateDivision {

    class Pair {
        String node;
        double weight;

        Pair(String node, double weight) {
            this.node = node;
            this.weight = weight;
        }
    }

    Map<String, List<Pair>> graph = new HashMap<>();

    public double[] calcEquation(
            List<List<String>> equations,
            double[] values,
            List<List<String>> queries) {

        // Build weighted graph
        for (int i = 0; i < equations.size(); i++) {

            String a = equations.get(i).get(0);
            String b = equations.get(i).get(1);

            double value = values[i];

            graph.putIfAbsent(a, new ArrayList<>());
            graph.putIfAbsent(b, new ArrayList<>());

            graph.get(a).add(new Pair(b, value));
            graph.get(b).add(new Pair(a, 1.0 / value));
        }

        double[] result = new double[queries.size()];

        for (int i = 0; i < queries.size(); i++) {

            String start = queries.get(i).get(0);
            String end = queries.get(i).get(1);

            if (!graph.containsKey(start) ||
                !graph.containsKey(end)) {

                result[i] = -1.0;

            } else if (start.equals(end)) {

                result[i] = 1.0;

            } else {

                Set<String> visited = new HashSet<>();

                result[i] = dfs(start, end, 1.0, visited);
            }
        }

        return result;
    }

    private double dfs(
            String current,
            String target,
            double product,
            Set<String> visited) {

        if (current.equals(target)) {
            return product;
        }

        visited.add(current);

        for (Pair neighbor : graph.get(current)) {

            if (!visited.contains(neighbor.node)) {

                double answer = dfs(
                    neighbor.node,
                    target,
                    product * neighbor.weight,
                    visited
                );

                if (answer != -1.0) {
                    return answer;
                }
            }
        }

        return -1.0;
    }
}