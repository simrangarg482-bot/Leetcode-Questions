class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> result = new ArrayList<>();
        Map<Integer, Integer> mp = new HashMap<>();
        for(int i=0; i<bulbs.size(); i++) {
            if(!mp.containsKey(bulbs.get(i))) {
                mp.put(bulbs.get(i), 1);
            } else {
                mp.put(bulbs.get(i), mp.get(bulbs.get(i)) + 1);
            }
        }
        for(int i: mp.keySet()) {
            if(mp.get(i) % 2 != 0) {
                result.add(i);
            }
        }
        Collections.sort(result);
        return result;
    }
}