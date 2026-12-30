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
    int ans=0;
    // int m=Integer.MIN_VALUE;

    void dfs(TreeNode root,int m){
        if(root==null) return;

        if(m <= root.val){
            m=root.val;
            ans++;

        }
        dfs(root.left,m);
        dfs(root.right,m);

        // m=Math.max(m,root.val);
    }
    public int goodNodes(TreeNode root) {
         dfs(root,Integer.MIN_VALUE);
         return ans;
    }
}