class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean[] visited = new boolean[n+1];
        int count =0;
        for(int i=0; i<n; i++){
          if(!visited[i]){
            bfs(isConnected, i, visited);
            count++;
          } 
        }
        return count;
    }
    public ArrayList<Integer> bfs(int[][] adj, int x, boolean[] visited) {
        Queue<Integer> q = new LinkedList<>();
        ArrayList<Integer> ans = new ArrayList<>();
        // boolean[] visited = new boolean[adj.length];
        q.add(x);
        visited[x] = true;
        while(q.size()>0){
            int a = q.remove();
            ans.add(a);
            for(int i=0; i<adj.length; i++){
                if(adj[a][i]==1 && !visited[i]){
                    q.add(i);
                    visited[i] = true;
                }
            }
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna