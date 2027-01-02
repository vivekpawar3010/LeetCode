class Solution {
    public int secondHighest(String s) {
        boolean[] dig = new boolean[10];
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(ch <= '9' && ch >= '0') dig[ch - '0'] = true;
        }
        int ans = -1;
        for(int i = 9; i >= 0; i--){
            if(dig[i]){
                ans++;
                if(ans == 1) return i;
            }
        }
        return -1;
    }
}