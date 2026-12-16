class Solution {
    // check if we can place the digit in that place
    public boolean isPossible(char [][] board, int row, int col, char dig){

        // chech horizontal
        for(int j=0;j<9;j++){
            if(board[row][j] == dig) return false;
        }

        //check vertical
        for(int i=0;i<9;i++){
            if(board[i][col] == dig) return false;
        }

        // check grid
        int sRow = (row/3) * 3;
        int sCol = (col/3) * 3;
        for(int i=sRow ; i <= sRow+2 ; i++){
            for(int j = sCol ; j<=sCol+2; j++){
                if(board[i][j] == dig) return false;
            }
        }

        return true;
    }

    // process each row and column
    public boolean ss(char[][]board, int row,int col){
        if(row == 9) return true;

        // check if the row and cols is valid
        int nextRow = row; int nextCol = col+1;
        if(nextCol == 9){
            nextRow = row+1;
            nextCol = 0;
        }

        // if value already exist
        if(board[row][col] != '.'){
            return ss(board,nextRow,nextCol);
            
        }

        // for every digit check if it can be placed in the row/col
        for( char dig = '1';dig <= '9';dig++){
            if(isPossible(board,row,col,dig)){
                board[row][col] = dig;
                if(ss(board,nextRow,nextCol)){
                    return true;
                }
                board[row][col] = '.';
            }
        }
        return false;
    }
    public void solveSudoku(char[][] board) {
        int row = 0;
        int col = 0;
        ss(board,row,col);
        
    }
}