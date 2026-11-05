class Solution {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        int res=0;
        for(int i :arr1)
        {
            boolean diff=false;
            for(int j:arr2)
            {
                if(Math.abs(i-j)<=d)
                    diff=true;
            }
            if(!diff)
                res++;
        }
        return res;
    }
}