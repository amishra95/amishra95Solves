// SOlved using DFS
class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int count = 2;
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(grid[i][j] == 2){
                    dfs(grid, i, j,2);
                }
                
            }
        }
    for(int i = 0; i < n; i++){
        for(int j = 0; j < m; j++){
             if (grid[i][j] == 1) return -1;          // never reached
                count = Math.max(count, grid[i][j]);
        }
    }
    
    return count-2;
        
    }

    public void dfs(int[][]grid, int i, int j, int time){
        int n = grid.length;
        int m = grid[0].length;
         if(i < 0 || i >= n || j < 0 || j >= m){
            return;
        }
       if(grid[i][j] == 0){
        return;
       }
       if(grid[i][j] != 1 && grid[i][j] < time){
        return;
       }
       grid[i][j] = time;
    dfs(grid, i, j+1, time+1);
    dfs(grid, i, j-1, time+1);
    dfs(grid, i+1, j, time+1);
    dfs(grid, i-1, j, time+1);


    }
}
