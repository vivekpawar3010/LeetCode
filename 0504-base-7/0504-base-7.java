class Solution {
    public String convertToBase7(int num) {
        if(num == 0) return "0";
        StringBuilder sb = new StringBuilder();
        boolean neg = num < 0;
        num = num>0? num:-num;

        while(num > 0){
            sb.append(num % 7);
            num = num / 7;
        }
        if(neg) sb.append("-");
        return sb.reverse().toString();
    }
}