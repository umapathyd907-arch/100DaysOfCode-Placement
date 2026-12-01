## Day 92: Dynamic Programming - Longest Common Subsequence

**Problem:** LeetCode #1143 - Longest Common Subsequence

**Approach - 2D DP:** O(m * n) time, O(m * n) space
- dp[i][j] = LCS length of the first i characters of text1 and the first j characters of text2
- If the last characters match: dp[i][j] = dp[i-1][j-1] + 1
- Otherwise: dp[i][j] = max(dp[i-1][j], dp[i][j-1])
- Row 0 and column 0 are 0 (empty prefix)

**Space optimization:** Keep only two rows (previous and current): O(n) space.

**Key learning:** The core 2D string DP template. Use charAt(i - 1) because the table has an extra row and column. Same table shape solves Edit Distance (#72), Longest Palindromic Subsequence (#516), Delete Operation for Two Strings (#583).

**Why this matters:** One of the most repeated DP questions at Amazon, Google, Microsoft, Meta.

**Time spent:** ~35 min