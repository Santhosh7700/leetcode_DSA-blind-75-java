# LC 57 — Insert Interval

**Pattern:** Intervals (Single-Pass Merge into LinkedList)  
**Difficulty:** Medium  

---

### Core Idea
Since the existing intervals (`ot`) are already sorted by their start time and non-overlapping, you can insert the new interval (`nt`) in a single linear pass divided into three clean phases:
1. **Before `nt`:** Add all intervals that start strictly before `nt` starts (`ns > ot[l][0]`).
2. **Insert or merge `nt`:** Compare `nt` against the last interval added to the result list (`ll`). If they do not overlap, just append `nt`; otherwise, merge them by expanding the last interval's end time.
3. **After `nt`:** Walk through the remaining intervals in `ot`. For each one, either append it directly if there is no overlap, or merge it into the last interval in `ll` by keeping the larger end time.

---

### Step-by-Step Logic
1. **Set up variables and result list:** Store the new interval's start (`ns = nt[0]`) and end (`ne = nt[1]`), initialize pointer `l = 0` and length `r = ot.length`, and create a `LinkedList<int[]>` (`ll`) so you can easily inspect and update the last inserted interval with `getLast()` and `removeLast()`.
2. **Phase 1 — Copy intervals starting before `nt`:**
   - While `l < r` and `ns > ot[l][0]`, add `ot[l]` straight into `ll` and increment `l`.
3. **Phase 2 — Insert or merge the new interval `nt`:**
   - **No overlap (`ll` is empty OR `ll.getLast()[1] < ns`):** Simply append `nt` to `ll`.
   - **Overlap:** Remove the last interval (`it`) from `ll`, extend its end time to `Math.max(it[1], ne)`, and add `it` back into `ll`.
4. **Phase 3 — Process all remaining intervals in `ot`:**
   - While `l < r`, grab the next interval `it = ot[l]` and increment `l`.
   - **No overlap (`ll.getLast()[1] < it[0]`):** Simply append `it` to `ll`.
   - **Overlap:** Remove the last interval from `ll`, extend its end time to `Math.max(it[1], e)` (where `e` is the current interval's end), and add it back into `ll`.
5. **Convert and return:** Convert `ll` into a 2D array with `ll.toArray(new int[ll.size()][2])` and return it.

---

### Quick Dry Run
**Input:** `ot = [[1, 2], [3, 5], [6, 7], [8, 10], [12, 16]]`, `nt = [4, 8]`
- **Start:** `ns = 4`, `ne = 8`, `l = 0`, `r = 5`, `ll = []`.
- **Phase 1 (`ns > ot[l][0]`):**
  - `l = 0`: `4 > 1` -> add `[1, 2]`, `l = 1`.
  - `l = 1`: `4 > 3` -> add `[3, 5]`, `l = 2`.
  - `l = 2`: `4 > 6` is false -> stop Phase 1.
  - Current `ll`: `[[1, 2], [3, 5]]`.
- **Phase 2 (insert/merge `[4, 8]`):**
  - Last interval is `[3, 5]`. Is `5 < 4`? No (overlap!).
  - Remove `[3, 5]`, update end to `max(5, 8) = 8`, add back `[3, 8]`.
  - Current `ll`: `[[1, 2], [3, 8]]`.
- **Phase 3 (remaining intervals):**
  - `l = 2` (`[6, 7]`): Last end `8 < 6`? No (overlap!). Remove `[3, 8]`, update end to `max(8, 7) = 8`, add back `[3, 8]`.
  - `l = 3` (`[8, 10]`): Last end `8 < 8`? No (touching endpoints count as overlap!). Remove `[3, 8]`, update end to `max(8, 10) = 10`, add back `[3, 10]`.
  - `l = 4` (`[12, 16]`): Last end `10 < 12`? Yes (no overlap!). Add `[12, 16]`.
- **Final Output:** `[[1, 2], [3, 10], [12, 16]]`

---

### Cheat Sheet Notes
- **Time Complexity:** O(n) — single linear pass over the `n` intervals in `ot` (no sorting needed since `ot` is already sorted).
- **Space Complexity:** O(n) — stores the output intervals in the `LinkedList` before converting to the returned 2D array.
- **Key Trap:** Touching endpoints like `[3, 8]` and `[8, 10]` **must** be merged into `[3, 10]`. Using strict less-than (`ll.getLast()[1] < s`) handles this accurately; writing `<=` instead of `<` would leave touching intervals unmerged.
