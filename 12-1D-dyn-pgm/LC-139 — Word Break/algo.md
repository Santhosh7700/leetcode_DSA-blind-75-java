# LC 139 — Word Break

**Pattern:** 1D Dynamic Programming (Prefix Segmentation)  
**Difficulty:** Medium  

---

### Core Idea
A string can be segmented into dictionary words up to index `i` if there is some earlier split point `j` where:
1. The prefix **before** `j` can already be validly segmented (`dp[j]` is `true`), **and**
2. The remaining substring from `j` to `i` exists inside the dictionary.

Store the dictionary inside a `HashSet` for instant O(1) word lookups, and build a boolean `dp` array from left to right so you reuse already-solved prefix checks instead of repeating work.

---

### Step-by-Step Logic
1. **Create the DP array and fast dictionary lookup:**
   - Make a boolean array `dp` of size `s.length() + 1`, where `dp[i]` means the prefix of length `i` (characters `0` up to `i - 1`) can be cleanly split into dictionary words.
   - Convert `wordDict` into a `HashSet` (`ws`) so checking whether a substring is a valid word takes constant time instead of scanning the entire list every time.
2. **Set the base case:** Mark `dp[0] = true`, representing an empty prefix (always valid and acts as the anchor when the very first word starts at index `0`).
3. **Check every prefix length from `1` up to the full string length:**
   - For each ending position `i`, loop a split point `j` **backward** from `i - 1` down to `0`.
   - At each split point `j`, check two conditions together:
     - **Is the left part valid?** (`dp[j]` is `true`)
     - **Is the right piece a dictionary word?** (`ws.contains(s.substring(j, i))`)
   - **If BOTH are true:** Mark `dp[i] = true` and immediately `break` out of the inner loop—finding just one valid split is enough to confirm prefix `i` works.
4. **Return the final answer:** Once the outer loop finishes, return `dp[s.length()]`, which tells you whether the entire string can be segmented.

---

### Quick Dry Run
**Input:** `s = "leetcode"`, `wordDict = ["leet", "code"]`
- **Start:** `dp = [true, false, false, false, false, false, false, false, false]`.
- **`i = 1, 2, 3`:** No prefix matches `"leet"` or `"code"` — `dp[1..3]` stay `false`.
- **`i = 4` (`"leet"`):**
  - `j = 0`: `dp[0]` is `true` AND `s.substring(0, 4)` (`"leet"`) is in `ws` → mark `dp[4] = true` and break.
- **`i = 5, 6, 7`:** No valid split produces a dictionary word — `dp[5..7]` stay `false`.
- **`i = 8` (`"leetcode"`):**
  - `j = 4`: `dp[4]` is `true` AND `s.substring(4, 8)` (`"code"`) is in `ws` → mark `dp[8] = true` and break.
- **Final Output:** `dp[8]` = **`true`**

---

### Cheat Sheet Notes
- **Time Complexity:** O(n²) — nested loops over `i` and `j`, with substring slicing (O(n) inside `substring` makes worst-case O(n³) overall depending on string length).
- **Space Complexity:** O(n + k) — boolean `dp` array of size `n + 1`, plus the `HashSet` holding `k` dictionary characters.
- **Key Trap:** Checking `dp[j]` **before** calling `ws.contains(s.substring(j, i))` is a huge performance win—Java's short-circuit `&&` skips slicing and hashing substrings whenever the prefix before `j` isn't even valid. Also remember `substring(j, i)` is inclusive of `j` and exclusive of `i`, which is why the `dp` array needs size `s.length() + 1`.
