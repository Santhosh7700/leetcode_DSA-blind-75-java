# LC 322 — Coin Change

**Pattern:** 1D Dynamic Programming (Bottom-Up Unbounded Knapsack)  
**Difficulty:** Medium  

---

### Core Idea
A greedy approach (always picking the largest coin first) fails for cases like coins `[1, 3, 4]` and amount `6` (greedy gives `4 + 1 + 1` = 3 coins, while optimal is `3 + 3` = 2 coins). Instead, build the answer bottom-up from amount `0` up to the target `amount`. For every intermediate amount `i`, try subtracting each available coin and check whether using that coin plus the already-solved answer for the remaining amount gives a smaller total coin count.

---

### Step-by-Step Logic
1. **Create the DP tracking table:** Make an array `amt` of size `amount + 1`, where `amt[i]` represents the minimum number of coins needed to build amount `i`.
2. **Fill with an impossible placeholder value:** Fill every slot with `amount + 1` (since even using only `1`-unit coins, you would never need more than `amount` coins). This acts as "infinity" to mark amounts that cannot yet be formed.
3. **Set the base case:** Set `amt[0] = 0`, because it takes `0` coins to make an amount of `0`.
4. **Solve every amount from `1` up to `amount`:**
   - For each current amount `i`, loop through every coin denomination in `coins`:
     - **Check if the coin fits:** Only try a coin if the current amount `i` is greater than or equal to that coin's value (`i >= coins[j]`).
     - **Update the minimum coin count:** If we use this coin, the total coins needed would be `1` (for the coin itself) plus the best answer already stored for the leftover amount (`amt[i - coins[j]]`). Keep whichever is smaller between the current `amt[i]` and `amt[i - coins[j]] + 1`.
5. **Return the final answer:** After filling the table up to `amount`, check `amt[amount]`. If it is strictly less than the placeholder `amount + 1`, return `amt[amount]`. Otherwise, no combination of coins could form the target amount—return `-1`.

---

### Quick Dry Run
**Input:** `coins = [1, 2, 5]`, `amount = 6`
- **Start:** `amt = [0, 7, 7, 7, 7, 7, 7]` (placeholder is `6 + 1 = 7`).
- **`i = 1`:** Using coin `1`: `amt[1] = min(7, amt[0] + 1) = 1`.
- **`i = 2`:** Using coin `1`: `amt[1] + 1 = 2`. Using coin `2`: `amt[0] + 1 = 1` — `amt[2] = 1`.
- **`i = 3`:** Coin `1` gives `amt[2] + 1 = 2`. Coin `2` gives `amt[1] + 1 = 2` — `amt[3] = 2`.
- **`i = 4`:** Coin `1` gives `amt[3] + 1 = 3`. Coin `2` gives `amt[2] + 1 = 2` — `amt[4] = 2`.
- **`i = 5`:** Coin `1` gives `amt[4] + 1 = 3`. Coin `2` gives `amt[3] + 1 = 3`. Coin `5` gives `amt[0] + 1 = 1` — `amt[5] = 1`.
- **`i = 6`:** Coin `1` gives `amt[5] + 1 = 2`. Coin `2` gives `amt[4] + 1 = 3`. Coin `5` gives `amt[1] + 1 = 2` — `amt[6] = 2`.
- **Check final slot:** `amt[6] = 2 < 7` — **Return `2`** (using `5 + 1`).

---

### Cheat Sheet Notes
- **Time Complexity:** O(amount × number of coins) — the outer loop runs `amount` times and the inner loop checks every coin.
- **Space Complexity:** O(amount) — stores one 1D array of length `amount + 1`.
- **Key Trap:** Do not fill the DP array with `Integer.MAX_VALUE`. Adding `+ 1` to `Integer.MAX_VALUE` inside `amt[i - coins[j]] + 1` causes an integer overflow and wraps around to a negative number (`-2147483648`), breaking `Math.min()`. Using `amount + 1` avoids overflow completely.
