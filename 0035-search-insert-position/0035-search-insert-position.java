class Solution {
    public int searchInsert(int[] nums, int target) {
        int n=nums.length,i,k=0;
        for(i=0;i<n;i++)
        {
            if(nums[i]>=target)
            {
                k=i;
                break;
            }
        }
        if(nums[n-1]<target)
        k=n;
        return k;
    }
}