class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> res=new ArrayList<>();
        int cand1=0,cand2=0,co1=0,co2=0;
        for(int num:nums)
        {
            if(num==cand1 && co1>0)
            co1+=1;
            else if(num==cand2 && co2>0)
            co2+=1;
            else if(co1==0)
            {
                cand1=num;
                co1=1;
            }
            else if(co2==0)
            {
                cand2=num;
                co2=1;
            }
            else
            {
                co1--;
                co2--;
            }
        }
        int ac1=0,ac2=0,thres=nums.length/3;
        for(int num:nums)
        {
            if(co1>0 && num==cand1)
            ac1++;
            else if(co2>0 && num==cand2)
            ac2++;
        }
        if(ac1>thres)
        res.add(cand1);
        if(ac2>thres)
        res.add(cand2);
        return res;
    }
}