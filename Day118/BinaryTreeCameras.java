// LeetCode #968 - Binary Tree Cameras
// https://leetcode.com/problems/binary-tree-cameras/

class Solution {
    private int cameras;

    public int minCameraCover(TreeNode root) {
        cameras = 0;

        if (dfs(root) == 0) {
            cameras++;
        }

        return cameras;
    }

    // 0 = not covered, 1 = has a camera, 2 = covered without a camera
    private int dfs(TreeNode node) {
        if (node == null) {
            return 2;
        }

        int left = dfs(node.left);
        int right = dfs(node.right);

        if (left == 0 || right == 0) {
            cameras++;
            return 1;
        }

        if (left == 1 || right == 1) {
            return 2;
        }

        return 0;
    }
}