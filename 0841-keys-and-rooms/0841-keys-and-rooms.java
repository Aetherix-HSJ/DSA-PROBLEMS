class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        Queue<Integer> q = new LinkedList<>();
        boolean[] visited = new boolean[rooms.size()];
        q.add(0);
        visited[0] = true;
        while(q.size()>0){
            int front = q.remove();
            //
            for(int i=0; i<rooms.get(front).size(); i++){
                if(!visited[rooms.get(front).get(i)]){
                    visited[rooms.get(front).get(i)] = true;
                    q.add(rooms.get(front).get(i));
                }
            }
        }
        for(int i=0; i<visited.length; i++){
            if(!visited[i]) return false;
        }
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna