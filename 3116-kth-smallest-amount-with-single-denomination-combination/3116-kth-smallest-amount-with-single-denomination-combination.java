class Solution {

    long[] lcms;
    int[] bits;
    int totalMasks;

    public long gcd(long a, long b) {
        while (b != 0) {
            long temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

    public long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }

    public void precompute(int[] coins, long limit) {

        int n = coins.length;
        totalMasks = 1 << n;

        lcms = new long[totalMasks];
        bits = new int[totalMasks];

        lcms[0] = 1;

        for (int mask = 1; mask < totalMasks; mask++) {

            // Remove the lowest set bit
            int prev = mask & (mask - 1);

            // Find which bit was removed
            int bit = Integer.numberOfTrailingZeros(mask ^ prev);

            bits[mask] = bits[prev] + 1;

            long g = gcd(lcms[prev], coins[bit]);

            // Avoid overflow
            long value = lcms[prev] / g;

            if (value > limit / coins[bit]) {
                lcms[mask] = limit + 1;
            } else {
                lcms[mask] = value * coins[bit];
            }
        }
    }

    public long count(long x) {

        long ans = 0;

        for (int mask = 1; mask < totalMasks; mask++) {

            long multiple = lcms[mask];

            if (multiple > x) {
                continue;
            }

            long value = x / multiple;

            if ((bits[mask] & 1) == 1) {
                ans += value;
            } else {
                ans -= value;
            }
        }

        return ans;
    }

    public long findKthSmallest(int[] coins, int k) {

        long high = Long.MAX_VALUE;

        for (int coin : coins) {
            high = Math.min(high, (long) coin * k);
        }

        precompute(coins, high);

        long low = 1;

        while (low < high) {

            long mid = low + (high - low) / 2;

            if (count(mid) >= k) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }
}