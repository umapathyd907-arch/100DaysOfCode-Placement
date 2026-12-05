// LeetCode #889 - Construct Binary Tree from Preorder and Postorder Traversal
// https://leetcode.com/problems/construct-binary-tree-from-preorder-and-postorder-traversal/

import java.util.*;

class Solution {
    private Map<Integer, Integer> postIndex;
    private int preIdx;

    public TreeNode constructFromPrePost(int[] preorder, int[] postorder) {
        postIndex = new HashMap<>();
        for (int i = 0; i < postorder.length; i++) {
            postIndex.put(postorder[i], i);
        }
        preIdx = 0;
        return build(preorder, 0, postorder.length - 1);
    }

    private TreeNode build(int[] preorder, int left, int right) {
        if (left > right) {
            return null;
        }

        TreeNode root = new TreeNode(preorder[preIdx++]);

        if (left == right) {
            return root;
        }

        int leftRootIdx = postIndex.get(preorder[preIdx]);

        root.left = build(preorder, left, leftRootIdx);
        root.right = build(preorder, leftRootIdx + 1, right - 1);

        return root;
    }
}