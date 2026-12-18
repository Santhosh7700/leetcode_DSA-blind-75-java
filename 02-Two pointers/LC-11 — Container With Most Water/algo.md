# LC 11 — Container With Most Water

**Pattern:** Two Pointers (Shrinking Window)  
**Difficulty:** Medium  

---

### Core Idea
The water held between any two vertical lines is limited by the **shorter line** (`height = min(left, right)`) multiplied by the **distance between them** (`width = right - left`). Start at the widest possible container (both ends of the array). To have any chance of finding a larger area as the width shrinks inward, always move the pointer pointing to the **shorter line**—because moving the taller line can only keep the height the same or make it worse while strictly shrinking the width.

---

### Step-by-Step Logic
1. **Place pointers at the widest ends:** Set the left pointer (`l`) at index `0` and the right pointer (`r`) at the last index (`n - 1`). Initialize `max` (overall largest area) and `area` (current area) to `0`.
2. **Loop while the two pointers have not met (`l < r`):**
   - **Measure the width:** Calculate the horizontal distance between the two lines (`w = r - l`).
   - **Calculate area and move the shorter wall:**
     - **If the left line is shorter (`h[l] < h[r]`):** The water level is capped by `h[l]`, so calculate `area = w * h[l]`. Move the left pointer one step right (`l++`) to search for a taller line.
     - **Otherwise (the right line is shorter or equal):** The water level is capped by `h[r]`, so calculate `area = w * h[r]`. Move the right pointer one step left (`r--`) to search for a taller line.
   - **Update the maximum area:** Compare the current `area` with `max`, keeping whichever is larger.
3. **Return the final answer:** Once the pointers meet and the loop ends, return `max`.

---

### Quick Dry Run
**Input:** `h = [1, 8, 6, 2, 5, 4, 8, 3, 7]`
- **Start:** `l = 0 (1)`, `r = 8 (7)`, `max = 0`.
- **Step 1:** `w = 8 - 0 = 8`. Since `1 < 7`, `area = 8 * 1 = 8`, `l++` (to 1). `max = 8`.
- **Step 2:** `w = 8 - 1 = 7`. Since `8 >= 7`, `area = 7 * 7 = 49`, `r--` (to 7). `max = 49`.
- **Step 3:** `w = 7 - 1 = 6`. Since `8 >= 3`, `area = 6 * 3 = 18`, `r--` (to 6). `max` stays `49`.
- **Step 4:** `w = 6 - 1 = 5`. Since `8 >= 8`, `area = 5 * 8 = 40`, `r--` (to 5). `max` stays `49`.
- **Remaining steps** continue shrinking width with smaller heights, none beating `49`.
- **Final Output:** `49`

---

### Cheat Sheet Notes
- **Time Complexity:** O(n) — each element is visited at most once as the two pointers move inward.
- **Space Complexity:** O(1) — uses only a few integer variables.
- **Key Trap:** Never move the taller pointer inward. If you move the taller wall, the width decreases by 1 and the height is *still* capped by the shorter wall (or an even shorter one), guaranteeing the area cannot increase.
