class Solution {
    ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
        // code here
        boolean[] visited = new boolean[adj.size()];
        ArrayList<Integer> ans = new ArrayList<>();
        for(int front=0; front<adj.size(); front++){
            if(!visited[front]) dfs(front,adj,visited,ans);
        }
        Collections.reverse(ans);
        return ans;
    }
    public void dfs(int front,ArrayList<ArrayList<Integer>>adj, boolean[] visited, ArrayList<Integer> ans){
        visited[front] = true;
        //
        for(int i=0; i<adj.get(front).size(); i++){
            if(!visited[adj.get(front).get(i)]){
                dfs(adj.get(front).get(i),adj,visited,ans);
            }
        }
        ans.add(front);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna