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
    int count =0;
    void sum(TreeNode root, int targetSum,long  sum){
        if(root==null) return;
        sum +=root.val;
        if(sum == targetSum){
            count++;
            // return;
        }
        // if(sum > targetSum) return;
        sum(root.left,targetSum,sum);
        sum(root.right,targetSum,sum);

    }
    public int pathSum(TreeNode root, int targetSum) {
        if(root==null) return 0;
        sum(root,targetSum,0L);
        pathSum(root.left,targetSum);
        pathSum(root.right,targetSum);
        return count;
    }   
}