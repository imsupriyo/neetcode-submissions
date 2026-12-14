class Solution {
    public int minCostConnectPoints(int[][] points) {
        if (points.length == 0)
            return 0;
        int sum = 0;
        int n = points.length;
        Queue<Data> q = new PriorityQueue<>((a, b) -> a.weight - b.weight);
        int[] visited = new int[n];
        q.add(new Data(0, 0));

        while (!q.isEmpty()) {
            Data it = q.poll();
            int w = it.weight;
            int nd = it.node;
            if (visited[nd] == 1)
                continue;
            visited[nd] = 1;
            sum += w;
            for (int i = 0; i < n; i++) {
                if (visited[i] == 1)
                    continue;
                int row = Math.abs(points[nd][0] - points[i][0]);
                int col = Math.abs(points[nd][1] - points[i][1]);
                q.offer(new Data(row + col, i));
            }
        }
        return sum;
    }

    class Data {
        int weight;
        int node;

        public Data(int weight, int node) {
            this.weight = weight;
            this.node = node;
        }
    }
}
