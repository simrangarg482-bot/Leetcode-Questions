class Solution {
    public int maximumUnits(int[][] box, int trucksize) {
        int count = 0;
        Arrays.sort(box, (a, b) -> Integer.compare(b[1], a[1]));
        for (int[] arr : box) {
            int num = arr[0];
            int units = arr[1];
            int boxesToTake = Math.min(trucksize, num);
            count += boxesToTake * units;
            trucksize -= boxesToTake;
            if (trucksize == 0) {
                break;
            }
        }
        return count;
    }
}
