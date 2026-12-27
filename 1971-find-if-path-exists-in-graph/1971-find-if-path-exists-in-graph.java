class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        Queue<Integer> q = new LinkedList<>();
        boolean[] visited = new boolean[n];
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0; i<n; i++){
            List<Integer> list = new ArrayList<>();
            adj.add(list);
        }
        for(int i=0; i<edges.length; i++){
            int a = edges[i][0], b = edges[i][1];
            adj.get(a).add(b);
            adj.get(b).add(a);
        }
        dfs(adj,source,destination,visited);
        if(visited[destination]==false) return false;
        return true;
    }
    public void dfs(List<List<Integer>> adj, int source, int destination, boolean[] visited){
        visited[source] = true;
        //
        for(int i=0; i<adj.get(source).size(); i++){
            if(!visited[adj.get(source).get(i)]) dfs(adj,adj.get(source).get(i),destination,visited);
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna