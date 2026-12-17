# LC 153 — Find Minimum in Rotated Sorted Array

**Pattern:** Binary Search (Rotated Sorted Array)  
**Difficulty:** Medium  

---

### Core Idea
When a sorted array is rotated, splitting it at the middle guarantees that **at least one half is still strictly sorted**. You can record the smallest element of whichever half is sorted (its leftmost element) and immediately discard that entire half to keep searching the unsorted half—where the rotation drop (and true minimum) hides.

---

### Step-by-Step Logic
1. **Set up pointers and base check:** Place the left pointer (`l`) at the start of the array (`0`), the right pointer (`r`) at the end (`n - 1`), and initialize `ans` to the very first element. If the array has only one element, return it immediately.
2. **Loop while the search window is valid (`l <= r`):**
   - **Quick sorted-window check:** If the element at the left pointer is strictly less than the element at the right pointer, the entire current window is already in sorted order—update `ans` with the left pointer's value if it is smaller.
   - **Find the midpoint safely:** Calculate `mid` using `l + (r - l) / 2` to avoid integer overflow, and compare `nums[mid]` with `ans`, updating `ans` if `nums[mid]` is smaller.
   - **Decide which half to discard:**
     - **If the left half is sorted (`nums[l] <= nums[mid]`):** The minimum of this left half is `nums[l]` (which has already been checked or will be smaller than/equal to `nums[mid]`). Move `l` to `mid + 1` to search the right half.
     - **Otherwise (the right half is sorted):** The rotation point and potential minimum lie to the left of `mid`. Move `r` to `mid - 1` to search the left half.
3. **Return the final answer:** Once the pointers cross and the loop ends, return `ans`.

---

### Quick Dry Run
**Input:** `[3, 4, 5, 1, 2]`
- **Start:** `l = 0`, `r = 4`, `ans = 3`.
- **Iteration 1:** `nums[0] = 3`, `nums[4] = 2` (not `< 2`). `mid = 2` (`nums[2] = 5`). `ans = min(3, 5) = 3`.
  - Since `nums[0] <= nums[2]` (`3 <= 5`), the left half is sorted. Move `l = 2 + 1 = 3`.
- **Iteration 2:** `l = 3`, `r = 4`. `nums[3] = 1 < nums[4] = 2` (sorted window!) — update `ans = min(3, 1) = 1`.
  - `mid = 3` (`nums[3] = 1`). `ans = min(1, 1) = 1`.
  - Since `nums[3] <= nums[3]` (`1 <= 1`), move `l = 3 + 1 = 4`.
- **Iteration 3:** `l = 4`, `r = 4`. `mid = 4` (`nums[4] = 2`). `ans` stays `1`.
  - Since `nums[4] <= nums[4]`, move `l = 5`. Loop ends (`l > r`).
- **Final Output:** `1`

---

### Cheat Sheet Notes
- **Time Complexity:** O(log n) — halves the search space in every iteration.
- **Space Complexity:** O(1) — uses only a few integer pointers.
- **Key Trap:** Use `nums[l] <= nums[mid]` (less than **or equal to**) rather than strictly `<`. When the window shrinks down to 1 or 2 elements, `l` and `mid` land on the same index; using `<=` ensures you still advance `l = mid + 1` cleanly instead of going the wrong way.
