# LC 53 — Maximum Subarray

**Pattern:** Greedy / Dynamic Programming (Kadane's Algorithm)  
**Difficulty:** Medium  

---

### Core Idea
A negative running sum only drags down any future subarray you attach to it. As you scan through the array, keep adding elements to your current streak—but the moment your running sum drops below zero, throw that entire prefix away and start fresh from zero at the next element, while tracking the highest sum seen at any point.

---

### Step-by-Step Logic
1. **Set initial tracking values:** Start your running subarray sum (`cur`) at `0`, and set your overall best sum (`max`) to the very first element of the array (so even if every number in the array is negative, you still return the least-negative single element).
2. **Scan through every element in the array** from index `0` to the end:
   - **Drop dead weight before adding:** Check if your current running sum (`cur`) has fallen below `0`. If it is negative, reset `cur` back to `0`, because carrying a negative sum forward can only make the upcoming element smaller than starting a brand-new subarray right here.
   - **Extend the current subarray:** Add the current element (`nums[i]`) to `cur`.
   - **Record the peak sum:** Compare this updated `cur` sum against your overall `max` sum so far, and update `max` if `cur` is larger.
3. **Return the final answer:** Once the loop finishes checking every element, return `max`.

---

### Quick Dry Run
**Input:** `[-2, 1, -3, 4, -1, 2, 1, -5, 4]`
- **Start:** `cur = 0`, `max = -2`.
- **i = 0 (val -2):** `cur` is `0` (not `< 0`) — `cur = 0 + (-2) = -2` — `max = max(-2, -2) = -2`.
- **i = 1 (val 1):** `cur < 0`, so reset `cur = 0` — `cur = 0 + 1 = 1` — `max = max(1, -2) = 1`.
- **i = 2 (val -3):** `cur` is `1` (keep it) — `cur = 1 + (-3) = -2` — `max` stays `1`.
- **i = 3 (val 4):** `cur < 0`, so reset `cur = 0` — `cur = 0 + 4 = 4` — `max = max(4, 1) = 4`.
- **i = 4 (val -1):** `cur` is `4` (keep it) — `cur = 4 + (-1) = 3` — `max` stays `4`.
- **i = 5 (val 2):** `cur` is `3` (keep it) — `cur = 3 + 2 = 5` — `max = max(5, 4) = 5`.
- **i = 6 (val 1):** `cur` is `5` (keep it) — `cur = 5 + 1 = 6` — `max = max(6, 5) = 6`.
- **i = 7 (val -5):** `cur` is `6` (keep it) — `cur = 6 + (-5) = 1` — `max` stays `6`.
- **i = 8 (val 4):** `cur` is `1` (keep it) — `cur = 1 + 4 = 5` — `max` stays `6`.
- **Final Output:** `6` (from subarray `[4, -1, 2, 1]`)

---

### Cheat Sheet Notes
- **Time Complexity:** O(n) — visits every element once in a single pass.
- **Space Complexity:** O(1) — uses only two integer variables (`cur` and `max`).
- **Key Trap:** Never initialize `max = 0` and never reset `cur = 0` *after* updating `max`. If the entire input consists of negative numbers like `[-5, -2, -9]`, resetting `cur` before updating `max` would falsely return `0` instead of the true answer `-2`.
