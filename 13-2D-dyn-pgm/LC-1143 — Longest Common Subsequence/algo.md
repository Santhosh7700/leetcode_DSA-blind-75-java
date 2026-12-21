# LC 1143 — Longest Common Subsequence

**Pattern:** 2D Dynamic Programming (String Comparison Grid)  
**Difficulty:** Medium  

---

### Core Idea
Build a 2D grid where every cell `(i, j)` represents the length of the longest common subsequence between the **remaining suffix** of `text1` (starting at index `i`) and `text2` (starting at index `j`). Work backward from the bottom-right corner toward `(0, 0)`. If two characters match, add `1` to the diagonal neighbor (`mat[i + 1][j + 1]`). If they do not match, take the best result from skipping either one character in `text1` (down neighbor) or one character in `text2` (right neighbor).

---

### Step-by-Step Logic
1. **Create a padded 2D grid:** Find the lengths `m` (of `text1`) and `n` (of `text2`), then create an integer matrix `mat` of size `(m + 1) × (n + 1)`. Java automatically fills the extra bottom row and rightmost column with `0`s, which act as the base case for when either string runs out of characters.
2. **Fill the grid backward from bottom-right to top-left:** Start the outer loop `j` from `n - 1` down to `0` (right-to-left across `text2`) and the inner loop `i` from `m - 1` down to `0` (bottom-to-top across `text1`):
   - **If the characters match (`text1.charAt(i) == text2.charAt(j)`):** You found a common character! Add `1` to the already-solved result for the remaining substrings after both characters (`mat[i + 1][j + 1]`), and store it in `mat[i][j]`.
   - **If the characters do NOT match:** You cannot keep both at the same time. Look at the two choices—skipping the current character of `text1` (`mat[i + 1][j]`) or skipping the current character of `text2` (`mat[i][j + 1]`)—and store whichever value is larger in `mat[i][j]`.
3. **Return the final answer:** Once both loops finish, the top-left cell `mat[0][0]` holds the longest common subsequence length for the full strings—return `mat[0][0]`.

---

### Quick Dry Run
**Input:** `text1 = "abcde"`, `text2 = "ace"` (`m = 5`, `n = 3`)
- Base row (`i = 5`) and base column (`j = 3`) are all `0`s.
- **Working backward:**
  - `text1[4] ('e') == text2[2] ('e')` → `mat[4][2] = 1 + mat[5][3] = 1`.
  - `text1[2] ('c') == text2[1] ('c')` → `mat[2][1] = 1 + mat[3][2] = 1 + 1 = 2`.
  - `text1[0] ('a') == text2[0] ('a')` → `mat[0][0] = 1 + mat[1][1] = 1 + 2 = 3`.
  - All non-matching cells simply carry forward the maximum value from their down or right neighbor.
- **Final Output:** `mat[0][0] = 3` (subsequence `"ace"`)

---

### Cheat Sheet Notes
- **Time Complexity:** O(m × n) — fills every cell in the `m × n` grid exactly once.
- **Space Complexity:** O(m × n) — stores the 2D matrix of size `(m + 1) × (n + 1)`.
- **Key Trap:** Do not forget the extra `+ 1` row and column when allocating `mat = new int[m + 1][n + 1]`. Without that padding of `0`s, checking `mat[i + 1][j + 1]`, `mat[i + 1][j]`, or `mat[i][j + 1]` on the last row or column will throw an `ArrayIndexOutOfBoundsException`.
