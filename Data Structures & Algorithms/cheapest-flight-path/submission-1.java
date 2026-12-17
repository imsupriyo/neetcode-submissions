class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
 List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] flight : flights) {
            adj.get(flight[0]).add(new int[]{flight[1], flight[2]});
        }
        
        int[] dist = new int[n];
        Arrays.fill(dist, (int) 1e9);
        dist[src] = 0;

        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{0, dist[src], src});

        while (!q.isEmpty()) {
            int[] temp = q.poll();
            int node = temp[2];
            int time = temp[1];
            int jump = temp[0];

            if (jump > k) continue;

            for (int[] child : adj.get(node)) {
                int cnode = child[0];
                int ctime = child[1];

                if (ctime + time < dist[cnode]) {
                    dist[cnode] = ctime + time;
                    q.offer(new int[]{jump+1, dist[cnode], cnode});
                }
            }
        }

        return dist[dst] == (int) 1e9 ? -1 : dist[dst];
    }
}
