class Solution {
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        // Code here
        class pair{
            int row;
            int col;
            pair(int first, int second){
                this.row = first;
                this.col = second;
            }
        }
        Queue<pair> q = new LinkedList<>();
        boolean[] visited = new boolean[adj.size()];
        for(int j=0; j<adj.size(); j++){
        if(visited[j]) continue;
        q.add(new pair(j,-1));
        visited[j] = true;
        while(q.size()>0){
            pair front = q.remove();
            int a = front.row;
            int b = front.col;
            //
            for(int i=0; i<adj.get(a).size(); i++){
                if(visited[adj.get(a).get(i)]==true && adj.get(a).get(i)!=b ) return true;
                if(!visited[adj.get(a).get(i)]){
                    visited[adj.get(a).get(i)]= true;
                    q.add(new pair(adj.get(a).get(i),a));
                }
            }
        }
        }
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna