class Solution {
    boolean isSafe(int r,int c,char[][] board){
        for(int i = 0;i<=r;i++){
            if(board[i][c] == 'Q')return false;
        }
        for(int i = 0;i<=c;i++){
            if(board[r][i] == 'Q')return false;
        }
        int i = r - 1;
        int j = c - 1;
        while (i >= 0 && j >= 0) {
            if (board[i][j] == 'Q') {
                return false;
            }
            i--;
            j--;
        }
        i = r - 1;
        j = c + 1;
        while (i >= 0 && j < board.length) {
            if (board[i][j] == 'Q') {
                return false;
            }
            i--;
            j++;
        }
        return true;

    }
    void recursion(int n,char[][] board, List<List<String>> ans,int j){
        if(n == 0){
            List<String> list = new ArrayList<>();
            for(int i = 0;i<board.length;i++){
                String temp = "";
                for(int k = 0;k<board.length;k++){
                    temp += board[i][k];
                }
                list.add(temp);  
            }
            ans.add(new ArrayList<>(list));
        }

        for(int i = 0;i< board.length;i++){
            if(isSafe(j,i,board)){
                board[j][i] = 'Q';
                recursion(n - 1,board,ans,j + 1);
                board[j][i] = '.';
            }
        }
    }
    public List<List<String>> solveNQueens(int n) {
        char board[][] = new char[n][n];
        for(int i = 0;i<n;i++){
            for(int j = 0;j<n;j++){
                board[i][j] = '.';
            }
        }
        List<List<String>> ans = new ArrayList<>();
        recursion(n,board,ans,0);
        return ans;
    }
}