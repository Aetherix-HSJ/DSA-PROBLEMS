class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0; i<n; i++){
            List<Integer> list = new ArrayList<>();
            adj.add(list);
        }
        for(int i=0; i<edges.length; i++){
            int a = edges[i][0] ; int b = edges[i][1];
            adj.get(a).add(b);
            adj.get(b).add(a);
        }
       Queue<Integer> q = new LinkedList<>();
       boolean[] visited = new boolean[n];
       List<Integer> ans = new ArrayList<>();
       q.add(source);
       visited[source] = true;
       while(q.size()>0){
        int front = q.remove();
        ans.add(front);
        for(int i=0; i<adj.get(front).size(); i++){
            if(!visited[adj.get(front).get(i)]){
                visited[adj.get(front).get(i)] = true;
                q.add(adj.get(front).get(i));
            }
        }
       }
       if(!visited[destination]) return false;
       return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna