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
        if(root==null)
            return true;

        TreeNode temp1 = root.left;
        TreeNode temp2 = root.right;  
        return help(temp1,temp2);   
    }

    boolean k = true;

    private boolean help(TreeNode temp1, TreeNode temp2){
        
        if(temp1!=null&&temp2!=null){
            if(temp1.val!=temp2.val)
                k=false; 
            help(temp1.left,temp2.right);
            help(temp1.right,temp2.left);
        }
        if((temp1==null&&temp2!=null)||(temp1!=null&&temp2==null))
            k = false;
        return k;
    }
}