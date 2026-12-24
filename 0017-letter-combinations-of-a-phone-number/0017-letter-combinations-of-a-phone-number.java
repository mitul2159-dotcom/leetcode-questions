class Solution {
    static void solve(String digits, List<String> ans,int i,String[] mapping,StringBuilder output)
    {
        if(i>=digits.length())
        {
            ans.add(output.toString());
            return;
        }
        int value=digits.charAt(i)-'0';
        String mapped=mapping[value];
        for(int j=0;j<mapped.length();j++)
        {
            output.append(mapped.charAt(j));
            solve(digits,ans,i+1,mapping,output);
            output.deleteCharAt(output.length()-1);
        }
    }
    public List<String> letterCombinations(String digits) {
        List<String> ans=new ArrayList<>();
        int i=0;
        String[] mapping={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        StringBuilder output=new StringBuilder();
        solve(digits,ans,i,mapping,output);
        return ans;
    }
}