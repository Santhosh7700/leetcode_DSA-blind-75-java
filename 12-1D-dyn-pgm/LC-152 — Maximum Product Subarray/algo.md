# LC 152 — Maximum Product Subarray

**Pattern:** 1D Dynamic Programming (Running Min & Max Tracking)  
**Difficulty:** Medium  

---

### Core Idea
Unlike subarray sum, multiplication has a twist: multiplying two negative numbers turns a huge negative product into a huge positive product, while hitting a `0` wipes the running product out. Because of this sign flip, tracking only the maximum product isn't enough—we must track **both** the largest positive product (`max`) and the smallest (most negative) product (`min`) ending at each position.

---

### Step-by-Step Logic
1. **Initialize tracking variables:** Set `min`, `max`, and the overall best `ans` all equal to the very first element of the array (index `0`), because a single element itself is a valid subarray.
2. **Scan through the remaining elements one by one** starting from index `1` to the end of the array:
   - **Compute the three possible product candidates at the current index:**
     - **Candidate 1 (`x`):** Start a brand-new subarray right at the current number (`nums[i]`), abandoning whatever came before (essential when recovering right after a `0`).
     - **Candidate 2 (`y`):** Extend the previous minimum product streak (`nums[i] * min`), which turns into a big positive number if both `nums[i]` and `min` are negative.
     - **Candidate 3 (`z`):** Extend the previous maximum product streak (`nums[i] * max`), which continues growing when `nums[i]` is positive.
   - **Update the new `min` and `max` ending here:** Set `min` to the smallest of those three candidates (`x`, `y`, `z`) and `max` to the largest of those three candidates.
   - **Update the global best answer:** Compare the new `max` ending at this position with the overall `ans` seen so far, and keep whichever is larger.
3. **Return the final answer:** Once every element has been processed, return `ans`.

---

### Quick Dry Run
**Input:** `[2, 3, -2, 4]`
- **Start (index 0, value 2):** `min = 2`, `max = 2`, `ans = 2`.
- **Index 1 (value 3):** Candidates are `3`, `3 * 2 = 6`, `3 * 2 = 6`.
  - `min = 3`, `max = 6`, `ans = max(2, 6) = 6`.
- **Index 2 (value -2):** Candidates are `-2`, `-2 * 3 = -6`, `-2 * 6 = -12`.
  - `min = -12`, `max = -2`, `ans` stays `6`.
- **Index 3 (value 4):** Candidates are `4`, `4 * (-12) = -48`, `4 * (-2) = -8`.
  - `min = -48`, `max = 4`, `ans` stays `6`.
- **Final Output:** `6` (from subarray `[2, 3]`)

---

### Cheat Sheet Notes
- **Time Complexity:** O(n) — single linear pass through the array with constant work at each step.
- **Space Complexity:** O(1) — uses only fixed integer variables instead of a full DP array.
- **Key Trap:** Always compute both products (`nums[i] * min` and `nums[i] * max`) into temporary variables *before* overwriting `min` and `max`. If you update `min` first and immediately use that overwritten `min` to calculate `max`, you will corrupt the calculation.
