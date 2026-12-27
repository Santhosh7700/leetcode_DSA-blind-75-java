# LC 207 — Course Schedule

**Pattern:** Graphs (DFS Cycle Detection / Topological Sort)  
**Difficulty:** Medium  

---

### Core Idea
You can finish all courses if and only if the prerequisite relationships contain **no cycles** (for example, Course A requires Course B, and Course B requires Course A). Build an adjacency list (`cg`) mapping each prerequisite to the courses that depend on it, then run DFS from every course while tracking your current active path in a `HashSet` (`vis`). If you ever bump into a course that is already on your current active path, a cycle exists—return `false`. Once a course is completely verified as safe, set its entry to `null` so you never waste time re-checking it again.

---

### Step-by-Step Logic
1. **Build the dependency graph (`cg`):** Create a `HashMap<Integer, List<Integer>>`. For every `[course, prereq]` pair in `prerequisites`, add `course` (`pre[0]`) to the list stored under `prereq` (`pre[1]`).
2. **Create a current-path tracker (`vis`):** Create an empty `HashSet<Integer>` to hold only the courses currently sitting on your active DFS call stack.
3. **Check every course (`0` to `numCourses - 1`):** Loop through each course `i` and call the recursive helper `cs(i, vis, cg)`. If any call returns `false` (meaning a cycle was found), immediately return `false`.
4. **Inside the DFS helper `cs(c, vis, cg)`:**
   - **Cycle check:** If `vis` already contains course `c`, you just looped back onto your own active path—return `false`.
   - **Already-safe / no-dependencies check:** If `cg.get(c)` is `null`, either this course has no outgoing dependencies or it was already proven cycle-free earlier—return `true`.
   - **Mark as currently visiting:** Add `c` to `vis`.
   - **Explore all dependent courses:** Loop through every neighbor course in `cg.get(c)` and recursively call `cs`. If any branch returns `false`, immediately return `false`.
   - **Backtrack and memoize:** Once all paths from `c` are confirmed safe, remove `c` from `vis` (so other separate paths can safely visit `c` later without triggering a false cycle) and set `cg.put(c, null)` so future calls skip re-exploring `c`. Return `true`.
5. **Return final result:** If every course passes without detecting a cycle, return `true`.

---

### Detailed Dry Run

#### Example 1 — No Cycle/Loop (Returns `true`)
**Input:** `numCourses = 4`, `prerequisites = [[1, 0], [2, 1], [3, 2]]`
*(Meaning: `0 → 1 → 2 → 3`)*

- **Graph `cg` built:** `{ 0: [1], 1: [2], 2: [3] }` (`3` has no entry, so `cg.get(3) == null`).
- **Start:** `vis = {}`.
- **Loop `i = 0` → `cs(0)`:**
  - `0` not in `vis`, `cg.get(0)` is `[1]` (not `null`).
  - Add `0` to `vis` → `vis = {0}`.
  - Check neighbor `1` → **`cs(1)`:**
    - `1` not in `vis`, `cg.get(1)` is `[2]`.
    - Add `1` to `vis` → `vis = {0, 1}`.
    - Check neighbor `2` → **`cs(2)`:**
      - `2` not in `vis`, `cg.get(2)` is `[3]`.
      - Add `2` to `vis` → `vis = {0, 1, 2}`.
      - Check neighbor `3` → **`cs(3)`:**
        - `3` not in `vis`, `cg.get(3)` is `null` → **Return `true`**.
      - Remove `2` from `vis` → `vis = {0, 1}`. Set `cg.put(2, null)`. **Return `true`**.
    - Remove `1` from `vis` → `vis = {0}`. Set `cg.put(1, null)`. **Return `true`**.
  - Remove `0` from `vis` → `vis = {}`. Set `cg.put(0, null)`. **Return `true`**.
- **Loop `i = 1, 2, 3`:** All have `cg.get(i) == null`, so each immediately returns `true`.
- **Final Output:** **`true`**

#### Example 2 — Cycle/Loop Detected (Returns `false`)
**Input:** `numCourses = 2`, `prerequisites = [[1, 0], [0, 1]]`
*(Meaning: `0 ↔ 1`)*

- **Graph `cg` built:** `{ 0: [1], 1: [0] }`.
- **Start:** `vis = {}`.
- **Loop `i = 0` → `cs(0)`:**
  - `0` not in `vis`, `cg.get(0)` is `[1]`.
  - Add `0` to `vis` → `vis = {0}`.
  - Check neighbor `1` → **`cs(1)`:**
    - `1` not in `vis`, `cg.get(1)` is `[0]`.
    - Add `1` to `vis` → `vis = {0, 1}`.
    - Check neighbor `0` → **`cs(0)`:**
      - `vis.contains(0)` is **`true`**! Cycle found → **Return `false`**.
    - Bubbles up **Return `false`**.
  - Bubbles up **Return `false`**.
- **Final Output:** **`false`**

---

### Cheat Sheet Notes
- **Time Complexity:** O(V + E) — where `V` is `numCourses` and `E` is the number of prerequisite pairs. Setting `cg.put(c, null)` ensures each node and edge is fully explored at most once.
- **Space Complexity:** O(V + E) — stores the adjacency list `cg`, the active path set `vis`, and the recursion call stack up to depth `V`.
- **Key Trap:** Both `vis.remove(c)` and `cg.put(c, null)` are essential. `vis` tracks **only the current path** (not all previously visited nodes), so forgetting `vis.remove(c)` causes false cycle reports on diamond-shaped graphs. Forgetting `cg.put(c, null)` causes repeated work and Time Limit Exceeded on large graphs.
