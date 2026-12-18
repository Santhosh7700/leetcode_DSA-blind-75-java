# LC 70 — Climbing Stairs

**Pattern:** 1D Dynamic Programming (Fibonacci Sequence)  
**Difficulty:** Easy  

---

### Core Idea
To reach step `i`, your very last move must be either a **1-step jump** from step `i - 1` or a **2-step jump** from step `i - 2`. That means the total number of distinct ways to reach step `i` is simply the sum of the ways to reach the two steps right before it (`ways[i] = ways[i - 1] + ways[i - 2]`). Instead of storing an entire array, we only keep track of the last two values as we move upward.

---

### Step-by-Step Logic
1. **Handle the base case:** If there is only 1 step (`n == 1`), there is only `1` way to climb it, so return `1` immediately.
2. **Initialize the first two steps:** Set `one = 1` (the number of ways to reach step 1) and `two = 2` (the number of ways to reach step 2: either `1 + 1` or `2`).
3. **Build the answer upward from step 3 to step `n`:**
   - **Compute ways for the current step:** Add the previous two counts together (`t = one + two`).
   - **Slide the two trackers forward:** Shift `one` to hold what `two` used to hold, and update `two` to hold the newly calculated total `t`.
4. **Return the final answer:** Once the loop reaches step `n`, `two` holds the total number of distinct ways to reach the top—return `two`.

---

### Quick Dry Run
**Input:** `n = 5`
- **Start:** `one = 1` (ways for step 1), `two = 2` (ways for step 2).
- **Step 3 (`i = 3`):** `t = 1 + 2 = 3`. Shift forward: `one = 2`, `two = 3`.
- **Step 4 (`i = 4`):** `t = 2 + 3 = 5`. Shift forward: `one = 3`, `two = 5`.
- **Step 5 (`i = 5`):** `t = 3 + 5 = 8`. Shift forward: `one = 5`, `two = 8`.
- **Final Output:** `8`

---

### Cheat Sheet Notes
- **Time Complexity:** O(n) — computes each step once in a single loop from `3` to `n`.
- **Space Complexity:** O(1) — uses only three integer variables (`one`, `two`, `t`) instead of a full DP array.
- **Key Trap:** Do not solve this with plain recursion without memoization. Pure recursion recalculates the same steps repeatedly and explodes to O(2ⁿ) time complexity, causing a Time Limit Exceeded error on larger values of `n`.
