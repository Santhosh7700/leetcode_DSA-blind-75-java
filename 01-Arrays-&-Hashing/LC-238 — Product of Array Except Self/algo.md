# LC 238 — Product of Array Except Self

**Pattern:** Arrays & Hashing (Prefix & Suffix Products)  
**Difficulty:** Medium  

---

### Core Idea
Since division is not allowed (and zeros would break division anyway), realize that for any index `i`, the product of all elements except `nums[i]` is simply **(product of everything to the left of `i`) × (product of everything to the right of `i`)**. We compute all left products in one forward pass and multiply them by all right products in one backward pass directly inside the answer array.

---

### Step-by-Step Logic
1. **Set up the answer array and running trackers:** Create an answer array of the same length as the input, fill every position with `1` (since `1` is the neutral identity for multiplication), and create two running product trackers (`pre` for left products and `post` for right products), both starting at `1`.
2. **Forward pass (build prefix/left products):** Loop from the second element (index `1`) to the last element (`n - 1`):
   - Multiply `pre` by the element immediately to the left (`nums[i - 1]`) so `pre` now holds the product of all numbers strictly before index `i`.
   - Store this `pre` value inside `ans[i]`. (Index `0` stays `1` because nothing exists to its left).
3. **Backward pass (multiply by suffix/right products):** Loop backward from the second-to-last element (index `n - 2`) down to the first element (`0`):
   - Multiply `post` by the element immediately to the right (`nums[i + 1]`) so `post` now holds the product of all numbers strictly after index `i`.
   - Multiply the existing left product already sitting in `ans[i]` by this new `post` right product, and save the combined result back into `ans[i]`.
4. **Return the answer:** Once both passes finish, every index holds `left_product * right_product`—return `ans`.

---

### Quick Dry Run
**Input:** `[1, 2, 3, 4]`
- **Start:** `ans = [1, 1, 1, 1]`, `pre = 1`, `post = 1`.
- **Forward Pass (Left Products):**
  - **i = 1:** `pre = 1 * 1 = 1` — `ans[1] = 1`
  - **i = 2:** `pre = 2 * 1 = 2` — `ans[2] = 2`
  - **i = 3:** `pre = 3 * 2 = 6` — `ans[3] = 6`
  - *After forward pass:* `ans = [1, 1, 2, 6]`
- **Backward Pass (Right Products):**
  - **i = 2:** `post = 1 * 4 = 4` — `ans[2] = 4 * 2 = 8`
  - **i = 1:** `post = 4 * 3 = 12` — `ans[1] = 12 * 1 = 12`
  - **i = 0:** `post = 12 * 2 = 24` — `ans[0] = 24 * 1 = 24`
- **Final Output:** `[24, 12, 8, 6]`

---

### Cheat Sheet Notes
- **Time Complexity:** O(n) — two linear passes over the array (one forward, one backward).
- **Space Complexity:** O(1) extra space — the problem states the output array does not count toward extra memory, and we only use two integer variables (`pre` and `post`).
- **Key Trap:** Do not solve this by multiplying all numbers together and dividing by `nums[i]`; interviewers forbid division specifically because a single `0` causes division-by-zero errors and two or more `0`s make every answer `0`. The prefix-suffix approach handles `0`s automatically with zero special cases.
