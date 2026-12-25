class Solution {
    public int product(int n) {
        int ans = 1;
        while(n != 0) {
            int rem = n % 10;
            ans = ans * rem;
            n = n / 10;
        }
        return ans;
    }
    public int summ(int n) {
        int ans = 0;
        while(n != 0) {
            int rem = n % 10;
            ans = ans + rem;
            n = n / 10;
        }
        return ans;
    }
    public boolean checkDivisibility(int n) {
        int prod = product(n);
        int sum = summ(n);
        if(n % (prod + sum) == 0) return true;
        return false;
    }
}