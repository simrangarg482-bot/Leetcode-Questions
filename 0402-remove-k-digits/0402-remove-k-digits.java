class Solution {
    public String removeKdigits(String num, int k) {
        if (k == num.length()) {
            return "0";
        }
        StringBuilder stack = new StringBuilder();
        for (char digit : num.toCharArray()) {
            // Pop larger digits from the stack while we still have removals left
            while (k > 0 && stack.length() > 0 && stack.charAt(stack.length() - 1) > digit) {
                stack.deleteCharAt(stack.length() - 1);
                k--;
            }
            stack.append(digit);
        }
        // If k > 0 (e.g., digits were already in non-decreasing order), remove from the end
        while (k > 0) {
            stack.deleteCharAt(stack.length() - 1);
            k--;
        }
        // Skip leading zeros
        int nonZeroIndex = 0;
        while (nonZeroIndex < stack.length() && stack.charAt(nonZeroIndex) == '0') {
            nonZeroIndex++;
        }
        String result = stack.substring(nonZeroIndex);
        return result.isEmpty() ? "0" : result;
    }
}