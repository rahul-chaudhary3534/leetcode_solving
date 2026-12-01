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

    int preIndex = 0;
    HashMap<Integer, Integer> map = new HashMap<>();

    public TreeNode buildTree(int[] preorder, int[] inorder) {

        // Store inorder indices
        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }

        return construct(preorder, 0, inorder.length - 1);
    }

    private TreeNode construct(int[] preorder, int left, int right) {

        // No elements available
        if (left > right) {
            return null;
        }

        // Current root
        int val = preorder[preIndex++];

        TreeNode root = new TreeNode(val);

        // Find root in inorder
        int mid = map.get(val);

        // Build left subtree
        root.left = construct(preorder, left, mid - 1);

        // Build right subtree
        root.right = construct(preorder, mid + 1, right);

        return root;
    }
}
