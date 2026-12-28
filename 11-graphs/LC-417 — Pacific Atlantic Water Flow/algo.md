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

### Detailed Dry Run (Step-by-Step in Plain English)

**Input (3×3 mini-grid):**

      Pacific (Top)
        c=0  c=1  c=2
    r=0 [ 1 ,  2 ,  2 ]
    r=1 [ 3 ,  2 ,  3 ]
    r=2 [ 2 ,  4 ,  1 ]
      Atlantic (Bottom)

#### Part 1: Pacific DFS (Building the `p` grid)
Remember our rule: we start on the **top row** and **left column** (cells directly touching the Pacific Ocean) and we can only step to a neighbor if it is **equal or taller** than the cell we are standing on (because water in real life flows downhill from that neighbor back to us).

1. **Start at `(0, 0)` (height 1):**
   - It touches the Pacific Ocean directly, so we record `(0, 0)` as reachable (`T`).
   - Now we check its neighbors:
     - **Right neighbor `(0, 1)` (height 2):** Since `2` is taller than `1`, water can flow from `(0, 1)` down to `(0, 0)`. We step into `(0, 1)` and record it as `T`.
       - From `(0, 1)` (height 2), we check its **right neighbor `(0, 2)` (height 2):** Equal height (`2 == 2`), so water can flow across. Record `(0, 2)` as `T`.
         - From `(0, 2)` (height 2), we check its **down neighbor `(1, 2)` (height 3):** Taller (`3 > 2`), so record `(1, 2)` as `T`.
           - From `(1, 2)` (height 3), its neighbors are `(0, 2)` (already visited), `(1, 1)` (height 2, which is shorter than 3 so we stop), and `(2, 2)` (height 1, shorter than 3 so we stop).
       - Going back to `(0, 1)` (height 2), we check its **down neighbor `(1, 1)` (height 2):** Equal height (`2 == 2`), so record `(1, 1)` as `T`.
         - From `(1, 1)` (height 2), we check its **down neighbor `(2, 1)` (height 4):** Taller (`4 > 2`), so record `(2, 1)` as `T`.
           - From `(2, 1)` (height 4), every neighbor around it (`2, 3, 1`) is shorter than `4`, so we cannot climb any higher from here.
         - From `(1, 1)` (height 2), we check its **left neighbor `(1, 0)` (height 3):** Taller (`3 > 2`), so record `(1, 0)` as `T`.
           - From `(1, 0)` (height 3), its neighbors are `(0, 0)` (shorter), `(1, 1)` (shorter), and `(2, 0)` (height 2, shorter). We stop here.
2. **Remaining Pacific border cells:**
   - `(0, 1)`, `(0, 2)`, and `(1, 0)` are already recorded as `T`, so DFS skips them immediately.
   - `(2, 0)` (height 2) has not been visited yet. It touches the left Pacific border, so we record `(2, 0)` as `T`. Its neighbors `(1, 0)` and `(2, 1)` are already `T`, so we finish.
3. **What about `(2, 2)` (height 1)?**
   - It does **not** touch the Pacific border, and every neighbor next to it is taller than `1`, meaning water falling onto `(2, 2)` is trapped at the bottom-right corner and can never flow uphill to reach the Pacific. So `(2, 2)` stays `F`.

**Final `p` grid (Pacific Reachable):**

    [ T, T, T ]
    [ T, T, T ]
    [ T, T, F ]

---

#### Part 2: Atlantic DFS (Building the `a` grid)
Now we repeat the exact same process, starting from the **bottom row** and **right column** (cells directly touching the Atlantic Ocean).

1. **Start at `(2, 2)` (height 1):**
   - It touches the Atlantic Ocean directly, so record `(2, 2)` as `T`.
   - **Up neighbor `(1, 2)` (height 3):** Taller than `1` (`3 > 1`), so record `(1, 2)` as `T`. From `(1, 2)`, both `(0, 2)` (height 2) and `(1, 1)` (height 2) are shorter than `3`, so we cannot step into them.
   - **Left neighbor `(2, 1)` (height 4):** Taller than `1` (`4 > 1`), so record `(2, 1)` as `T`. All its neighbors are shorter than `4`, so we stop here.
2. **Next Atlantic border cell `(0, 2)` (height 2):**
   - It touches the right Atlantic border, so record `(0, 2)` as `T`.
   - **Left neighbor `(0, 1)` (height 2):** Equal height (`2 == 2`), so record `(0, 1)` as `T`.
     - From `(0, 1)` (height 2), its **down neighbor `(1, 1)` (height 2)** is equal height, so record `(1, 1)` as `T`.
       - From `(1, 1)` (height 2), its **left neighbor `(1, 0)` (height 3)** is taller (`3 > 2`), so record `(1, 0)` as `T`.
     - From `(0, 1)` (height 2), its **left neighbor `(0, 0)` (height 1)** is shorter than `2`, so we **cannot** step into `(0, 0)`.
3. **Remaining Atlantic border cell `(2, 0)` (height 2):**
   - It touches the bottom Atlantic border, so record `(2, 0)` as `T`. Its neighbors `(1, 0)` and `(2, 1)` are already `T`, so we finish.
4. **What about `(0, 0)` (height 1)?**
   - It does **not** touch the Atlantic border, and both of its neighbors (`(0, 1)` height 2 and `(1, 0)` height 3) are taller than `1`, meaning water cannot climb out of `(0, 0)` to reach the Atlantic. So `(0, 0)` stays `F`.

**Final `a` grid (Atlantic Reachable):**

    [ F, T, T ]
    [ T, T, T ]
    [ T, T, T ]

---

#### Part 3: Finding Cells That Reach Both Oceans
We check every cell `(i, j)` in both grids. We only keep a coordinate if it is `T` in **both** `p` and `a`:
- `(0, 0)`: Pacific is `T`, Atlantic is `F` -> **Skip**
- `(0, 1)`: Pacific is `T`, Atlantic is `T` -> **Add `[0, 1]`**
- `(0, 2)`: Pacific is `T`, Atlantic is `T` -> **Add `[0, 2]`**
- `(1, 0)`: Pacific is `T`, Atlantic is `T` -> **Add `[1, 0]`**
- `(1, 1)`: Pacific is `T`, Atlantic is `T` -> **Add `[1, 1]`**
- `(1, 2)`: Pacific is `T`, Atlantic is `T` -> **Add `[1, 2]`**
- `(2, 0)`: Pacific is `T`, Atlantic is `T` -> **Add `[2, 0]`**
- `(2, 1)`: Pacific is `T`, Atlantic is `T` -> **Add `[2, 1]`**
- `(2, 2)`: Pacific is `F`, Atlantic is `T` -> **Skip**

**Final Output:** `[[0, 1], [0, 2], [1, 0], [1, 1], [1, 2], [2, 0], [2, 1]]`

---

### Cheat Sheet Notes
- **Time Complexity:** O(r × c) — each cell is visited at most once by the Pacific DFS and at most once by the Atlantic DFS.
- **Space Complexity:** O(r × c) — stores two `r × c` boolean grids (`p` and `a`), plus DFS call stack space up to O(r × c) in the worst case.
- **Key Trap:** Flip the height comparison sign when traversing in reverse! Because we start **at the ocean** and move **inland**, water can only flow from `(nr, nc)` to `(r, c)` if the neighbor is **higher or equal**—so we skip whenever `h[nr][nc] < h[r][c]`. Writing `>` instead of `<` is the most common bug in this problem.
