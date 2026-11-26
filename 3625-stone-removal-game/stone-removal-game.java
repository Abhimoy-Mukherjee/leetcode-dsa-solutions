class Solution {
    public boolean canAliceWin(int n) {
        int d=10;
        boolean a=true;
        while(n>=d)
        {
            n-=d;
            d--;
            a=!a;
        }
        return !a;
    }
}