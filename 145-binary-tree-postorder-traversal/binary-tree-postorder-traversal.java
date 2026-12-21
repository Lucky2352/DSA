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
    static List<Integer> traverse(TreeNode root, List<Integer> list){
        if(root == null)return list;
        traverse(root.left,list);
        traverse(root.right,list);
        list.add(root.val);
        return list;
    }
    public List<Integer> postorderTraversal(TreeNode root) {
        // List<Integer> list = new ArrayList<>();
        // if(root == null)return list;
        // Stack<TreeNode> st = new Stack<>();
        // st.push(root);
        // while(!st.isEmpty()){
        //     list.add(st.peek().val);
        //     TreeNode cur = st.pop();
        //     if(cur.left != null)st.push(cur.left);
        //     if(cur.right != null)st.push(cur.right);
        // }
        // Collections.reverse(list);
        // return list;
        List<Integer> list = new ArrayList<>();
        return traverse(root,list);
    }
}