## Day 97: Trees - Construct Binary Tree from Inorder and Postorder Traversal

**Problem:** LeetCode #106 - Construct Binary Tree from Inorder and Postorder Traversal

**Approach - Recursion with an Inorder Index Map:** O(n) time, O(n) space
- The last unused postorder value is the root of the current range (start postIdx at the end, move backward)
- Its position in inorder splits the range into left and right subtrees
- A HashMap (value to inorder index) makes that lookup O(1)
- Build the RIGHT subtree first, then the left, because postorder read backwards is node, right, left

**Key learning:** Mirror of Day 90, with the build order flipped. Preorder + inorder and postorder + inorder both give a unique tree; preorder + postorder (Day 96) does not. Needs unique values.

**Related:** #105 (Day 90), #889 (Day 96), Serialize and Deserialize Binary Tree (#297), #1008.

**Why this matters:** Common Medium at Amazon, Google, Microsoft; the build-order question is what interviewers probe.

**Time spent:** ~25 min