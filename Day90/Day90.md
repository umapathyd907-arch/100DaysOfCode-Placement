## Day 90: Trees - Construct Binary Tree from Preorder and Inorder Traversal

**Problem:** LeetCode #105 - Construct Binary Tree from Preorder and Inorder Traversal

**Approach - Recursion with an Inorder Index Map:** O(n) time, O(n) space
- The next unused preorder value is always the root of the current range
- Its position in inorder splits the range into left and right subtrees
- A HashMap (value to inorder index) makes that lookup O(1)
- Build the left subtree first, then the right, because preorder is node, left, right

**Key learning:** Preorder gives roots, inorder gives the split. Without the map it is O(n^2) on a skewed tree. Needs unique values. For postorder + inorder (#106), take roots from the end and build right first.

**Related:** #106, Serialize and Deserialize Binary Tree (#297), #1008.

**Why this matters:** Common Medium at Amazon, Meta, Google, Microsoft; tests real understanding of traversals.

**Time spent:** ~35 min