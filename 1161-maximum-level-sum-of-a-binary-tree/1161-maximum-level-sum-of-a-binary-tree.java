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
    public int maxLevelSum(TreeNode root) {
        if(root==null) return -1;
        int ans=Integer.MIN_VALUE;
        int levelmax=0;
        Queue<TreeNode> q=new LinkedList<>();
        q.offer(root);
        int level=0;
        while(!q.isEmpty()){
            int sum=0;
            int size=q.size();
              level++;
            while(size > 0){
                TreeNode p=q.poll();
                sum +=p.val;
                if(p.left!=null) q.offer(p.left);
                if(p.right!=null) q.offer(p.right);
                size--;
            }
            if(ans < sum){
                ans=sum;
                levelmax=level;
            }
        }

        return levelmax;
    }
}