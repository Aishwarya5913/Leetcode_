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
    public int kthSmallest(TreeNode root, int k) {
        List<Integer> out = new ArrayList<>();
        smallest(root, out);
        Collections.sort(out);
        return out.get(k-1);

    }
    private void smallest(TreeNode root, List out)
    {
        if(root!=null)
        {
            out.add(root.val);
            smallest(root.left,out);
            smallest(root.right,out);
        }
    }
}