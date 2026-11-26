class Solution {
    public boolean canAliceWin(int n) {
        int t = 10;
        int k = 0;

        while(n >= t){
            n -= t;
            t--;
            k++;
        }

        return k % 2 == 1;
    }
}