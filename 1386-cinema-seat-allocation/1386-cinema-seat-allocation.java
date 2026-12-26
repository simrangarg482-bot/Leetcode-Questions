class Solution {
    public int maxNumberOfFamilies(int n, int[][] reservedSeats) {
        HashMap<Integer, ArrayList<Integer>> mp = new HashMap<>();
        for(int [] seat: reservedSeats) {
            mp.putIfAbsent(seat[0], new ArrayList<>());
            mp.get(seat[0]).add(seat[1]);
        }
        int count = (n - mp.size()) * 2;

        for(int row: mp.keySet()) {
            boolean left = true;
            boolean middle = true;
            boolean right = true;
            for(int seat: mp.get(row)) {
                if(seat >= 2 && seat <= 5) {
                    left = false;
                }
                if(seat >= 4 && seat <= 7) {
                    middle = false;
                }
                if(seat >= 6 && seat <= 9) {
                    right = false;
                }
            }
            if(left && right) {
                count += 2;
            } else if(left || middle || right) {
                count++;
            }
        }
        return count;
    }
}