class Solution {
    public int maxLength(int[] nums) {
        int res=0;
        for(int i=0;i<nums.length;i++)
        {
            long p=1;
            long gcd=nums[i];
            long lcm=nums[i];
            for(int j=i;j<nums.length;j++)
            {
                p*=nums[j];
                gcd=gcd(gcd,nums[j]);
                lcm=(lcm/gcd(lcm,nums[j]))*nums[j];
                if(p==gcd*lcm)
                    res=Math.max(res,j-i+1);
            }
        }
        return res;
    }
    public long gcd(long a, long b){
        while(b!=0)
        {
            long temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
}