class Solution {
    public int numEquivDominoPairs(int[][] dominoes) {
        int [][]fq=new int[10][10];
        int pairs=0;
        for(int []i:dominoes)
        {
            int a=Math.min(i[0],i[1]);
            int b=Math.max(i[0],i[1]);
            pairs+=fq[a][b];
            fq[a][b]++;
        }
        return pairs;
    }
}