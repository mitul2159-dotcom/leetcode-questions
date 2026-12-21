class Solution {
    static void solve(int[] nums,int i, List<Integer> output, List<List<Integer>> ans)
    {
        if(i>=nums.length)
        {
            ans.add(new ArrayList<>(output));
            return;
        }
        int current=nums[i];
        output.add(current);
        solve(nums,i+1,output,ans);
        output.remove(output.size()-1);
        solve(nums,i+1,output,ans);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> output=new ArrayList<>();
        int i=0;
        solve(nums,i,output,ans);
        return ans;
    }
}