class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        Queue<Integer> q = new LinkedList<>();
        boolean[] visited = new boolean[rooms.size()];
        List<Integer> ans = new ArrayList<>();
        // HashSet<Integer> set = new HashSet<>(); 
        q.add(0);
        visited[0] = true;
        while(q.size()>0){
            int a = q.remove();
            ans.add(a);
            for(int i=0; i<rooms.get(a).size(); i++){
                if(!visited[rooms.get(a).get(i)]){
                    visited[rooms.get(a).get(i)] = true;
                    q.add(rooms.get(a).get(i));
                }
            }
        }
        for(int i=0; i<rooms.size(); i++){
            if(!visited[i]) return false;
        }
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna