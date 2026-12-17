class Solution {
    public boolean isPossible(int[][] grid, int row, int col, int val, int n){
        if(val == n*n){
            return true;
        }
    
        int newR = 0;
        int newC = 0;
        //check all 8 directions
        // 1. top left
        newR = row-2;
        newC = col-1;
        if( newR >= 0 && newR < n && newC >=0 && newC <n){
            if(grid[newR][newC] == val){
                return isPossible(grid,newR,newC,val+1,n);
            }
        }
        // 2.top right
        newR = row-2;
        newC = col+1;
        if( newR >= 0 && newR < n && newC >=0 && newC <n){
            if(grid[newR][newC] == val){
                return isPossible(grid,newR,newC,val+1,n);
            }
        }

        // 3. bottom left
        newR = row+2;
        newC = col-1;
        if( newR >= 0 && newR < n && newC >=0 && newC <n){
            if(grid[newR][newC] == val){
                return isPossible(grid,newR,newC,val+1,n);
            }
        }
        //4. bottom right
        newR = row+2;
        newC = col+1;
        if( newR >= 0 && newR < n && newC >=0 && newC < n){
            if(grid[newR][newC] == val){
                return isPossible(grid,newR,newC,val+1,n);
            }
        }

        // 5. left top
        newR = row-1;
        newC = col -2;
        if( newR >= 0 && newR < n && newC >=0 && newC <n){
            if(grid[newR][newC] == val){
                return isPossible(grid,newR,newC,val+1,n);
            }
        }

        // 6. left bottom
        newR = row +1;
        newC = col-2;
        if( newR >= 0 && newR < n && newC >=0 && newC <n){
            if(grid[newR][newC] == val){
                return isPossible(grid,newR,newC,val+1,n);
            }
        }

        //7.right top
        newR = row-1;
        newC = col+2;
        if( newR >= 0 && newR < n && newC >=0 && newC <n){
            if(grid[newR][newC] == val){
                return isPossible(grid,newR,newC,val+1,n);
            }
        }

        // 8. right bottom
        newR = row+1;
        newC = col+2;
        if( newR >= 0 && newR < n && newC >=0 && newC <n){
            if(grid[newR][newC] == val){
                return isPossible(grid,newR,newC,val+1,n);
            }
        }

        return false;
    }

    public boolean checkValidGrid(int[][] grid) {
        int n = grid.length;
        if(grid[0][0] != 0) return false;
        // checkgrid
        int row = 0;
        int col = 0;
        int val = 1;
        return isPossible(grid,row,col,val,n);
        
    }
}