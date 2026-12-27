class Solution {
    public int findCircleNum(int[][] adj) {
        int n = adj.length;
        int count = 0;
        boolean[] visited = new boolean[n+1];
        for(int i=0; i<n; i++){
            if(!visited[i]){
                dfs(adj,i,visited);
                count++;
            }
        }
        return count;
    }
    public void dfs(int[][] adj, int a, boolean[] visited){
        visited[a] = true;
        //
        for(int i=0; i<adj[a].length; i++){
            if(adj[a][i]==1 && !visited[i]){
                dfs(adj,i,visited);
            }
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna