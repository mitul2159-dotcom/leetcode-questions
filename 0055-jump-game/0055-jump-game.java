class Solution {
    public boolean canJump(int[] nums) {
        int walk=nums[0];
        int currpos=0;
        if(nums.length==1)
        {
            return true;
        }
        for(int i=1;i<nums.length;i++)
        {
            if(currpos!=nums.length-1 && walk>0)
            {
                walk--;
                currpos++;
            }
            if(nums[i]>walk)
            {
                walk=nums[i];
            }
            if(currpos>=nums.length-1 && walk>=0)
            {
                return true;    
            }
        }
        return false;
    }
}