class Solution {
    // create global resultant array
    List<List<String>> result = new ArrayList<>();

    // process is posible 
    public boolean isPossible(char[][]board, int row,int col,int n){
        // check vertical row
        for(int i=0;i<n;i++){
            if(board[row][i] == 'Q') return false; 
        }

        // check horizontial col
        for(int j=0;j<n;j++){
            if(board[j][col] == 'Q') return false;
        }

        // check left diagonal
        for(int i=row, j=col;i>=0 && j>=0;i--,j--){
            if(board[i][j] == 'Q') return false;
        }

        // check right diagonal
        for(int i = row,j=col; i>=0 && j<n;i--,j++){
            if(board[i][j] == 'Q') return false;
        }

        return true;
    }

    public void nQueens(char[][]board,int row,int n){
        // base condition
        if(row == n){
            List<String> ls = new ArrayList<>();
            for(int i=0;i<n;i++){
                ls.add(new String(board[i]));
            }
            result.add(ls);
            return;
        }

        // for each row check the listing of n queens
        for(int j=0;j<n;j++){
            if(isPossible(board,row,j,n)){
                board[row][j] = 'Q';
                nQueens(board,row+1,n);
                board[row][j] = '.';
            }

        }
    }


    public List<List<String>> solveNQueens(int n) {
        char[][]board = new char[n][n];

        // fill this board with '.'
        for(int i=0;i<n;i++){
            Arrays.fill(board[i],'.');
        }    

        // process nQuens
        nQueens(board,0,n);

        return result;
    }
}