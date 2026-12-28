# LC 417 — Pacific Atlantic Water Flow

**Pattern:** Graphs (Reverse Multi-Source DFS on Grid)  
**Difficulty:** Medium  

---

### Core Idea
Instead of checking every single cell and asking *"Can water flow downhill from here to both oceans?"* (which repeats a massive amount of work), flip the problem **in reverse**: start from the **ocean borders** and walk **uphill** (only moving to neighboring cells with equal or greater height).
- Every cell reachable uphill from the **top or left edge** can flow down to the **Pacific Ocean** (`p`).
- Every cell reachable uphill from the **bottom or right edge** can flow down to the **Atlantic Ocean** (`a`).

Any cell marked reachable in **both** grids is part of the answer.

---

### Step-by-Step Logic
1. **Handle empty grid edge case:** If the height grid has zero rows or zero columns, return an empty list immediately.
2. **Create two reachability tracking grids:** Make two boolean matrices of size `r × c`:
   - `p` tracks cells that can reach the **Pacific Ocean**.
   - `a` tracks cells that can reach the **Atlantic Ocean**.
3. **Launch DFS from all four ocean borders:**
   - **Left & Right edges (loop `i` from `0` to `r - 1`):**
     - Start DFS from `(i, 0)` to mark all cells reachable from the Pacific's left edge into `p`.
     - Start DFS from `(i, c - 1)` to mark all cells reachable from the Atlantic's right edge into `a`.
   - **Top & Bottom edges (loop `i` from `0` to `c - 1`):**
     - Start DFS from `(0, i)` to mark all cells reachable from the Pacific's top edge into `p`.
     - Start DFS from `(r - 1, i)` to mark all cells reachable from the Atlantic's bottom edge into `a`.
4. **Inside the DFS helper (`dfs(r, c, rea, h)`):**
   - **Mark current cell as reachable:** Set `rea[r][c] = true`.
   - **Explore all 4 adjacent directions** (right, down, up, left):
     - **Out-of-bounds check:** Skip if the neighbor `(nr, nc)` falls outside the grid.
     - **Already-visited check:** Skip if `rea[nr][nc]` is already `true` (prevents infinite loops and repeat work).
     - **Uphill condition check:** Skip if the neighbor is **strictly shorter** than the current cell (`h[nr][nc] < h[r][c]`), because we are walking backward uphill from the ocean.
     - **Recurse:** Otherwise, call `dfs(nr, nc, rea, h)` to continue spreading uphill.
5. **Collect the intersection:** Scan every cell `(i, j)` in the grid. Whenever **both** `p[i][j]` and `a[i][j]` are `true`, add the coordinate pair `[i, j]` to the result list `res`.
6. **Return the final answer:** Return `res`.

---

### Detailed Dry Run

**Input (3×3 mini-grid):**

      Pacific (Top)
        c=0  c=1  c=2
    r=0 [ 1 ,  2 ,  2 ]
    r=1 [ 3 ,  2 ,  3 ]
    r=2 [ 2 ,  4 ,  1 ]
      Atlantic (Bottom)

1. **Pacific DFS (`p` grid — starts from top row & left column):**
   - `(0, 0)` (height 1) → marks `(0,0)`. Spreads uphill to:
     - `(0, 1)` (2 >= 1) → marks `(0,1)`. Spreads to `(0, 2)` (2 >= 2) and `(1, 1)` (2 >= 2).
     - `(1, 0)` (3 >= 1) → marks `(1,0)`.
   - `(0, 2)` (height 2) → spreads down to `(1, 2)` (3 >= 2) → marks `(1,2)`.
   - `(1, 1)` (height 2) → spreads down to `(2, 1)` (4 >= 2) → marks `(2,1)`.
   - `(2, 0)` (height 2) → marks `(2,0)`. Already neighbors `(1,0)` (3) and `(2,1)` (4) which are marked.
   - `(2, 2)` (height 1) is NOT reachable uphill from any Pacific cell.
   - **Resulting `p` grid:**

     [ T, T, T ]
     [ T, T, T ]
     [ T, T, F ]

2. **Atlantic DFS (`a` grid — starts from bottom row & right column):**
   - `(2, 2)` (height 1) → marks `(2,2)`. Spreads uphill to `(1, 2)` (3 >= 1) and `(2, 1)` (4 >= 1).
   - `(1, 2)` (height 3) → marks `(1,2)`. Cannot go to `(0,2)` (2 < 3) or `(1,1)` (2 < 3).
   - `(2, 1)` (height 4) → marks `(2,1)`. Cannot go to any shorter neighbors.
   - `(0, 2)` (height 2) → marks `(0,2)`. Spreads uphill to:
     - `(0, 1)` (2 >= 2) → marks `(0,1)`.
     - `(1, 1)` (2 >= 2) → marks `(1,1)`.
     - `(1, 0)` (3 >= 2) → marks `(1,0)`.
   - `(2, 0)` (height 2) → marks `(2,0)`.
   - `(0, 0)` (height 1) is NOT reachable uphill from any Atlantic cell.
   - **Resulting `a` grid:**

     [ F, T, T ]
     [ T, T, T ]
     [ T, T, T ]

3. **Intersection (`p[i][j] && a[i][j]`):**
   - Matching `T` cells: `(0,1), (0,2), (1,0), (1,1), (1,2), (2,0), (2,1)`.
   - **Final Output:** `[[0, 1], [0, 2], [1, 0], [1, 1], [1, 2], [2, 0], [2, 1]]`

---

### Cheat Sheet Notes
- **Time Complexity:** O(r × c) — each cell is visited at most once by the Pacific DFS and at most once by the Atlantic DFS.
- **Space Complexity:** O(r × c) — stores two `r × c` boolean grids (`p` and `a`), plus DFS call stack space up to O(r × c) in the worst case.
- **Key Trap:** Flip the height comparison sign when traversing in reverse! Because we start **at the ocean** and move **inland**, water can only flow from `(nr, nc)` to `(r, c)` if the neighbor is **higher or equal**—so we skip whenever `h[nr][nc] < h[r][c]`. Writing `>` instead of `<` is the most common bug in this problem.
