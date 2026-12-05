// LeetCode #222 - Count Complete Tree Nodes
// https://leetcode.com/problems/count-complete-tree-nodes/

class Solution {
    public int countNodes(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int leftHeight = 0;
        TreeNode node = root;
        while (node != null) {
            leftHeight++;
            node = node.left;
        }

        int rightHeight = 0;
        node = root;
        while (node != null) {
            rightHeight++;
            node = node.right;
        }

        if (leftHeight == rightHeight) {
            return (1 << leftHeight) - 1;
        }

        return 1 + countNodes(root.left) + countNodes(root.right);
    }
}
