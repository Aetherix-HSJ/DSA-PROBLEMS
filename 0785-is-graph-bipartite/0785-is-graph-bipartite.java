class Solution {
    public boolean isBipartite(int[][] graph) {
        Queue<Integer> q = new LinkedList<>();
        int[] visited = new int[graph.length];
        for(int i=0; i<graph.length; i++) visited[i] = -1;
        for(int j=0; j<graph.length; j++){
            if(visited[j]==-1) {
               if (!bfs(j,graph,visited,q)) return false;
            }
        }
        return true;
    }
    public boolean bfs(int a, int[][]graph, int[]visited, Queue<Integer> q){
        q.add(a);
        for(int i=0; i<graph.length; i++){
            visited[i] = -1;
        }
        visited[a] = 0;
        while (q.size() > 0) {
            int front = q.remove();
            //
            for (int i = 0; i < graph[front].length; i++) {
                if (visited[graph[front][i]]==-1) {
                    if(visited[front]==0) visited[graph[front][i]]=1;
                    if(visited[front]==1) visited[graph[front][i]]=0;
                    q.add(graph[front][i]);
                }
                if(visited[graph[front][i]]==visited[front]) return false;
            }
        }
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna