class Solution {
    class Pair implements Comparable<Pair>{
        int ele;
        int freq;
        Pair(int ele, int freq) {
            this.ele = ele;
            this.freq = freq;
        }
        public int compareTo(Pair p) {
            if(this.freq == p.freq) {
                return this.ele - p.ele;
            }
            return this.freq - p.freq;
        }
    }
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> mp = new HashMap<>();

        for(int ele: nums) {
            if(mp.containsKey(ele)) {
                mp.put(ele, mp.get(ele) + 1);
            } else {
                mp.put(ele, 1);
            }
        }
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        for(int key: mp.keySet()) {
            int freq = mp.get(key);
            pq.add(new Pair(key, freq));

            if(pq.size() > k) pq.remove();
        }
        int[] ans = new int[k];
        int i = 0;
        while (pq.size() > 0) {
            ans[i++] = pq.remove().ele;
        }
        return ans;
    }
}