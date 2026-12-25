// LeetCode #1373 - Maximum Sum BST in Binary Tree
// https://leetcode.com/problems/maximum-sum-bst-in-binary-tree/

class Solution {
    private int maxSum;

    public int maxSumBST(TreeNode root) {
        maxSum = 0;
        dfs(root);
        return maxSum;
    }

    // returns {isBST (1 or 0), min, max, sum}
    private int[] dfs(TreeNode node) {
        if (node == null) {
            return new int[]{1, Integer.MAX_VALUE, Integer.MIN_VALUE, 0};
        }

        int[] left = dfs(node.left);
        int[] right = dfs(node.right);

        if (left[0] == 1 && right[0] == 1
                && left[2] < node.val && node.val < right[1]) {
            int sum = left[3] + right[3] + node.val;
            maxSum = Math.max(maxSum, sum);

            return new int[]{
                1,
                Math.min(left[1], node.val),
                Math.max(right[2], node.val),
                sum
            };
        }

        return new int[]{0, 0, 0, 0};
    }
}