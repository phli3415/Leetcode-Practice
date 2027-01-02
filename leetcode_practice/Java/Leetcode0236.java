/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    TreeNode ancestor;
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        ancestor = null;
        bfs(root, p, q);
        return ancestor;
    }

    public boolean bfs(TreeNode root, TreeNode p, TreeNode q){
        if(root == null){
            return false;
        }
        else if(ancestor != null){
            return false;
        }

        boolean t1 = bfs(root.left, p, q);
        boolean t2 = bfs(root.right, p, q);
        if(t1 && t2){
            ancestor = root;
            return false;
        }


        else if((root.val == p.val || root.val == q.val) && (t1 || t2)){
            ancestor = root;
            return false;
        }
        else if(root.val == p.val || root.val == q.val){
            return true;
        }
        return t1||t2;
    }
}