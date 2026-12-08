class Solution {
    public List<Integer> partitionLabels(String s) {
        // Store the last occurrence index of each lowercase letter
        int[] lastIndex = new int[26];
        for (int i = 0; i < s.length(); i++) {
            lastIndex[s.charAt(i) - 'a'] = i;
        }
        List<Integer> result = new ArrayList<>();
        int start = 0; // Start index of the current partition
        int end = 0;   // Farthest last index of characters seen in the current partition
        for (int i = 0; i < s.length(); i++) {
            // Extend the current partition's boundary if the current character appears later
            end = Math.max(end, lastIndex[s.charAt(i) - 'a']);
            // When the current index reaches the farthest boundary, make a cut
            if (i == end) {
                result.add(end - start + 1);
                start = i + 1;
            }
        }
        return result;
    }
}