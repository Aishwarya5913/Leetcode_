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
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> out = new ArrayList<>();
        if(root==null){
            return out;
        }
        traversal(root,out);
        return out;
    }
    private void traversal(TreeNode root, List<Integer> out){
        if(root!=null){
            traversal(root.left,out);
            traversal(root.right,out);
            out.add(root.val);
        }
    }
}