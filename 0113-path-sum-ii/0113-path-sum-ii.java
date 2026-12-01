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

    List<List<Integer>> result = new ArrayList<>();
    List<Integer> path = new ArrayList<>();

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {

        dfs(root, targetSum);

        return result;
    }

    private void dfs(TreeNode root, int remaining) {

        if (root == null) {
            return;
        }

        // Add current node
        path.add(root.val);

        remaining -= root.val;

        // Check leaf node
        if (root.left == null && root.right == null) {

            if (remaining == 0) {
                result.add(new ArrayList<>(path));
            }

        } else {

            dfs(root.left, remaining);
            dfs(root.right, remaining);
        }

        // Backtracking
        path.remove(path.size() - 1);
    }
}
