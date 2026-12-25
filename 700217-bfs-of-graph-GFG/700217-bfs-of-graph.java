class Solution {
    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
       Queue<Integer> q = new LinkedList<>();
       boolean [] visited = new boolean[adj.size()];
       ArrayList<Integer> ans = new ArrayList<>();
       q.add(0);
       visited[0] = true;
       while(q.size()>0){
           int a = q.remove();
           ans.add(a);
           for(int i=0; i<adj.get(a).size(); i++){
               if(visited[(adj.get(a)).get(i)]==false){
                   visited[(adj.get(a)).get(i)]=true;
                   q.add((adj.get(a)).get(i));
               }
           }
       }
       return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna