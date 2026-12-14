class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> adj = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] time : times) {
            adj.get(time[0]).add(new int[]{time[1], time[2]});
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(x -> x[1]));
        pq.offer(new int[]{k, 0});

        int t = 0;
        while (!pq.isEmpty()) {
            int[] temp = pq.poll();
            int node = temp[0];
            int time = temp[1];

            if(visited.contains(node))  continue;
            
            t = time;
            visited.add(node);

            for (int[] nei : adj.get(node)) {
                if (!visited.contains(nei[0])) {
                    pq.offer(new int[]{nei[0], time + nei[1]});
                }
            }
        }
        return visited.size() == n ? t : -1;
    }
}
