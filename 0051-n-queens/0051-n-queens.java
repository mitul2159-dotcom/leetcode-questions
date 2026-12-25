class Solution {
    static boolean safe(int i,int col,int n, char[][] board)
    {
        int row=i;
        int c=col;
        while(c>=0)
        {
            if(board[row][c]=='Q')
            {
                return false;
            }
            c--;
        }
       row=i;
       c=col;
       while(row>=0 && c>=0)
       {
        if(board[row][c]=='Q')
        {
            return false;
        }
        row--;
        c--;
       }
       row=i;
       c=col;
       while(row<n && c>=0)
       {
        if(board[row][c]=='Q')
        {
            return false;
        }
        row++;
        c--;
       }
       return true;
    }
    static void solve(char[][] board,int n,int col,List<List<String>> ans)
    {
        if(col>=n)
        {
            List<String> temp =new ArrayList<>();
            for(int i=0;i<n;i++)
            {
                temp.add(new String(board[i]));
            }
            ans.add(temp);
            return;   
        }
        for(int i=0;i<n;i++)
        {
            if(safe(i,col,n,board))
            {
                board[i][col]='Q';
                solve(board,n,col+1,ans);
                board[i][col]='.'; 
            }
        }
    }
    public List<List<String>> solveNQueens(int n) {
        char[][] board=new char[n][n];
        for(int i=0;i<n;i++)
        {
            Arrays.fill(board[i],'.');
        }
        List<List<String>> ans=new ArrayList<>();
        int col=0;
        solve(board,n,col,ans);
        return ans;
    }
}