class Solution {
    public void duplicateZeros(int[] arr) {
        int left=0;
        int right=arr.length-1;
        while(left<right)
        {
            if(arr[left]==0)
            {
                while(left<right)
                {
                    arr[right]=arr[right-1];
                    right--;
                }
                left++;
            }
            left++;
            right=arr.length-1;
        }
    }
}