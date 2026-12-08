class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length, ans = 0;
        long tSum = 0, left = 0, best = Long.MAX_VALUE;

        for(int x : nums) tSum += x;

        for(int i = 0; i < n; i++){
            left += nums[i];
            long diff = Math.abs(left / (i + 1) - (tSum - left) / Math.max(n - i - 1, 1));
            if(diff < best){
                best = diff;
                ans = i;
            }
        }

        return ans;
    }
}