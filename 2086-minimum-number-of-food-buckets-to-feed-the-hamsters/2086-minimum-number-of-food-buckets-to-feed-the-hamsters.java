class Solution {
    public int minimumBuckets(String hamster) {
        int n = hamster.length();
        char[] arr = hamster.toCharArray();
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] != 'H') {
                continue;
            }
            if (i > 0 && arr[i - 1] == 'F') {
                continue;
            }
            if (i + 1 < n && arr[i + 1] == '.') {
                arr[i + 1] = 'F';
                count++;
            }
            else if (i > 0 && arr[i - 1] == '.') {
                arr[i - 1] = 'F';
                count++;
            }
            else {
                return -1;
            }
        }
        return count;
    }
}