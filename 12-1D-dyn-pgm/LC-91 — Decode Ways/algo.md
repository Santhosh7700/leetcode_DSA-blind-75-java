# LC 91 — Decode Ways

**Pattern:** 1D Dynamic Programming (Rolling Variables)  
**Difficulty:** Medium  

---

### Core Idea
Every digit in the string can potentially be decoded in two ways:
1. **As a single digit (`1`–`9`):** Always valid unless the digit is `0`. Adds all decoding ways from **one step back** (`one`).
2. **As a two-digit number (`10`–`26`):** Valid only when the current digit combined with the previous digit falls between `10` and `26`. Adds all decoding ways from **two steps back** (`two`).

Because each position only depends on the previous two counts, we can track everything with just two rolling variables instead of a full DP array.

---

### Step-by-Step Logic
1. **Reject invalid starting strings:** Check the very first character of the string. If it is `0`, no valid decoding exists (since no letter maps to `0` or starts with `0`), so return `0` immediately.
2. **Initialize the two rolling trackers:** Set `one = 1` (number of ways to decode up to the previous character) and `two = 1` (number of ways to decode up to two characters ago, representing the empty prefix anchor).
3. **Scan through the string from the second character (`index 1`) to the end:**
   - **Start a fresh counter for the current position:** Set `cur = 0`.
   - **Check the single-digit choice:** If the current character is **not** `0`, it can stand alone as a letter (`1`–`9`). Set `cur` equal to `one` (carrying forward all valid ways from the previous character).
   - **Check the two-digit choice:** Combine the previous character and the current character into a two-digit number. If that value is between `10` and `26` inclusive, it forms a valid letter (`J`–`Z`). Add `two` (all valid ways from before that two-digit pair) to `cur`.
   - **Slide the trackers forward:** Update `two` to hold the old `one`, and update `one` to hold the newly calculated `cur`.
4. **Return the final answer:** Once the loop reaches the end of the string, `one` holds the total number of ways to decode the entire message—return `one`.

---

### Quick Dry Run
**Input:** `s = "226"`
- **Start:** First char is `'2'` (not `'0'`). `one = 1`, `two = 1`.
- **`i = 1` (char `'2'`):**
  - Single digit `'2'` (valid, not `'0'`): `cur = one = 1`.
  - Two-digit pair `"22"` (between `10` and `26`): `cur = 1 + two = 1 + 1 = 2`.
  - Shift trackers: `two = 1`, `one = 2`.
- **`i = 2` (char `'6'`):**
  - Single digit `'6'` (valid, not `'0'`): `cur = one = 2`.
  - Two-digit pair `"26"` (between `10` and `26`): `cur = 2 + two = 2 + 1 = 3`.
  - Shift trackers: `two = 2`, `one = 3`.
- **Final Output:** `one = 3` (decodings: `"BBF"`, `"BZ"`, `"VF"`)

---

### Cheat Sheet Notes
- **Time Complexity:** O(n) — single linear pass through the string.
- **Space Complexity:** O(1) — uses only three integer variables (`one`, `two`, `cur`) instead of an O(n) DP array.
- **Key Trap:** Leading zeros and invalid zeros (`"06"`, `"30"`, `"100"`) must never be decoded as a single digit or combined outside `10`–`26`. Initializing `cur = 0` at the start of every loop iteration handles impossible zeros cleanly—for example, on `"30"`, both checks fail, leaving `cur = 0` and carrying `0` forward as the answer.
