/* Structure of Tree Node
class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}*/

class Solution {
    public ArrayList<Integer> preOrder(Node root) {
        //  code here
        ArrayList<Integer> arr = new ArrayList<>();
        solve(root,arr);
        return arr;
    }
    public void solve(Node root, ArrayList<Integer> list) {
        //  code here
        if(root==null) return;
        list.add(root.data);
        solve(root.left, list);
        solve(root.right, list);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna