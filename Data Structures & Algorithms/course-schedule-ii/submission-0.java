class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }

        int[] indegree = new int[numCourses];
        for (int[] pr : prerequisites) {
            adj.get(pr[1]).add(pr[0]);
            indegree[pr[0]]++;
        }

        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0)
                q.offer(i);
        }

        int[] res = new int[numCourses];
        int idx = 0;
        while (!q.isEmpty()) {
            Integer node = q.poll();
            res[idx++] = node;

            for (int n : adj.get(node)) {
                indegree[n]--;
                if (indegree[n] == 0)
                    q.offer(n);
            }
        }
        return idx == numCourses ? res : new int[]{};
    }
}
