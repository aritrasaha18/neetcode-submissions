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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        int preIndex = 0;
        return dfs(preorder,inorder,0,inorder.length-1,preIndex);
    }
    public TreeNode dfs(int[] preorder, int[] inorder, int left, int right,int preIndex){
        if(left>right) return null;
        TreeNode root = new TreeNode(preorder[preIndex]);
        preIndex++;
        int index = search(inorder,left,right,root.val);
        root.left = dfs(preorder,inorder,left,index-1,preIndex);
        root.right = dfs(preorder,inorder,index+1,right,preIndex + (index - left));
        return root;
    }
    public int search(int[] inorder,int left,int right,int root){
        for(int i = left;i<=right;i++){
            if(inorder[i]==root) return i;
        }
        return -1;
    }
}
