class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        boolean[] visited = new boolean[rooms.size()];
        dfs(rooms,0,visited);
        for(int i=0; i<visited.length; i++){
            if(!visited[i]) return false;
        }
        return true;
    }
    public void dfs(List<List<Integer>> rooms,int a, boolean[] visited){
        visited[a] = true;
        //
        for(int i=0; i<rooms.get(a).size(); i++){
            if(!visited[rooms.get(a).get(i)]){
                dfs(rooms,rooms.get(a).get(i),visited);
            }
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna