class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] leftSide = new int[n];
        int[] rightSide = new int[n];

        int j = 0;
        for(int i = 0; i < n; i++){
            while(j < m && s.charAt(i) != t.charAt(j)) j++;
            if(j == m) leftSide[i] = -1;
            else {
                leftSide[i] = j;
                j++;
            }
        }

        if(leftSide[n - 1] != -1){
            return true;
        }

        j = m - 1;
        for(int i = n - 1; i >= 0; i--){
            while(j >= 0 && s.charAt(i) != t.charAt(j)) j--;
            if(j < 0) rightSide[i] = -1;
            else {
                rightSide[i] = j;
                j--;
            }
        }

        for(int i = 0; i < n; i++){
            int prev = (i == 0)? -1:leftSide[i - 1];
            int next = (i == n - 1)? m:rightSide[i + 1];

            if(i > 0 && prev == -1) continue;
            if(i < n - 1&& next == -1) continue;
            if(next - prev >= 2) return true;
        }

        return false;
    }
}