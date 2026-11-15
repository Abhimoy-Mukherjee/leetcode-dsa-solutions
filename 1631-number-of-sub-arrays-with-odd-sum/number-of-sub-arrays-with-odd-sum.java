class Solution {
    public int numOfSubarrays(int[] arr) {
        int odd=0;
        int even=1;
        int count=0;
        int sum=0;
        int m=(int)Math.pow(10,9)+7;
        for(int i:arr)
        {
            sum+=i;
            if(sum%2==0)
            {
                count=(count+odd)%m;
                even++;
            }
            else{
                count=(count+even)%m;
                odd++;
            }
        }
        return count;
    }
}