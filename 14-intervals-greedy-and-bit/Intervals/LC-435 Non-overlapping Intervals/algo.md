# LC 435 — Non-overlapping Intervals

**Pattern:** Intervals (Sort by Start + Greedy Removal)  
**Difficulty:** Medium  

---

### Core Idea
Sort all intervals by their **start time**, then walk through them comparing the current interval `i` against the last kept interval `prev`. Whenever two intervals overlap, you **must remove one** of them. Greedily remove the one that **ends later**—keeping the interval with the **smaller end time** frees up as much room on the timeline as possible for upcoming intervals, which minimizes the total number of removals.

---

### Step-by-Step Logic
1. **Handle empty input:** If `intervals.length == 0`, return `0` immediately.
2. **Sort by start time:** Sort `intervals` in ascending order using `Integer.compare(a[0], b[0])`.
3. **Initialize trackers:** Set `prev = 0` (index of the last interval we decided to keep) and `c = 0` (total count of removed intervals).
4. **Scan from the second interval (`i = 1`) to the end:**
   - **Check for overlap (`intervals[prev][1] > intervals[i][0]`):**
     - They overlap because `prev` ends strictly after `i` starts.
     - **Choose which one to keep:** If `prev` ends later than `i` (`intervals[prev][1] > intervals[i][1]`), discard `prev` and keep `i` by updating `prev = i`. Otherwise, `i` ends later (or equal), so discard `i` and keep `prev` unchanged.
     - **Count the removal:** Increment `c++`.
   - **No overlap:** They sit safely side by side (touching endpoints like `[1, 2]` and `[2, 3]` are **not** overlapping here). Advance `prev = i`.
5. **Return the final count:** Return `c`.

---

### Detailed Dry Run (Step-by-Step in Plain English)

**Input:** `intervals = [[1, 2], [2, 3], [3, 4], [1, 3]]`

1. **After sorting by start time:**
   `intervals = [[1, 2], [1, 3], [2, 3], [3, 4]]`
2. **Start:** Keep index `0` (`prev = 0`, which is `[1, 2]`), removal count `c = 0`.
3. **`i = 1` (`[1, 3]`):**
   - Compare `prev` end (`2`) with `i` start (`1`).
   - Is `2 > 1`? Yes—they overlap!
   - Which ends earlier? `prev` ends at `2`, `i` ends at `3`. Since `2 > 3` is false, we **keep `[1, 2]`** (`prev` stays `0`) and **remove `[1, 3]`**.
   - Increment `c` to `1`.
4. **`i = 2` (`[2, 3]`):**
   - Compare `prev` end (`2`) with `i` start (`2`).
   - Is `2 > 2`? No—touching endpoints do **not** overlap in this problem.
   - Advance `prev = 2` (now keeping `[2, 3]`).
5. **`i = 3` (`[3, 4]`):**
   - Compare `prev` end (`3`) with `i` start (`3`).
   - Is `3 > 3`? No—no overlap.
   - Advance `prev = 3` (now keeping `[3, 4]`).

**Final Output:** `1` (removed `[1, 3]`)

---

### Cheat Sheet Notes
- **Time Complexity:** O(n log n) — dominated by sorting the intervals; the greedy scan is a single O(n) pass.
- **Space Complexity:** O(log n) to O(n) — auxiliary space used by Java's sorting algorithm (no extra data structures created).
- **Key Trap:** Touching endpoints like `[1, 2]` and `[2, 3]` are considered **non-overlapping** in LC 435—that is why the overlap condition is strict greater-than (`intervals[prev][1] > intervals[i][0]`). Using `>=` would falsely count them as overlapping and return the wrong answer.
