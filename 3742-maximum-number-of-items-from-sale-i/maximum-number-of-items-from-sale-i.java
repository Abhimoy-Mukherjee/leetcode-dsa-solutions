class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n=items.length;
        int[] dp=new int[budget+1];
        for(int i=0;i<n;i++){
            int p=items[i][1];
            int gain=0;
            for(int j=0;j<n;j++){
                if (items[j][0]%items[i][0]==0)
                    gain++;
            }
            for(int c=budget;c>=p;c--){
                dp[c]=Math.max(dp[c],dp[c-p]+gain);
            }
            for(int c=p;c<=budget;c++) {
                dp[c]=Math.max(dp[c],dp[c-p]+1);
            }
        }

        return dp[budget];
    }
}
