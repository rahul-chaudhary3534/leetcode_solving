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

    int postIndex;
    HashMap<Integer, Integer> map = new HashMap<>();

    public TreeNode buildTree(int[] inorder, int[] postorder) {

        postIndex = postorder.length - 1;

        // Store inorder indices
        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }

        return construct(postorder, 0, inorder.length - 1);
    }

    private TreeNode construct(int[] postorder, int left, int right) {

        if (left > right) {
            return null;
        }

        // Current root
        int val = postorder[postIndex--];

        TreeNode root = new TreeNode(val);

        // Find root in inorder
        int mid = map.get(val);

        // Build right subtree first
        root.right = construct(postorder, mid + 1, right);

        // Build left subtree
        root.left = construct(postorder, left, mid - 1);

        return root;
    }
}
