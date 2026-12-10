class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        HashMap<Integer, Integer> mp = new HashMap<>();
        
        for(int i = 0; i < n; i++){
            mp.put(nums[i], i);
        }

        for(int[] pair : operations){
            int idx = mp.get(pair[0]);

            mp.remove(pair[0]);
            mp.put(pair[1], idx);
        }

        for(Map.Entry<Integer, Integer> entry : mp.entrySet()) {
            nums[entry.getValue()] = entry.getKey();
        }

        return nums;
    }
}