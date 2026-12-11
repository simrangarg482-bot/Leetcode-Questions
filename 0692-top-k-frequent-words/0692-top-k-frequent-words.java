class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        Map<String, Integer> mp = new HashMap<>(); 
        for(String s: words) {
            mp.put(s, mp.getOrDefault(s,0) + 1);
        }
         PriorityQueue<String> pq = new PriorityQueue<>((w1, w2) -> {
            if(!mp.get(w1).equals(mp.get(w2))) {
                return mp.get(w2) - mp.get(w1); // higher freq first
            }
            return w1.compareTo(w2); // lexicographically smaller first
        });
        for(String word: mp.keySet()) {
            pq.add(word);
        }
        List<String> result = new ArrayList<>();
        while(k-- > 0) {
            result.add(pq.poll());
        }
            return result;
    }
}