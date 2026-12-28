# LC 200 — Number of Islands

**Pattern:** Graphs (DFS Flood Fill / Connected Components)  
**Difficulty:** Medium  

---

### Core Idea
Scan through the grid cell by cell. Whenever you find a piece of land (`'1'`), you have discovered a **brand-new island**—increment your island count and immediately run a DFS to **"sink"** (turn into water `'0'`) every piece of land connected to it horizontally or vertically. Sinking the entire island right away ensures you never double-count any part of that same island as you keep scanning.

---

### Step-by-Step Logic
1. **Set up dimensions and counter:** Store the number of rows (`r`), number of columns (`c`), and initialize the island counter (`il`) to `0`.
2. **Scan every cell in the grid** using nested loops (`i` from `0` to `r - 1`, `j` from `0` to `c - 1`):
   - **Land found (`grid[i][j] == '1'`):** Increment `il` by `1` to count this new island, then call `dfs(i, j, grid)` to erase the entire island from the grid.
   - **Water (`'0'`):** Skip and move to the next cell.
3. **Inside the DFS helper (`dfs(r, c, grid)`):**
   - **Stop condition (base case):** Return immediately if the current row or column goes outside the grid boundaries, OR if the current cell is already water (`'0'`).
   - **Sink the current land cell:** Overwrite `grid[r][c]` with `'0'` so this cell is marked visited and will never be explored again.
   - **Explore all 4 adjacent directions:** Recursively call `dfs` in order on:
     1. Right (`r, c + 1`)
     2. Down (`r + 1, c`)
     3. Up (`r - 1, c`)
     4. Left (`r, c - 1`)
4. **Return the final count:** Once the entire grid has been scanned, return `il`.

---

### Detailed Dry Run (Step-by-Step in Plain English)

**Input (3×3 grid):**

        c=0  c=1  c=2
    r=0 [ 1 ,  1 ,  0 ]
    r=1 [ 1 ,  0 ,  0 ]
    r=2 [ 0 ,  0 ,  1 ]

**Start:** `il = 0`.

#### Outer Loop Scan — Row 0
1. **Check `(0, 0)`:** Value is `'1'` (land found!).
   - Increment `il` from `0` to **`1`**.
   - Launch **`dfs(0, 0)`**:
     - Is `(0, 0)` out of bounds or `'0'`? No.
     - **Sink `(0, 0)`:** change `grid[0][0]` from `'1'` to `'0'`.
     - Check its 4 neighbors in order:
       - **Right `(0, 1)` -> `dfs(0, 1)`:** Value is `'1'` (valid land).
         - **Sink `(0, 1)`:** change `grid[0][1]` from `'1'` to `'0'`.
         - Check neighbors of `(0, 1)`:
           - Right `(0, 2)`: value is `'0'` -> return immediately.
           - Down `(1, 1)`: value is `'0'` -> return immediately.
           - Up `(-1, 1)`: out of bounds (`r < 0`) -> return immediately.
           - Left `(0, 0)`: already sunk to `'0'` -> return immediately.
         - Finish `dfs(0, 1)` and go back to `dfs(0, 0)`.
       - **Down `(1, 0)` -> `dfs(1, 0)`:** Value is `'1'` (valid land).
         - **Sink `(1, 0)`:** change `grid[1][0]` from `'1'` to `'0'`.
         - Check neighbors of `(1, 0)`:
           - Right `(1, 1)`: value is `'0'` -> return immediately.
           - Down `(2, 0)`: value is `'0'` -> return immediately.
           - Up `(0, 0)`: already sunk to `'0'` -> return immediately.
           - Left `(1, -1)`: out of bounds (`c < 0`) -> return immediately.
         - Finish `dfs(1, 0)` and go back to `dfs(0, 0)`.
       - **Up `(-1, 0)`:** out of bounds (`r < 0`) -> return immediately.
       - **Left `(0, -1)`:** out of bounds (`c < 0`) -> return immediately.
     - Finish `dfs(0, 0)`. The entire first island is now completely erased.

   **Grid state after Island 1 is sunk:**

           c=0  c=1  c=2
       r=0 [ 0 ,  0 ,  0 ]
       r=1 [ 0 ,  0 ,  0 ]
       r=2 [ 0 ,  0 ,  1 ]

2. **Check `(0, 1)`:** Already turned into `'0'` -> skip.
3. **Check `(0, 2)`:** Value is `'0'` -> skip.

#### Outer Loop Scan — Row 1
4. **Check `(1, 0)`:** Already turned into `'0'` -> skip.
5. **Check `(1, 1)`:** Value is `'0'` -> skip.
6. **Check `(1, 2)`:** Value is `'0'` -> skip.

#### Outer Loop Scan — Row 2
7. **Check `(2, 0)`:** Value is `'0'` -> skip.
8. **Check `(2, 1)`:** Value is `'0'` -> skip.
9. **Check `(2, 2)`:** Value is `'1'` (new island found!).
   - Increment `il` from `1` to **`2`**.
   - Launch **`dfs(2, 2)`**:
     - **Sink `(2, 2)`:** change `grid[2][2]` from `'1'` to `'0'`.
     - Check its 4 neighbors in order:
       - Right `(2, 3)`: out of bounds (`c >= 3`) -> return immediately.
       - Down `(3, 2)`: out of bounds (`r >= 3`) -> return immediately.
       - Up `(1, 2)`: value is `'0'` -> return immediately.
       - Left `(2, 1)`: value is `'0'` -> return immediately.
     - Finish `dfs(2, 2)`.

**Final grid state:** All cells are now `'0'`.  
**Final Output:** `2`

---

### Cheat Sheet Notes
- **Time Complexity:** O(r × c) — every cell is scanned once in the outer loops and visited at most once by DFS before being turned into `'0'`.
- **Space Complexity:** O(r × c) — worst-case recursion call stack depth if the entire grid is one giant connected island of `'1'`s.
- **Key Trap:** Mutating `grid[r][c] = '0'` *before* calling `dfs` on neighbors is mandatory—otherwise two adjacent `'1'` cells will call each other endlessly and crash with a `StackOverflowError`. Also remember to ask your interviewer whether modifying the input grid in place is allowed (if not, use a separate `visited` boolean array instead).
