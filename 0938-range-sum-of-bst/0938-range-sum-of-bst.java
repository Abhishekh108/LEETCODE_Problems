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
    int ans;
    public int inorder(TreeNode root , int low, int high){
        if(root==null) return 0;
        inorder(root.left, low,high);
        if(root.val>=low && root.val<=high)   ans+=root.val;
        inorder(root.right, low,high);
        return ans;
    }
    public int rangeSumBST(TreeNode root, int low, int high) {
        return inorder(root,low ,high);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna