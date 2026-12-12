class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        long max = 0, max2 = 0;
        for(int i = 0; i < n; i++){
            int num = abs(nums[i]);
            if(max < num){
                max2 = max;
                max = num;
            }else if(max2 < num) max2 = num;
        }
        return (long)(max * max2 * 100_000);
    }
    private int abs(int n) {
        return n>0? n:-n;
    }
}