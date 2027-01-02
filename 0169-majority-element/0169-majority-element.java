class Solution {
    public int majorityElement(int[] nums) {
        int can=0,co=0;
        for(int n:nums)
        {
            if(co==0)
            {
                can=n;
                co=1;
            }
            else if(n==can)
                co+=1;
            else
                co-=1;
        }
        return can;
    }
}