class Solution {
    public String replaceDigits(String s) {
        char[] charr = s.toCharArray();
        
        for (int i = 1; i < charr.length; i += 2) {
            charr[i] = shift(charr[i - 1], charr[i] - '0');
        }

        return new String(charr);
    }

    private char shift(char c, int n) {
        return (char)(c + n);
    }
}