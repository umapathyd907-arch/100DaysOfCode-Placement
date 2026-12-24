// LeetCode #437 - Path Sum III
// https://leetcode.com/problems/path-sum-iii/

import java.util.*;

class Solution {
    public int pathSum(TreeNode root, int targetSum) {
        Map<Long, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0L, 1);
        return dfs(root, 0L, targetSum, prefixCount);
    }

    private int dfs(TreeNode node, long currSum, int target, Map<Long, Integer> prefixCount) {
        if (node == null) {
            return 0;
        }

        currSum += node.val;

        int count = prefixCount.getOrDefault(currSum - target, 0);

        prefixCount.merge(currSum, 1, Integer::sum);

        count += dfs(node.left, currSum, target, prefixCount);
        count += dfs(node.right, currSum, target, prefixCount);

        prefixCount.merge(currSum, -1, Integer::sum);

        return count;
    }
}
