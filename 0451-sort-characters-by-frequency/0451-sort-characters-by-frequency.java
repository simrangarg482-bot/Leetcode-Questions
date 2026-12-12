class Solution {
    public String frequencySort(String s) {
        StringBuilder ans = new StringBuilder();
        Map<Character, Integer> mp = new HashMap<>();
        for(char ch: s.toCharArray()) {
            mp.put(ch, mp.getOrDefault(ch,0) + 1); 
        }
        List<Character> list = new ArrayList(mp.keySet());
        list.sort((obj1, obj2)-> mp.get(obj2) - mp.get(obj1));
        for(char ch: list) {
            for(int i=0; i< mp.get(ch); i++) {
                ans.append(ch);
            }
        }
        return ans.toString();
    }
}