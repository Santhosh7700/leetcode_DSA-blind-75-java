# LC 128 — Longest Consecutive Sequence

**Pattern:** Arrays & Hashing (HashSet Sequence Start Check)  
**Difficulty:** Medium  

---

### Core Idea
Sorting would take O(n log n) time, which is too slow for the O(n) requirement. Instead, dump every number into a `HashSet` for instant O(1) lookups and duplicate removal. Then only start counting a sequence when you find its **true beginning**—a number whose predecessor (`num - 1`) is **not** in the set. Once you find a start, walk forward (`num + 1`, `num + 2`, ...) counting how long the streak lasts. Because every number is only ever walked through as part of one streak, the total work stays linear.

---

### Step-by-Step Logic
1. **Handle the empty array edge case:** If `nums` has length `0`, return `0` immediately.
2. **Load all numbers into a `HashSet` (`hs`):** Loop through `nums` and add each value into `hs`. This removes duplicates automatically and lets you check if any number exists in O(1) time.
3. **Initialize the longest streak tracker:** Set `ls = 1` (since the array is non-empty, the shortest possible consecutive sequence is at least `1`).
4. **Loop through each unique number in `hs`:**
   - **Check if `num` is the start of a sequence:** Verify that `num - 1` is **not** present in `hs`.
     - **If `num - 1` exists:** Skip `num`—it sits in the middle of a sequence that will be counted when we reach its actual start.
     - **If `num - 1` does NOT exist:** Start a new streak with current number `cn = num` and current streak length `cs = 1`.
   - **Count upward:** While `cn + 1` exists in `hs`, increment both `cn` and `cs`.
   - **Update the longest streak:** Set `ls` to whichever is larger between `ls` and `cs`.
5. **Return the final answer:** After checking every unique number in `hs`, return `ls`.

---

### Quick Dry Run
**Input:** `nums = [100, 4, 200, 1, 3, 2]`
- **Start:** `hs = {100, 4, 200, 1, 3, 2}`, `ls = 1`.
- **`num = 100`:** Is `99` in `hs`? No → sequence start!
  - Check `101`: not in `hs`. Streak `cs = 1`. `ls = max(1, 1) = 1`.
- **`num = 4`:** Is `3` in `hs`? Yes → skip (not a start).
- **`num = 200`:** Is `199` in `hs`? No → sequence start!
  - Check `201`: not in `hs`. Streak `cs = 1`. `ls = max(1, 1) = 1`.
- **`num = 1`:** Is `0` in `hs`? No → sequence start!
  - Check `2`: yes (`cn = 2, cs = 2`).
  - Check `3`: yes (`cn = 3, cs = 3`).
  - Check `4`: yes (`cn = 4, cs = 4`).
  - Check `5`: no → stop. `ls = max(1, 4) = 4`.
- **`num = 3`:** Is `2` in `hs`? Yes → skip.
- **`num = 2`:** Is `1` in `hs`? Yes → skip.
- **Final Output:** `4` (sequence `[1, 2, 3, 4]`)

---

### Cheat Sheet Notes
- **Time Complexity:** O(n) — loading the set takes O(n), and despite the nested `while` loop, each element in `hs` is visited at most twice (once in the outer loop, once inside a single streak).
- **Space Complexity:** O(n) — stores all unique elements inside the `HashSet`.
- **Key Trap:** Loop over the **`HashSet` (`hs`)**, not the original `nums` array! Looping over `nums` with many duplicate start values (like `[1, 1, 1, ..., 1, 2, 3, 4]`) would recount the exact same streak over and over and degrade time complexity to O(n²).
