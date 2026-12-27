class Solution {
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n= grid[0].length;
        boolean[][] visited = new boolean[m][n];
        int count = 0;
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j]=='1' && !visited[i][j]){
                   dfs(i,j,m,n,grid,visited);
                   count++;
                } 
            }
        }
        return count;
    }
    public void dfs(int i, int j,int m, int n ,char[][] grid, boolean[][]visited){
            visited[i][j] = true;
            //
            if((i-1)>=0 && grid[i-1][j]=='1' && !visited[i-1][j]){
                dfs(i-1,j,m,n,grid,visited);
            }
            if((i+1)<m && grid[i+1][j]=='1'&&!visited[i+1][j]){
                dfs(i+1,j,m,n,grid,visited);
            }
            if((j-1)>=0 && grid[i][j-1]=='1' && !visited[i][j-1]){
                dfs(i,j-1,m,n,grid,visited);
            }
            if((j+1)<n && grid[i][j+1]=='1' && !visited[i][j+1]){
                dfs(i,j+1,m,n,grid,visited);
            }
        }
    }

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna