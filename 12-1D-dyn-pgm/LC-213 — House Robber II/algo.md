# LC 213 — House Robber II

**Pattern:** 1D Dynamic Programming (Circular Array Split)  
**Difficulty:** Medium  

---

### Core Idea
Because the houses are arranged in a **circle**, the very first house and the very last house are now neighbors—so you cannot rob both of them. To break the circle into a standard line (just like House Robber I), solve the problem **twice** and take the larger result:
1. **Scenario 1:** Exclude the **last** house (consider only indices `0` to `n - 2`).
2. **Scenario 2:** Exclude the **first** house (consider only indices `1` to `n - 1`).

---

### Step-by-Step Logic
1. **Handle the single-house base case:** If there is only `1` house in the array (`nums.length == 1`), return its value immediately (since the loop ranges would otherwise be empty).
2. **Initialize rolling trackers:** Start `r1 = 0`, `r2 = 0`, `max1 = 0` (for Scenario 1), and `max2 = 0` (for Scenario 2).
3. **Pass 1 — Rob from index `0` to `n - 2` (skip the last house):**
   - At each house `i`, decide between robbing it (`r1 + nums[i]`) or skipping it (`r2`), saving the larger value in `max1`.
   - Slide the trackers forward: set `r1 = r2`, then set `r2 = max1`.
4. **Reset the rolling trackers:** Set `r1 = 0` and `r2 = 0` back to zero so Scenario 2 starts completely fresh.
5. **Pass 2 — Rob from index `1` to `n - 1` (skip the first house):**
   - At each house `i`, decide between robbing it (`r1 + nums[i]`) or skipping it (`r2`), saving the larger value in `max2`.
   - Slide the trackers forward: set `r1 = r2`, then set `r2 = max2`.
6. **Return the final answer:** Return whichever scenario yielded more money (`Math.max(max1, max2)`).

---

### Quick Dry Run
**Input:** `nums = [2, 3, 2]`
- **Pass 1 (indices `0` to `1` → `[2, 3]`):**
  - House 0 (val 2): `max1 = max(0 + 2, 0) = 2` | `r1 = 0`, `r2 = 2`.
  - House 1 (val 3): `max1 = max(0 + 3, 2) = 3` | `r1 = 2`, `r2 = 3`.
- **Reset:** `r1 = 0`, `r2 = 0`.
- **Pass 2 (indices `1` to `2` → `[3, 2]`):**
  - House 1 (val 3): `max2 = max(0 + 3, 0) = 3` | `r1 = 0`, `r2 = 3`.
  - House 2 (val 2): `max2 = max(0 + 2, 3) = 3` | `r1 = 3`, `r2 = 3`.
- **Final Output:** `max(3, 3)` = **`3`**

---

### Cheat Sheet Notes
- **Time Complexity:** O(n) — two linear passes over `n - 1` elements each.
- **Space Complexity:** O(1) — uses only fixed integer variables (`r1`, `r2`, `max1`, `max2`).
- **Key Trap:** Do not forget the `if (nums.length == 1) return nums[0];` check at the top, and always remember to **reset `r1 = 0; r2 = 0;`** between the two loops—otherwise leftover values from Pass 1 will corrupt Pass 2.
