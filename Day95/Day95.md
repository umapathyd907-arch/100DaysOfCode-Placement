## Day 95: Trees - Count Complete Tree Nodes

**Problem:** LeetCode #222 - Count Complete Tree Nodes

**Approach - Perfect Subtree Shortcut:** O(log^2 n) time, O(log n) space
- Measure the leftmost height and rightmost height of the current node (in nodes)
- If they are equal, the subtree is perfect: return (1 << height) - 1
- Otherwise return 1 + count(left) + count(right)
- In a complete tree, one child subtree is always perfect, so only one side keeps recursing

**Slower alternative:** Count every node: O(n). Correct but ignores the complete property.

**Key learning:** Use the structure the problem gives you. A perfect tree has 2^h - 1 nodes, and equal left and right edge heights prove a subtree is perfect (only in a complete tree).

**Related:** Maximum Depth (#104), Balanced Binary Tree (#110), Count Good Nodes (#1448).

**Why this matters:** Common Medium at Amazon, Google, Microsoft; tests whether you can beat the obvious O(n) solution.

**Time spent:** ~25 min