# LC 33 — Search in Rotated Sorted Array

**Pattern:** Binary Search (Rotated Sorted Array)  
**Difficulty:** Medium  

---

### Core Idea
Even though the sorted array is rotated at an unknown pivot, cutting it in half at `mid` guarantees that **at least one half is still strictly sorted**. By identifying which half is sorted first, you can instantly check whether your target falls inside that clean sorted range—if it does, search inside it; if it doesn't, throw that half away and search the other half.

---

### Step-by-Step Logic
1. **Set up search boundaries:** Place the left pointer (`l`) at index `0` and the right pointer (`r`) at the last index (`n - 1`).
2. **Loop while the search window is valid (`l <= r`):**
   - **Check the midpoint:** Calculate `mid` between `l` and `r`. If the element at `mid` equals your target `t`, return `mid` immediately.
   - **Case 1 — The left half is sorted (`nums[l] <= nums[mid]`):**
     - Check if the target lies **outside** this sorted left range (meaning `t` is smaller than `nums[l]` OR larger than `nums[mid]`).
     - If it is outside, discard the entire left half by moving `l` to `mid + 1`.
     - Otherwise, the target must be inside this left half, so discard the right half by moving `r` to `mid - 1`.
   - **Case 2 — The right half is sorted (otherwise):**
     - Check if the target lies **outside** this sorted right range (meaning `t` is smaller than `nums[mid]` OR larger than `nums[r]`).
     - If it is outside, discard the entire right half by moving `r` to `mid - 1`.
     - Otherwise, the target must be inside this right half, so discard the left half by moving `l` to `mid + 1`.
3. **Target not found:** If the pointers cross and the loop ends without finding `t`, return `-1`.

---

### Quick Dry Run
**Input:** `[4, 5, 6, 7, 0, 1, 2]`, Target = `0`
- **Start:** `l = 0`, `r = 6`.
- **Iteration 1:** `mid = 3` (`nums[3] = 7`). Not equal to `0`.
  - Left half check: `nums[0] = 4 <= nums[3] = 7` (left half `[4, 5, 6, 7]` is sorted).
  - Is `0` outside `[4, 7]`? Yes (`0 < 4`). Discard left half — move `l = 3 + 1 = 4`.
- **Iteration 2:** `l = 4`, `r = 6`, `mid = 5` (`nums[5] = 1`). Not equal to `0`.
  - Left half check: `nums[4] = 0 <= nums[5] = 1` (left half `[0, 1]` is sorted).
  - Is `0` outside `[0, 1]`? No. Search inside left half — move `r = 5 - 1 = 4`.
- **Iteration 3:** `l = 4`, `r = 4`, `mid = 4` (`nums[4] = 0`). Matches target! **Return `4`**.

---

### Cheat Sheet Notes
- **Time Complexity:** O(log n) — eliminates half of the remaining search space in every step.
- **Space Complexity:** O(1) — uses only integer pointer variables.
- **Key Trap:** Use `nums[l] <= nums[mid]` (with `<=`, not just `<`). When the window narrows down to 2 elements, `l` and `mid` point to the exact same index; using `<=` ensures the left-half branch handles it properly and shifts the pointer to the remaining element instead of taking the wrong branch.
