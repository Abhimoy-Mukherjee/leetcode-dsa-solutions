class Solution {
    public int[] findErrorNums(int[] nums) {
        int res[]=new int [2];
        HashSet<Integer> set=new HashSet<>();
        int sum=0;
        int n=nums.length;
        for(int i:nums)
        {
            sum+=i;
            if(set.contains(i))
                res[0]=i;
            set.add(i);
        }
        res[1]=(n*(n+1)/2)-sum+res[0];
        return res;
    }
}