class Solution {
    static void solve(int[] arr,int n,int k,int i,List<List<Integer>> ans,List<Integer> output,int count)
    {
        if(count>k)
        {
            return;
        }
        if(count==k &&  n==0)
        {
            ans.add(new ArrayList<>(output));
            return;
        }
        if(n<0)
        {
            return;
        }
        if(i>=arr.length)
        {
            return;
        }
        int curr=arr[i];
        output.add(curr);
        solve(arr,n-arr[i],k,i+1,ans,output,count+1);
        output.remove(output.size()-1);
        while(i+1<arr.length && arr[i]==arr[i+1])
        {
            i++;
        }
        solve(arr,n,k,i+1,ans,output,count);
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> output=new ArrayList<>();
        int i=0;
        int[] arr={1,2,3,4,5,6,7,8,9};
        int count=0;
        solve(arr,n,k,i,ans,output,count);
        return ans;
    }
}