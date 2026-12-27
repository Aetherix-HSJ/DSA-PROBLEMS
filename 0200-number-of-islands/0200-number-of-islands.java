class Solution {
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n= grid[0].length;
        boolean[][] visited = new boolean[m][n];
        int count = 0;
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j]=='1' && !visited[i][j]){
                   bfs(i,j,m,n,grid,visited);
                   count++;
                } 
            }
        }
        return count;
    }
    public void bfs(int i, int j,int m, int n ,char[][] grid, boolean[][]visited){
        class pair{
            int row;
            int col;
            pair(int first, int second){
                this.row = first;
                this.col = second;
            }
        }
        Queue<pair> q = new LinkedList<>();
        q.add(new pair(i,j));
        visited[i][j] = true;
        while(q.size()>0){
            pair front = q.remove();
            //
            int a = front.row;
            int b = front.col;
            if((a-1)>=0 && grid[a-1][b]=='1' && !visited[a-1][b]){
                visited[a-1][b] = true;
                q.add(new pair(a-1,b));
            }
            if((a+1)<m && grid[a+1][b]=='1'&&!visited[a+1][b]){
                visited[a+1][b] = true;
                q.add(new pair(a+1,b));
            }
            if((b-1)>=0 && grid[a][b-1]=='1' && !visited[a][b-1]){
                visited[a][b-1] = true;
                q.add(new pair(a,b-1));
            }
            if((b+1)<n && grid[a][b+1]=='1' && !visited[a][b+1]){
                visited[a][b+1]= true;
                q.add(new pair(a,b+1));
            }
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna