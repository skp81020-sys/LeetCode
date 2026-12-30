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
    void leaf(TreeNode root,List<Integer> li){
        if(root==null) return;
        if(root.left==null && root.right==null){
            li.add(root.val);
            return;
        }
        leaf(root.left,li);
        leaf(root.right,li);
    }
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        ArrayList<Integer> list1=new ArrayList<>();
        ArrayList<Integer> list2=new ArrayList<>();

        leaf(root1,list1);
        leaf(root2,list2);

        return list1.equals(list2);

    }
}