## Day 96: Trees - Construct Binary Tree from Preorder and Postorder Traversal

**Problem:** LeetCode #889 - Construct Binary Tree from Preorder and Postorder Traversal

**Approach - Recursion with a Postorder Index Map:** O(n) time, O(n) space
- The next unused preorder value is the root of the current range
- If the range has one node, return it
- The next preorder value is the left child's root; its postorder index marks the end of the left subtree
- Left range = [left, leftRootIdx], right range = [leftRootIdx + 1, right - 1]
- Build left before right, because preorder is node, left, right

**Key learning:** Unlike preorder + inorder (Day 90), preorder + postorder does not give a unique tree when a node has one child. Any valid tree is accepted. The code picks the left child in that case.

**Related:** #105 (Day 90), #106, Serialize and Deserialize Binary Tree (#297).

**Why this matters:** Common follow-up to #105 at Amazon, Google, Microsoft; tests understanding of what each traversal tells you.

**Time spent:** ~30 min