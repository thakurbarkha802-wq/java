class MinCostToConnectAllPoints {

    public int minCostConnectPoints(int[][] points) {

        int n = points.length;

        int[] minDist = new int[n];

        boolean[] visited = new boolean[n];

        java.util.Arrays.fill(minDist, Integer.MAX_VALUE);

        minDist[0] = 0;

        int totalCost = 0;

        for (int i = 0; i < n; i++) {

            int minIndex = -1;

            for (int j = 0; j < n; j++) {

                if (!visited[j] &&
                    (minIndex == -1 || minDist[j] < minDist[minIndex])) {

                    minIndex = j;
                }
            }

            visited[minIndex] = true;

            totalCost += minDist[minIndex];

            for (int j = 0; j < n; j++) {

                if (!visited[j]) {

                    int distance =
                        Math.abs(points[minIndex][0] - points[j][0]) +
                        Math.abs(points[minIndex][1] - points[j][1]);

                    minDist[j] = Math.min(minDist[j], distance);
                }
            }
        }

        return totalCost;
    }
}