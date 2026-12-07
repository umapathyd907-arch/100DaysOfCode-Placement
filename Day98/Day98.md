## Day 98: Trees/Design - Serialize and Deserialize Binary Tree

**Problem:** LeetCode #297 - Serialize and Deserialize Binary Tree (HARD)

**Approach - Preorder with Null Markers:** O(n) time, O(n) space
- Serialize: write value, then left subtree, then right subtree; write "#" for null; separate tokens with commas
- Deserialize: split into tokens and put them in a queue; take the next token: "#" returns null, otherwise create a node, build left from the queue, then build right
- Each recursive call consumes exactly the tokens of its own subtree

**Alternative:** Level-order (BFS) serialization with a queue, which avoids deep recursion.

**Key learning:** One traversal is enough if nulls are recorded, because the markers show where each subtree ends. A delimiter is needed for multi-digit and negative values. Use StringBuilder, not string concatenation.

**Related:** Construct from Preorder and Inorder (#105), Preorder Traversal (#144), Serialize and Deserialize BST (#449), Encode and Decode Strings (#271).

**Why this matters:** Famous Hard design problem at Meta, Amazon, Google, Microsoft.

**Time spent:** ~35 min