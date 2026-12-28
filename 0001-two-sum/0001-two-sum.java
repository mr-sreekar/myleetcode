class Solution {
    public int[] twoSum(int[] nums, int target) {
        int b[]=new int[2];
        int n=nums.length,i,j;
        for(i=0;i<n;i++)
        {
            for(j=i+1;j<n;j++)
            {
                if(j==i)
                {
                continue;
                }
                else
                {
                    if(nums[i]+nums[j]==target)
                    {
                    b[0]=i;
                    b[1]=j;
                    break;
                    }
                }
            }
        }
        return b;
    }
}