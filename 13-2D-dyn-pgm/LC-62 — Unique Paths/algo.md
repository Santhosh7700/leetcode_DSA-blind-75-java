# LC 62 — Unique Paths

**Pattern:** 2D Dynamic Programming (Grid Paths)  
**Difficulty:** Medium  

---

### Core Idea
Since the robot can only move **right** or **down**, the only way to reach any cell `(i, j)` is either from the cell **directly above it** (`i - 1, j`) or from the cell **directly to its left** (`i, j - 1`). Therefore, the total number of unique paths to cell `(i, j)` is simply the sum of the unique paths to those two neighboring cells.

---

### Step-by-Step Logic
1. **Create a 2D DP grid:** Make an integer matrix `dp` of size `m × n`, where each cell `dp[i][j]` represents the total number of unique paths to reach row `i`, column `j` from the top-left corner `(0, 0)`.
2. **Initialize the entire grid with `1`s:** Filling every row with `1` immediately sets the exact base cases for the **first row** and the **first column**—because you can only travel straight right along the top edge or straight down along the left edge, leaving exactly `1` unique path to every cell on those borders.
3. **Fill the inner cells row by row:** Start both loops from index `1` (`i` from `1` to `m - 1`, and `j` from `1` to `n - 1`):
   - Add the number of ways to reach the cell directly above (`dp[i - 1][j]`) and the number of ways to reach the cell directly to the left (`dp[i][j - 1]`).
   - Store this sum in `dp[i][j]`.
4. **Return the destination count:** Once both loops finish, the bottom-right corner `dp[m - 1][n - 1]` holds the total number of unique paths—return it.

---

### Quick Dry Run
**Input:** `m = 3`, `n = 3`
- **Start (all `1`s):**
  - Row 0: `[1, 1, 1]`
  - Row 1: `[1, 1, 1]`
  - Row 2: `[1, 1, 1]`
- **Row 1 (`i = 1`):**
  - `dp[1][1] = dp[0][1] + dp[1][0] = 1 + 1 = 2`
  - `dp[1][2] = dp[0][2] + dp[1][1] = 1 + 2 = 3`
  - Row 1 becomes `[1, 2, 3]`.
- **Row 2 (`i = 2`):**
  - `dp[2][1] = dp[1][1] + dp[2][0] = 2 + 1 = 3`
  - `dp[2][2] = dp[1][2] + dp[2][1] = 3 + 3 = 6`
  - Row 2 becomes `[1, 3, 6]`.
- **Final Output:** `dp[2][2]` = **`6`**

---

### Cheat Sheet Notes
- **Time Complexity:** O(m × n) — visits and computes every cell in the grid once.
- **Space Complexity:** O(m × n) — stores the full 2D matrix of size `m × n`. *(Note: Can be optimized to O(n) space by keeping only a single 1D row array if asked in an interview).*
- **Key Trap:** Both loops must start at index `1` (not `0`), because row `0` and column `0` are already finalized as `1` and checking `i - 1` or `j - 1` at index `0` would throw an `ArrayIndexOutOfBoundsException`.
