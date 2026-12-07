// Bellman-Ford algorithm, in case graph is undirected, make it directed first to apply this algo
class Solution {
    public int networkDelayTime(int[][] times, int n, int src) {
        int [] dist = new int[n+1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;
        for(int i=1; i<=n-1; i++) {
            for(int j=0; j<times.length; j++) {
                int u = times[j][0];
                int v = times[j][1];
                int wt = times[j][2];
                if(dist[u] != Integer.MAX_VALUE && dist[u] + wt < dist[v]) {
                    dist[v] = dist[u] + wt;
                }
            }
        }
        // nth time relaxation for -ve detection
        // for(int i = 0; i<times.length; i++) {
        //     int u = times[i][0];
        //     int v = times[i][1];
        //     int wt = times[i][2];
        //     if(dist[u] != Integer.MAX_VALUE && dist[u] + wt < dist[v]) {
        //         return -1;
        //     }
        // }
        int max = 0;
        for(int i=1; i<dist.length; i++) {
            if(dist[i] == Integer.MAX_VALUE) return -1;
            max = Math.max(max, dist[i]);
        }
        return max;
    }
}