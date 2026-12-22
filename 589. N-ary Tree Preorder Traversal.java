class Solution {
    public List<Integer> preorder(Node root) {
        if(root == null) return new ArrayList<>();
        Stack<Node> stk = new Stack<>();
        List<Integer> list = new ArrayList<>();
        Node temp = root;
        stk.push(temp);
        while(!stk.isEmpty()) {
            Node curr = stk.pop();
            if(curr.children != null) {
                for(int i=curr.children.size()-1; i>=0; i--) {
                    stk.push(curr.children.get(i));
                }
            }
            list.add(curr.val);
        }
        return list;
    }
}