class Solution {
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
        List<List<Integer>> adj = new ArrayList<>();
        int[] indegree = new int[numCourses];
        // Build graph
        for(int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        for(int[] edge : prerequisites) {
            int u = edge[0];
            int v = edge[1];
            adj.get(u).add(v);
            indegree[v]++;
        }
        // Store all prerequisites of every course
        boolean[][] isPrerequisite = new boolean[numCourses][numCourses];
        // Add courses with indegree 0
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < numCourses; i++) {
            if(indegree[i] == 0) {
                q.add(i);
            }
        }
        // Topological Sort
        while(!q.isEmpty()) {
            int node = q.poll();
            for(int neighbour : adj.get(node)) {
                // All prerequisites of node are also prerequisites of neighbour
                for(int i = 0; i < numCourses; i++) {
                    if(isPrerequisite[i][node]) {
                        isPrerequisite[i][neighbour] = true;
                    }
                }
                // node itself is a prerequisite of neighbour
                isPrerequisite[node][neighbour] = true;
                indegree[neighbour]--;
                if(indegree[neighbour] == 0) {
                    q.add(neighbour);
                }
            }
        }
        // Answer queries
        List<Boolean> result = new ArrayList<>();
        for(int[] query : queries) {
            int u = query[0];
            int v = query[1];
            result.add(isPrerequisite[u][v]);
        }
        return result;
    }
}