class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n = nums.length;
        int temp[] = new int[n];   // holds the values of the current step

        for (int j = 0; j < k; j++) {
            for (int i = 0; i < n; i++) {
                temp[i] = nums[i];                                  // default: no change
                if (i > 0 && nums[i] > nums[i - 1]) temp[i]++;      // left neighbour is smaller
                if (i < n - 1 && nums[i] <= nums[i + 1]) temp[i]--; // right neighbour is greater or equal
            }
            // apply the step: new values become the input of the next step
            for (int i = 0; i < n; i++) {
                nums[i] = temp[i];
            }
        }
        return nums;
    }
}