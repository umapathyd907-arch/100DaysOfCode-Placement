## Day 99: Trees - Flatten Binary Tree to Linked List

**Problem:** LeetCode #114 - Flatten Binary Tree to Linked List

**Approach - In-Place Rewiring (Morris-style):** O(n) time, O(1) space
- For each node with a left child, find the rightmost node (pred) of the left subtree
- Attach the node's original right subtree to pred.right
- Move the left subtree to the right: curr.right = curr.left, curr.left = null
- Continue with curr = curr.right

**Alternative:** Recursive reverse preorder (right, left, node) with a prev pointer: O(n) time, O(h) space.

**Key learning:** Splice the old right subtree onto the end of the left chain before overwriting curr.right. Clear every left pointer. Same idea as Morris traversal.

**Related:** Preorder Traversal (#144), Reverse Linked List (#206), Convert Sorted List to BST (#109).

**Why this matters:** Common Medium at Meta, Amazon, Microsoft, Google; the O(1) space follow-up is the usual ask.

**Time spent:** ~30 min