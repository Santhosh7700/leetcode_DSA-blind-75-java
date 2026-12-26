# LC 55 — Jump Game

**Pattern:** Greedy (Backward Goalpost Shift)  
**Difficulty:** Medium  

---

### Core Idea
Instead of trying every possible jump forward from the start (which branches into too many combinations), work **backward from the finish line**. Set your goal (`f`) at the very last index. As you step backward, whenever you find an index that can jump far enough to reach or pass your current goal, shift the goal closer to that index. If you manage to pull the goal all the way back to index `0`, the end is reachable.

---

### Step-by-Step Logic
1. **Set the initial finish line:** Find the length of the array (`n`) and place the goal pointer (`f`) at the very last index (`n - 1`).
2. **Walk backward through the array:** Loop `i` from the second-to-last index (`n - 2`) down to the start (`0`):
   - **Check if index `i` can reach the goal:** Add the jump length at this index to its position (`nums[i] + i`). If this sum is greater than or equal to the current goal `f`, it means standing at `i` lets you reach the finish line.
   - **Pull the goalpost closer:** Update `f = i` so the new target is simply reaching this closer index `i`.
3. **Check if the start is reachable:** After the loop finishes, check whether the goal `f` made it all the way back to index `0`. If `f == 0`, return `true`; otherwise, return `false`.

---

### Quick Dry Run
**Input:** `nums = [2, 3, 1, 1, 4]`
- **Start:** `n = 5`, goal `f = 4`.
- **`i = 3` (val 1):** `1 + 3 = 4 >= 4` → shift goal `f = 3`.
- **`i = 2` (val 1):** `1 + 2 = 3 >= 3` → shift goal `f = 2`.
- **`i = 1` (val 3):** `3 + 1 = 4 >= 2` → shift goal `f = 1`.
- **`i = 0` (val 2):** `2 + 0 = 2 >= 1` → shift goal `f = 0`.
- **Final Check:** `f == 0` → **Return `true`**.

---

### Cheat Sheet Notes
- **Time Complexity:** O(n) — single backward pass through the array.
- **Space Complexity:** O(1) — uses only two integer variables (`n` and `f`).
- **Key Trap:** Do not confuse `nums[i]` (the maximum jump length) with an exact jump requirement. Because you can jump *up to* `nums[i]` steps, checking `nums[i] + i >= f` (greater than or equal to, not just `==`) ensures you correctly count positions that can jump past the goal as well as land right on it.
