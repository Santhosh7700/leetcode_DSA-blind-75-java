# LC 217 — Contains Duplicate

**Pattern:** Arrays & Hashing (HashSet Lookup)  
**Difficulty:** Easy  

---

### Core Idea
Instead of sorting the array or comparing every element against every other element, keep a `HashSet` of the numbers you have already seen. Because a `HashSet` only stores unique values and checks membership instantly, you can stop the moment you encounter a number that is already inside the set.

---

### Step-by-Step Logic
1. **Initialize tracking memory:** Find the total number of elements in the array and create an empty `HashSet` to record every unique number visited so far.
2. **Scan through the array one number at a time** from the first element to the last:
   - **Check if already seen:** Look up whether the current number already exists inside your `HashSet`.
   - **If YES (duplicate found):** Stop immediately and return `true`, because this number has appeared at least twice.
   - **If NO (first time seeing it):** Add the current number into the `HashSet` so future iterations can detect if it repeats, then move to the next element.
3. **Return the fallback result:** If the entire loop finishes without finding any repeated element, every number in the array is unique—return `false`.

---

### Quick Dry Run
**Input:** `[1, 2, 3, 1]`
- **Index 0 (value 1):** Not in set — add `1`. Set is `{1}`.
- **Index 1 (value 2):** Not in set — add `2`. Set is `{1, 2}`.
- **Index 2 (value 3):** Not in set — add `3`. Set is `{1, 2, 3}`.
- **Index 3 (value 1):** Already exists in set! Stop immediately and **Return `true`**.

---

### Cheat Sheet Notes
- **Time Complexity:** O(n) — single pass through the array with O(1) average lookup and insertion per element.
- **Space Complexity:** O(n) — in the worst case (when all elements are distinct), the `HashSet` stores all n numbers.
- **Key Trap:** Do not sort the array unless space is strictly constrained to O(1); sorting degrades time complexity to O(n log n) and mutates the original input array, whereas a `HashSet` solves it in linear time with an early exit.
