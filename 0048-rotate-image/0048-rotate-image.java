class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        for(int i=0; i<n; i++) {
            for(int j= i; j<n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        for(int i=0; i<n; i++) {
            int [] tempArr = matrix[i];
            reverse(tempArr);
        }
        return;
    }
        public static void reverse(int [] arr) {
            int st = 0;
            int en = arr.length-1;
            while(st<=en) {
                int k = arr[st];
                arr[st] = arr[en];
                arr[en] = k;
                st++;
                en--;
            }
    }
}