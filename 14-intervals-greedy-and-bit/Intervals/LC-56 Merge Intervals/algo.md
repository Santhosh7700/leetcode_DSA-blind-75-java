# LC 56 — Merge Intervals

**Pattern:** Intervals (Sort by Start + Greedy Merge)  
**Difficulty:** Medium  

---

### Core Idea
Sorting all intervals by their **start time** guarantees that any intervals that can overlap will sit right next to each other. Walk through the sorted intervals one by one and build a merged list (`ll`):
- If `ll` is empty, or the current interval starts **strictly after** the last merged interval ends, there is no overlap—just append it.
- Otherwise, they overlap—merge them in place by extending the last merged interval's end time to whichever end is larger.

---

### Step-by-Step Logic
1. **Sort by start time:** Sort `intervals` in ascending order using `Integer.compare(a[0], b[0])` (safe against integer overflow).
2. **Initialize the result list:** Create a `LinkedList<int[]>` (`ll`) so you can easily inspect and modify the last interval with `getLast()`.
3. **Iterate through every interval `i` in `intervals`:**
   - **No overlap (`ll.isEmpty() || ll.getLast()[1] < i[0]`):** Append `i` as a new interval in `ll`.
   - **Overlap:** Update the end time of the last interval in `ll` to `Math.max(ll.getLast()[1], i[1])`.
4. **Convert and return:** Convert `ll` back into a 2D array with `ll.toArray(new int[ll.size()][])` and return it.

---

### Detailed Dry Run (Step-by-Step in Plain English)

**Input:** `intervals = [[1, 3], [8, 10], [2, 6], [15, 18]]`

1. **After sorting by start time:**
   `intervals = [[1, 3], [2, 6], [8, 10], [15, 18]]`
2. **Start:** `ll = []`.
3. **Process `[1, 3]`:**
   - `ll` is empty, so we cannot compare with a previous interval.
   - Add `[1, 3]` directly to `ll`.
   - `ll` is now `[[1, 3]]`.
4. **Process `[2, 6]`:**
   - Compare last interval's end (`3`) with current start (`2`).
   - Is `3 < 2`? No—they overlap because `2` falls inside `[1, 3]`.
   - Extend the last interval's end to `max(3, 6) = 6`.
   - `ll` is now `[[1, 6]]`.
5. **Process `[8, 10]`:**
   - Compare last interval's end (`6`) with current start (`8`).
   - Is `6 < 8`? Yes—there is a gap between `6` and `8`, so no overlap.
   - Append `[8, 10]` as a new interval.
   - `ll` is now `[[1, 6], [8, 10]]`.
6. **Process `[15, 18]`:**
   - Compare last interval's end (`10`) with current start (`15`).
   - Is `10 < 15`? Yes—no overlap.
   - Append `[15, 18]` as a new interval.
   - `ll` is now `[[1, 6], [8, 10], [15, 18]]`.

**Final Output:** `[[1, 6], [8, 10], [15, 18]]`

---

### Cheat Sheet Notes
- **Time Complexity:** O(n log n) — dominated by sorting the `n` intervals; the merging loop is a single O(n) pass.
- **Space Complexity:** O(n) — stores the merged intervals in the `LinkedList` (plus O(log n) to O(n) space used by Java's sorting algorithm).
- **Key Trap:** Use `Integer.compare(a[0], b[0])` rather than `a[0] - b[0]` to avoid integer overflow on extreme values. Also use strict less-than (`<`) so touching intervals like `[1, 4]` and `[4, 5]` properly merge into `[1, 5]`.
