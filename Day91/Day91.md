## Day 91: Trees - Subtree of Another Tree

**Problem:** LeetCode #572 - Subtree of Another Tree

**Approach - Same Tree Check at Every Node:** O(m * n) time, O(h) space
- If subRoot is null, return true; if root is null, return false
- If isSameTree(root, subRoot) is true here, return true
- Otherwise search the left or right subtree of root
- isSameTree is the Day 86 function (null checks before .val)

**Faster alternative:** Serialize both trees in preorder with null markers and delimiters, then check substring (KMP gives O(m + n)).

**Key learning:** A subtree includes all descendants, so one extra child breaks the match. Builds directly on Same Tree (Day 86).

**Related:** Same Tree (#100), Symmetric Tree (#101), Serialize and Deserialize Binary Tree (#297).

**Why this matters:** Common problem at Amazon, Meta, Microsoft; tests reuse of a known helper.

**Time spent:** ~20 min