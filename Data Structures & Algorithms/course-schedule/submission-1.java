class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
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

        int count = 0;
        while (!q.isEmpty()) {
            Integer node = q.poll();
            count++;

            for (int n : adj.get(node)) {
                indegree[n]--;
                if (indegree[n] == 0)
                    q.offer(n);
            }
        }
        return count == numCourses;
    }
}
