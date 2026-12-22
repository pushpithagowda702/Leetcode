/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public boolean isSymmetric(TreeNode root) {
        Stack<TreeNode> stk = new Stack<>();
        stk.push(root.left);
        stk.push(root.right);
        while(!stk.isEmpty()) {
            TreeNode right = stk.pop();
            TreeNode left = stk.pop();
            if((right == null && left != null) || (left == null && right != null)) return false;
            if(left != null && right != null) {
                if(right.val != left.val) return false;
                stk.push(left.left);
                stk.push(right.right);
                stk.push(left.right);
                stk.push(right.left);
            }
        }
        return true;
    }
}