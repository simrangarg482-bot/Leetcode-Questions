// same as dijikshtra's algorithm, bas answer array me initially saari values 0 hongi and src node me 1 hoga, not 0 because 1 node se ussi node pe jaane ki probability 1 hogi, vahan 0 isliye lete the qki vahan distance tha and ek node se usse node pe jaane ka distance 0 hoga 
class Solution {
    class Pair {
        int node;
        double prob;
        Pair(int node, double prob) {
            this.node = node;
            this.prob = prob;
        }
    }
    public double maxProbability(int n, int[][] edges, double[] succProb, int start, int end) {
        List<List<Pair>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            double p = succProb[i];
            adj.get(u).add(new Pair(v, p));
            adj.get(v).add(new Pair(u, p));
        }
        double[] ans = new double[n];
        Arrays.fill(ans, 0.0);
        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> Double.compare(b.prob, a.prob));
        ans[start] = 1.0;
        pq.add(new Pair(start, 1.0));
        while (!pq.isEmpty()) {
            Pair top = pq.poll();
            int node = top.node;
            double prob = top.prob;
            if (prob < ans[node]) continue;
            for (Pair p : adj.get(node)) {
                double newProb = top.prob * p.prob;
                if (newProb > ans[p.node]) {
                    ans[p.node] = newProb;
                    pq.add(new Pair(p.node, newProb));
                }
            }
        }
        return ans[end];
    }
}