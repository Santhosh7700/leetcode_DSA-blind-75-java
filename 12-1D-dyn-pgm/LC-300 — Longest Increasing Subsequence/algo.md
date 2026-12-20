# LC 300 — Longest Increasing Subsequence

**Pattern:** 1D Dynamic Programming (Bottom-Up Subsequence)  
**Difficulty:** Medium  

---

### Core Idea
A strictly increasing subsequence does not have to be contiguous—you can skip elements in between. To find the longest one ending at any position `i`, look back at every earlier position `j` (`0` to `i - 1`). If `nums[i]` is strictly greater than `nums[j]`, you can legally attach `nums[i]` onto the end of the best increasing subsequence that ended at `j`, giving a length of `arr[j] + 1`. Keep track of the maximum length found across the entire array.

---

### Step-by-Step Logic
1. **Set up the DP tracking array:** Create an array `arr` of the same length as `nums`, where `arr[i]` represents the length of the longest increasing subsequence that **ends at index `i`**.
2. **Fill with the baseline value `1`:** Every single element on its own is automatically an increasing subsequence of length `1`, so fill `arr` with `1`s and initialize your overall `max` tracker to `1`.
3. **Evaluate every position from left to right:** Start the outer loop `i` from index `1` up to the end of the array (`n - 1`):
   - **Look back at all previous elements:** Start an inner loop `j` from index `0` up to `i - 1`.
   - **Check if we can extend an earlier sequence:** Check whether `nums[i] > nums[j]` (strictly increasing).
     - **If YES:** Attaching `nums[i]` to the sequence ending at `j` produces a sequence of length `arr[j] + 1`. Update `arr[i]` to keep whichever is larger between its current value and `arr[j] + 1`.
     - **Update the global best:** Compare the newly updated `arr[i]` against `max`, and keep whichever is larger.
4. **Return the final answer:** Once both loops finish, return `max`.

---

### Quick Dry Run
**Input:** `nums = [10, 9, 2, 5, 3, 7, 101, 18]`
- **Start:** `arr = [1, 1, 1, 1, 1, 1, 1, 1]`, `max = 1`.
- **`i = 1` (val 9):** Neither `10` is smaller than `9` — `arr[1]` stays `1`.
- **`i = 2` (val 2):** Neither `10, 9` is smaller than `2` — `arr[2]` stays `1`.
- **`i = 3` (val 5):** `2 < 5` (`arr[2] + 1 = 2`) — `arr[3] = 2`, `max = 2`.
- **`i = 4` (val 3):** `2 < 3` (`arr[2] + 1 = 2`) — `arr[4] = 2`, `max = 2`.
- **`i = 5` (val 7):** Smaller elements are `2 (1)`, `5 (2)`, `3 (2)`. Best is `2 + 1 = 3` — `arr[5] = 3`, `max = 3`.
- **`i = 6` (val 101):** Best smaller element is `7 (3)`. Gives `3 + 1 = 4` — `arr[6] = 4`, `max = 4`.
- **`i = 7` (val 18):** Best smaller element is `7 (3)`. Gives `3 + 1 = 4` — `arr[7] = 4`, `max = 4`.
- **Final Output:** `4` (e.g., `[2, 3, 7, 101]` or `[2, 5, 7, 18]`)

---

### Cheat Sheet Notes
- **Time Complexity:** O(n²) — two nested loops check every earlier element `j` for each index `i`. *(Note: An O(n log n) Patience Sorting / Binary Search follow-up exists if an interviewer asks to optimize further).*
- **Space Complexity:** O(n) — stores one 1D DP array of size `n`.
- **Key Trap:** Do not return `arr[n - 1]` at the end! The longest increasing subsequence does **not** have to end at the very last element of the array (e.g., if the last element is a small number like `1`). Tracking a separate global `max` solves this cleanly.
