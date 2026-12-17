class Solution {
    public int[] constructRectangle(int area) {
        int a[] = {area, 1}; 
        int b = (int)Math.sqrt(area);
        while(b >= 1){
            if(area % b == 0) {
                a[0] = area/b;
                a[1] = b;
                return a;
            }
            b--;
        }
        return a;
    }
}