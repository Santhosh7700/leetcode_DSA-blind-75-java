# LC 1 — Two Sum

**Pattern:** Arrays & Hashing (One-Pass HashMap)  
**Difficulty:** Easy  

---

### Core Idea
Keep a memory map of every number visited so far along with its index. For each new number, calculate its missing partner (target minus current number) and check instantly if that partner is already in the map.

---

### Step-by-Step Logic
1. Create an empty map to store each visited number and its position.
2. Scan through the array one element at a time from start to end:
   - Calculate the missing partner needed to reach the target.
   - **If the partner is NOT in the map:** Save the current number and its position into the map, then move to the next element.
   - **If the partner IS in the map:** Stop immediately and return the saved position of that partner along with the current position.
3. If the entire array is scanned with no match found, return an empty result.

---

### Quick Dry Run
**Input:** `[2, 7, 11, 15]`, Target = `9`
- **Index 0 (value 2):** Needs `7` (not in map) — save `2` at index `0`.
- **Index 1 (value 7):** Needs `2` (found at index `0`) — return indices `0` and `1`.

---

### Cheat Sheet Notes
- **Time Complexity:** O(n) — single pass through the array with instant map lookups.
- **Space Complexity:** O(n) — memory map holds up to n elements in the worst case.
- **Key Trap:** Always check if the partner exists in the map **before** saving the current number. Saving first can cause an element to falsely match with itself when it equals half the target.
