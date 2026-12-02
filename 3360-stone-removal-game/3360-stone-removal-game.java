class Solution {
    public boolean canAliceWin(int n) {
        int[] a = {10, 19, 27, 34, 40, 45, 49, 52};
        for(int i = 0; i < a.length; i++) {
            if(n/a[i] < 1) {
                return i % 2 != 0;
            }
        }
        return false;
    }
}