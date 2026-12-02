## Day 93: Trees/BFS - All Nodes Distance K in Binary Tree

**Problem:** LeetCode #863 - All Nodes Distance K in Binary Tree

**Approach - Parent Map + BFS:** O(n) time, O(n) space
- Traverse the tree once and record each node's parent in a HashMap
- BFS from the target; neighbors are left, right, and parent
- Use a visited set so the BFS never walks back along the parent link
- Process level by level; after k levels, the nodes left in the queue are the answer

**Alternative:** Recursive DFS that returns the distance to the target and uses k - distance on the other side. O(h) extra space but harder to write.

**Key learning:** A tree plus parent links is an undirected graph. Visited set is essential. Never put null into the queue.

**Related:** Rotting Oranges (#994), Clone Graph (#133), Amount of Time for Binary Tree to Be Infected (#2385).

**Why this matters:** Common Medium at Meta, Amazon, Google, Microsoft.

**Time spent:** ~35 min