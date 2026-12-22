# LC 39 — Combination Sum

**Pattern:** Backtracking (Unbounded Include / Exclude Decision Tree)  
**Difficulty:** Medium  

---

### Core Idea
Explore every possible combination by building a candidate list (`com`) step by step and subtracting each chosen number from the remaining `target`. Because each number can be **reused unlimited times**, the recursive call passes the **same index `i`** (instead of `i + 1`). Starting the loop at `st` prevents generating duplicate combinations in different orders (like `[2, 3]` and `[3, 2]`). Whenever a choice hits or overshoots zero, undo the last addition (**backtrack**) and try the next candidate.

---

### Step-by-Step Logic
1. **Set up tracking lists and kick off recursion:** Create the final result list (`res`) to store all valid combinations and a temporary working list (`com`) to build the current combination. Call the recursive helper `backt` starting with the full `target` and starting index `0`.
2. **Base cases inside the recursive helper:**
   - **Exact hit (`t == 0`):** The current combination adds up perfectly to the target. Save a **fresh copy** of `com` (`new ArrayList<>(com)`) into `res`.
   - **Overshoot (`t < 0`):** The sum went past the target. Stop exploring this path immediately and return to the previous step.
3. **Explore choices from index `st` to the end of `cand`:**
   - **Choose:** Add the current candidate `cand[i]` into the temporary list `com`.
   - **Explore:** Recursively call `backt` with the reduced target (`t - cand[i]`) and the **same index `i`** so this candidate can be picked again if needed.
   - **Undo (Backtrack):** Remove the last element added to `com` so the list returns to its clean state before the loop tries the next candidate `i + 1`.
4. **Return the final answer:** Once all branches finish exploring, return `res`.

---

### Quick Dry Run
**Input:** `candidates = [2, 3, 6, 7]`, `target = 7`
- Start at `st = 0`, `t = 7`, `com = []`.
- Pick `2` → `com = [2]`, `t = 5`
  - Pick `2` → `com = [2, 2]`, `t = 3`
    - Pick `2` → `com = [2, 2, 2]`, `t = 1`
      - Pick `2` → `com = [2, 2, 2, 2]`, `t = -1` (overshoot, backtrack!)
      - Remaining `3, 6, 7` all overshoot, backtrack!
    - Pick `3` → `com = [2, 2, 3]`, `t = 0` → **Save `[2, 2, 3]`**, backtrack!
  - Pick `3` → `com = [2, 3]`, `t = 2` (further choices overshoot, backtrack!)
- Move `i` to `3` (`cand[3] = 7`) → `com = [7]`, `t = 0` → **Save `[7]`**, backtrack!
- **Final Output:** `[[2, 2, 3], [7]]`

---

### Cheat Sheet Notes
- **Time Complexity:** O(n^(T/M)) — where `n` is the number of candidates, `T` is the target, and `M` is the smallest candidate value (maximum depth of the recursion tree).
- **Space Complexity:** O(T/M) — maximum depth of the recursion call stack and temporary list `com` (excluding the output list `res`).
- **Key Trap:** Always save a **copy** with `res.add(new ArrayList<>(com))`, never `res.add(com)`. If you add `com` directly, later backtracking calls will modify and empty that exact same list reference, leaving `res` full of empty lists `[[], []]`. Also note that adding a `return;` inside `if (t == 0)` avoids unnecessarily looping over remaining elements once zero is already hit.
