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
        solve(candidates,target-candidates[i],i+1,ans,output);
        output.remove(output.size()-1);
        while(i+1<candidates.length && candidates[i]==candidates[i+1])
        {
            i++;
        }
        solve(candidates,target,i+1,ans,output);
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> output=new ArrayList<>();
        int i=0;
        solve(candidates,target,i,ans,output);
        return ans;
    }
}