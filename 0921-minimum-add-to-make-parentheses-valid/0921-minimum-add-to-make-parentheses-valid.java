class Solution {
    public int minAddToMakeValid(String s) {
        Deque<Character> st=new ArrayDeque<>();
        int ans=0;
        for(char ch:s.toCharArray())
        {
            if(ch=='(')
            {
                st.push(ch);
            }
            else
            {
                if(st.isEmpty())
                {
                    ans++;
                }
                else
                {
                    st.pop();
                }
            }
        }
        int finalans=ans+st.size();
        return finalans;
    }
}