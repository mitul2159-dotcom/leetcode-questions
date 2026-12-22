class Solution {
    static void solve(int[] candidates,int target,int i,List<List<Integer>> ans,List<Integer> output)
    {
        if(target==0)
        {
            ans.add(new ArrayList<>(output));
            return;
        }
        if(i>=candidates.length)
        {
            return;
        }
        if(target<0)
        {
            return;
        }
        int curr=candidates[i];
        output.add(curr);
        solve(candidates,target-candidates[i],i,ans,output);
        output.remove(output.size()-1);
        solve(candidates,target,i+1,ans,output);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> output=new ArrayList<>();
        int i=0;
        solve(candidates,target,i,ans,output);
        return ans;
    }
}