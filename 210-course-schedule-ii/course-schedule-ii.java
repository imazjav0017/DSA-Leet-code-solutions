class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<Integer>[] graph = new ArrayList[numCourses];
        for (int i = 0; i < numCourses; i++) {
            graph[i] = new ArrayList<>();
        }
        int[] indegrees = new int[numCourses];
        for (int[] preq : prerequisites) {
            int from = preq[1], to = preq[0];
            indegrees[to]++;
            graph[from].add(to);
        }
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) {
            if (indegrees[i] == 0)
                q.offer(i);
        }
        List<Integer> order = new ArrayList<>();
        boolean[] visited = new boolean[numCourses];
        int done = 0;
        while (!q.isEmpty()) {
            done++;
            int course = q.poll();
            order.add(course);
            List<Integer> next = graph[course];
            for (int c : next) {
                indegrees[c]--;
                if (indegrees[c] == 0) {
                    q.offer(c);
                }
            }
        }
        if (done == numCourses) {
            int[] res = new int[order.size()];

            for (int i = 0; i < order.size(); i++) {
                res[i] = order.get(i);
            }

            return res;
        } else
            return new int[] {};
    }
}