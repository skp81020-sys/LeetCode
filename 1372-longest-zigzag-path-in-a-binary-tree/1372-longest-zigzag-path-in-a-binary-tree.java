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
    void  dfs(TreeNode root,int dir,int step){
        if(root==null) return;
        ans=Math.max(ans,step);

        if(dir==0){
            dfs(root.right,1,step+1);
            dfs(root.left,0,1);
        }else{
            dfs(root.left,0,step+1);
            dfs(root.right,1, 1);

        }
    }
    public int longestZigZag(TreeNode root) {
        dfs(root,0,0);
        return ans;
    }
}