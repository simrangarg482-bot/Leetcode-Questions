class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        // Mark illumination ranges
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }
        // Prefix sum and count dark positions
        int sum = 0;
        int cnt = 0;
        int ans = 0;
        for (int i = 0; i < n; i++) {
            sum += diff[i];
            if (sum == 0) {
                cnt++;
            } 
            else {
                ans += (int) Math.ceil(cnt / 3.0);
                cnt = 0;
            }
        }
        // Handle remaining dark positions
        ans += (int) Math.ceil(cnt / 3.0);
        return ans;
    }
}