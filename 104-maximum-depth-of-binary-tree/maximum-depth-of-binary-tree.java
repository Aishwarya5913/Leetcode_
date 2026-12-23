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
    int answer = 0;
    public int maxDepth(TreeNode root) {
        answer = max(root,0);
        return answer;
        
    }
    private int max(TreeNode root, int depth){
        if(root==null)
            return 0;
        if(root.left==null&&root.right==null){
            answer = Math.max(answer,depth);
        }
        max(root.left,depth+1);
        max(root.right,depth+1);
        return answer+1;
        
    }
}