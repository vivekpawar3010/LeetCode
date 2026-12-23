class Solution {
    public boolean isPerfectSquare(int num) {
        long i = 1, j = num;
        while(i <= j){
            long m = i + (j - i)/2;
            if(m * m == num) return true;
            else if(m * m > num) j = m - 1;
            else i = m + 1;
        }
        return false;
    }
}