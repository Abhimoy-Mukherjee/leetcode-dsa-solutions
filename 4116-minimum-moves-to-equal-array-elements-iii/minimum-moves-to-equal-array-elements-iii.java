class Solution {
    public int minMoves(int[] nums) {
        int res=0;
        int target=nums[0];
        for(int i:nums)
            target=Math.max(target,i);
        for(int i:nums)
            res+=(target-i);
        return res;
    }
}