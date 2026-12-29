class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        if(edges.length == 0) {
            return Arrays.asList(0);
        }
        List<List<Integer>> adj = new ArrayList<>();
        int [] indegree = new int[n];
        for(int i=0; i<n; i++) {
            adj.add(new ArrayList<>());
        }
        for(int [] edge: edges) {
            int a = edge[0];
            int b = edge[1];
            adj.get(a).add(b);
            indegree[b]++;
            adj.get(b).add(a);
            indegree[a]++;
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i=0; i<n; i++) {
            if(indegree[i] == 1) {
                q.add(i);
            }
        }
         while(n > 2) {
            int size = q.size();
            n -= size;
            for(int i = 0; i < size; i++) {
                int front = q.poll();
                for(int ele : adj.get(front)) {
                    indegree[ele]--;
                    if(indegree[ele] == 1) {
                        q.add(ele);
                    }
                }
            }
        }
        return new ArrayList<>(q);
    }
}