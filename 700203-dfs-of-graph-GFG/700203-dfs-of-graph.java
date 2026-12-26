class Solution {
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
        boolean[] visited = new boolean[adj.size()];
        ArrayList<Integer> ans = new ArrayList<>();
        solve(0,adj,visited, ans);
        return ans;
    }
    public void solve(int a,ArrayList<ArrayList<Integer>> adj, boolean[] visited, ArrayList<Integer> ans){
        visited[a] = true;
        ans.add(a);
        for(int i = 0; i<adj.get(a).size(); i++){
            int neighbour = adj.get(a).get(i);
            if(!visited[neighbour]) solve(neighbour,adj,visited, ans);
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna