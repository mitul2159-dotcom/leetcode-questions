class Solution {
    static void solve(char[] s,int i,int j)
    {
        if(i>=s.length/2)
        {
            return;
        }
        char temp=s[i];
        s[i]=s[j];
        s[j]=temp;
        solve(s,i+1,j-1);
    }
    public void reverseString(char[] s) {
        int i=0;
        int j=s.length-1;
        solve(s,i,j);
    }
}