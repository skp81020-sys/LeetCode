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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans=new ArrayList<>();
         if(root==null) return ans;
        Queue<TreeNode> q=new LinkedList<>();

        q.offer(root);

        while(!q.isEmpty()){
            int size=q.size();
            List<Integer> a=new ArrayList<>();
            while(size > 0 ){
                TreeNode p=q.poll();
                a.add(p.val);
                if(p.left!=null) q.offer(p.left);
                if(p.right!=null) q.offer(p.right);
                size--;
            }
            ans.add(a);
        }

        return ans;
    }
    public List<Integer> rightSideView(TreeNode root) {
        List<List<Integer>> ans =levelOrder(root);
        List<Integer> a=new ArrayList<>();
        for(int i=0;i<ans.size();i++){
            int x=ans.get(i).size();
            a.add(ans.get(i).get(x-1));
        }

        return a;
    }
}