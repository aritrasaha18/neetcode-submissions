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
    public int goodNodes(TreeNode root) {
        int res = 0;
        Queue<Pair<TreeNode,Integer>> queue = new LinkedList();
        queue.add(new Pair<TreeNode,Integer>(root,Integer.MIN_VALUE));
        while(!queue.isEmpty()){
            Pair<TreeNode,Integer> pair = queue.poll();
            TreeNode node = pair.node;
            int maxVal = pair.maxVal;
            if(node.val>=maxVal){
                res++;
            }
            if(node.left!=null){
                queue.offer(new Pair<TreeNode,Integer>(node.left,Math.max(node.val,maxVal)));
            }
            if(node.right!=null){
                queue.offer(new Pair<TreeNode,Integer>(node.right,Math.max(node.val,maxVal)));
            }
        }
        return res;
    }
    public class Pair<K,V>{
        K node;
        V maxVal;
        public Pair(K node,V maxVal){
            this.node = node;
            this.maxVal = maxVal;
        }
    }
}
