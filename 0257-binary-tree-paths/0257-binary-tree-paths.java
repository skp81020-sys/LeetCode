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
    void Path(TreeNode root,List<String> ans,  StringBuilder sb){
        if(root==null){
           return;
        }
        int len = sb.length();
        sb.append(root.val);
        if(root.left==null && root.right==null){
            String result = sb.toString();
            ans.add(result);
        }else{
            sb.append("->");
            Path(root.left,ans,sb);
         Path(root.right,ans,sb);
        } 
        sb.setLength(len);

    }
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> s=new ArrayList<>();
        if(root==null) return s;
        Path(root,s,new StringBuilder("") );
        return s;
    }
}