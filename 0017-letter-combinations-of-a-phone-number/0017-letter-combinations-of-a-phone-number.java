class Solution {
    private void backtrack(int idx, String digits, StringBuilder temp, Map<Character, String> mp, List<String> result) {
        if(idx == digits.length()) {
            result.add(temp.toString());
            return;
        }
        String letters = mp.get(digits.charAt(idx));
        for(int i=0; i<letters.length(); i++) {
            temp.append(letters.charAt(i));
            backtrack(idx+1, digits, temp, mp, result);
            temp.deleteCharAt(temp.length()-1);
        }
    }
    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if (digits == null || digits.length() == 0) {
            return result;
        }
        Map<Character, String> map = new HashMap<>();
        map.put('2', "abc");
        map.put('3', "def");
        map.put('4', "ghi");
        map.put('5', "jkl");
        map.put('6', "mno");
        map.put('7', "pqrs");
        map.put('8', "tuv");
        map.put('9', "wxyz");
        backtrack(0, digits, new StringBuilder(), map, result);
        return result;
    }
}