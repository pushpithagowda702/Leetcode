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
    public TreeNode sortedArrayToBST(int[] nums) {
        return populateBST(nums, 0, nums.length);
    }

    private TreeNode populateBST(int[] nums, int start, int end) {
        if(start >= end) return null;
        int mid = start + (end-start)/2;
        TreeNode curr = new TreeNode(nums[mid]);
        curr.left = populateBST(nums, start, mid);
        curr.right = populateBST(nums, mid+1, end);
        return curr;
    }
}