# LC 15 — 3Sum

**Pattern:** Two Pointers (Sorted Array)  
**Difficulty:** Medium  

---

### Core Idea
Sort the array first so numbers line up from smallest to largest. Then lock one number (`nums[i]`) at a time and use the **Two Pointers** technique on the remaining right side of the array to find two numbers that add up with `nums[i]` to make `0`. Sorting also lets us easily skip duplicate numbers and stop early once `nums[i]` becomes positive.

---

### Step-by-Step Logic
1. **Sort the array:** Arrange all numbers in ascending order so we can move pointers smartly and group duplicates side by side.
2. **Create the result list:** Prepare an empty list to collect every unique triplet that sums to `0`.
3. **Fix the first number (`i`) one by one:** Loop from the first element onward, **stopping early if `nums[i] > 0`** (since the array is sorted, three positive numbers can never add up to `0`).
4. **Skip duplicate first numbers:** Only run the pair search if `i` is `0` (very first element) or if `nums[i]` is different from the previous element (`nums[i - 1]`). This prevents generating the same triplet twice.
5. **Run Two Pointers (`twosum` helper) on the rest of the array:**
   - Place the left pointer (`l`) right after `i` (`i + 1`) and the right pointer (`r`) at the very end of the array.
   - While `l < r`, calculate the sum of the three numbers (`nums[i] + nums[l] + nums[r]`):
     - **If sum is less than 0:** We need a larger number, so move `l` one step right.
     - **If sum is greater than 0:** We need a smaller number, so move `r` one step left.
     - **If sum equals 0:** Save the triplet, move `l` one step right, move `r` one step left, and keep sliding `l` forward while it still equals the previous value (`nums[l] == nums[l - 1]`) so we do not add duplicate triplets.
6. **Return the result list:** Once the outer loop finishes, return all collected unique triplets.

---

### Quick Dry Run
**Input:** `[-1, 0, 1, 2, -1, -4]`
- **After sorting:** `[-4, -1, -1, 0, 1, 2]`
- **`i = 0` (`nums[0] = -4`):** `l = 1 (-1)`, `r = 5 (2)`
  - `-4 + (-1) + 2 = -3` (too small, `l++`)
  - `-4 + (-1) + 2 = -3` (too small, `l++`)
  - `-4 + 0 + 2 = -2` (too small, `l++`)
  - `-4 + 1 + 2 = -1` (too small, `l++` -> `l == r`, stop)
- **`i = 1` (`nums[1] = -1`):** `l = 2 (-1)`, `r = 5 (2)`
  - `-1 + (-1) + 2 = 0` -> **Save `[-1, -1, 2]`**, `l++` (to index 3), `r--` (to index 4).
  - Duplicate check: `nums[3] (0) != nums[2] (-1)`, no extra skip needed.
  - `-1 + 0 + 1 = 0` -> **Save `[-1, 0, 1]`**, `l++` (to index 4), `r--` (to index 3). Loop ends (`l >= r`).
- **`i = 2` (`nums[2] = -1`):** Same as `nums[1]` (`-1`), **skip** to avoid duplicate triplets.
- **`i = 3` (`nums[3] = 0`):** `l = 4 (1)`, `r = 5 (2)` -> `0 + 1 + 2 = 3` (too big, `r--` -> loop ends).
- **`i = 4` (`nums[4] = 1`):** `nums[i] > 0`, **outer loop stops early**.
- **Final Output:** `[[-1, -1, 2], [-1, 0, 1]]`

---

### Cheat Sheet Notes
- **Time Complexity:** O(n²) — sorting takes O(n log n), and for each element `i` we scan the remaining array in O(n).
- **Space Complexity:** O(1) extra space (or O(n) depending on Java's sorting implementation), not counting the output list.
- **Key Trap:** Both duplicate checks are required—skipping repeated `nums[i]` in the outer loop and skipping repeated `nums[l]` after finding a valid triplet in the inner loop. Also remember `nums[i] <= 0` so you do not waste time once values turn positive.
