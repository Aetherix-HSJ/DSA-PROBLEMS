class Solution {
  public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
    // code here
    Queue<Integer> queue = new LinkedList<>();
    boolean visited[] = new boolean[adj.size()];
    ArrayList<Integer> ans = new ArrayList<>();
    queue.add(0);
    visited[0] = true;
    while (queue.size() > 0) {
      int a = queue.remove();
      ans.add(a);
      ArrayList<Integer> arr = adj.get(a);
      for (int i = 0; i < arr.size(); i++) {
        int n = arr.get(i);  
        if (visited[n] == false){
          visited[n] = true;   
          queue.add(arr.get(i));
        }
      }
    }
    return ans;
  }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna