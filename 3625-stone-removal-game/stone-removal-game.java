class Solution {
    public boolean canAliceWin(int n) {
        int stone=10;
        boolean ans=true;
        while(n>=stone)
        {
            n-=stone;
            stone--;
            ans=!ans;
        }
        return !ans;
    }
}