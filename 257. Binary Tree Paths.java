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
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> list = new ArrayList<>();
        binaryTreePaths(root, new StringBuilder(""), list);
        return list;
    }
    private void binaryTreePaths(TreeNode node, StringBuilder sb, List<String> list) {
        int len = sb.length();
        if(node.left == null && node.right == null) {
            sb.append(node.val);
            list.add(sb.toString());
            return;
        }
        sb.append(node.val).append("->");
        int childPathLen = sb.length();
        if(node.left != null) {
            binaryTreePaths(node.left, sb, list);
        }
        if(node.right != null) {
            sb.setLength(childPathLen);
            binaryTreePaths(node.right, sb, list);
        }
        sb.setLength(len);
    }
}