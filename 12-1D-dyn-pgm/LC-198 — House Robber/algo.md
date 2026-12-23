# LC 198 — House Robber

**Pattern:** 1D Dynamic Programming (Rolling Variables)  
**Difficulty:** Medium  

---

### Core Idea
Since you cannot rob two adjacent houses, at every house `i` you have exactly two choices:
1. **Rob the current house:** Add its money to the best total from **two houses back** (`r1 + nums[i]`).
2. **Skip the current house:** Keep the best total from **the previous house** (`r2`).

Take whichever choice gives more money. Because each decision only looks back at the last two houses, you do not need a DP array—just two rolling variables (`r1` and `r2`).

---

### Step-by-Step Logic
1. **Initialize rolling trackers:** Start `r1 = 0` (best total up to two houses ago), `r2 = 0` (best total up to the previous house), and `max = 0` (best total at the current house).
2. **Walk through every house from left to right:**
   - **Make the rob-or-skip decision:** Compare robbing this house (`r1 + nums[i]`) against skipping it (`r2`), and save the larger value into `max`.
   - **Slide the two trackers one step forward:** Shift `r1` to become the old `r2`, and update `r2` to become the newly calculated `max`, preparing both variables for the next house.
3. **Return the final answer:** Once every house has been evaluated, return `max`.

---

### Quick Dry Run
**Input:** `nums = [2, 7, 9, 3, 1]`
- **Start:** `r1 = 0`, `r2 = 0`, `max = 0`.
- **House 0 (val 2):** `max = max(0 + 2, 0) = 2` | Shift: `r1 = 0`, `r2 = 2`.
- **House 1 (val 7):** `max = max(0 + 7, 2) = 7` | Shift: `r1 = 2`, `r2 = 7`.
- **House 2 (val 9):** `max = max(2 + 9, 7) = 11` | Shift: `r1 = 7`, `r2 = 11`.
- **House 3 (val 3):** `max = max(7 + 3, 11) = 11` | Shift: `r1 = 11`, `r2 = 11`.
- **House 4 (val 1):** `max = max(11 + 1, 11) = 12` | Shift: `r1 = 11`, `r2 = 12`.
- **Final Output:** `12` (robbing houses with `2 + 9 + 1`)

---

### Cheat Sheet Notes
- **Time Complexity:** O(n) — single linear pass through the array.
- **Space Complexity:** O(1) — uses only three integer variables (`r1`, `r2`, `max`) instead of an O(n) DP array.
- **Key Trap:** Shift the variables in the right order—update `r1 = r2` **before** updating `r2 = max`. Swapping those two lines overwrites `r2` too early and breaks the entire calculation.
