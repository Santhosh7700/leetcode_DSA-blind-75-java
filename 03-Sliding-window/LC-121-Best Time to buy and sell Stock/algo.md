# LC 121 — Best Time to Buy and Sell Stock

**Pattern:** Sliding Window / Greedy One-Pass  
**Difficulty:** Easy  

---

### Core Idea
To maximize profit, you must buy at the lowest price seen **before** the day you sell. As you move day by day through the prices, keep tracking the cheapest buying price encountered so far, and check how much profit you would make if you sold on the current day.

---

### Step-by-Step Logic
1. **Set initial tracking values:** Assume you buy the stock on the very first day (index 0), and set your initial maximum profit to 0 since no sale has happened yet.
2. **Walk through the remaining days one by one** starting from the second day (index 1) up to the last day:
   - **Check for a cheaper buying opportunity:** Compare today's price with your lowest recorded buying price so far. If today's price is lower, update your buying price to today's price—because any future selling day will yield a bigger profit using this cheaper purchase price.
   - **Calculate today's potential profit:** Subtract your lowest buying price so far from today's price to see what you would earn by selling today.
   - **Update the best profit:** Compare today's calculated profit against your overall best profit recorded so far. If today's profit is higher, update the overall best profit.
3. **Return the final answer:** Once every day has been checked, return the highest profit recorded (which stays 0 if prices only went downhill).

---

### Quick Dry Run
**Input:** `[7, 1, 5, 3, 6, 4]`
- **Start (Day 0, price 7):** Lowest buy = `7`, Best profit = `0`.
- **Day 1 (price 1):** `1 < 7`, so update lowest buy = `1`. Today's profit = `1 - 1 = 0`. Best profit = `0`.
- **Day 2 (price 5):** Not cheaper than `1`. Today's profit = `5 - 1 = 4`. Update best profit = `4`.
- **Day 3 (price 3):** Not cheaper than `1`. Today's profit = `3 - 1 = 2` (smaller than 4). Best profit stays `4`.
- **Day 4 (price 6):** Not cheaper than `1`. Today's profit = `6 - 1 = 5`. Update best profit = `5`.
- **Day 5 (price 4):** Not cheaper than `1`. Today's profit = `4 - 1 = 3` (smaller than 5). Best profit stays `5`.
- **Final Output:** `5`

---

### Cheat Sheet Notes
- **Time Complexity:** O(n) — scans through the price list in a single pass.
- **Space Complexity:** O(1) — uses only a few variables regardless of input size.
- **Key Trap:** You cannot simply subtract the global minimum from the global maximum because the minimum might appear *after* the maximum (you cannot sell before you buy). Updating the minimum buying price dynamically as you scan forward guarantees the buy day always comes before the sell day.
