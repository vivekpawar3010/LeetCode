class Solution {
    public int minimumBuckets(String hamsters) {
        if(("H" + hamsters + "H").contains("HHH")) return -1;
        char[] arrch = hamsters.toCharArray();
        int n = arrch.length;
        int ct =  n - hamsters.replace("H", "").length();
        int pairs = (n - hamsters.replace("H.H", "").length())/3;
        return ct - pairs;
    }
}