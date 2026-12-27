# LC 133 — Clone Graph

**Pattern:** Graphs (DFS + HashMap)  
**Difficulty:** Medium  

---

### Core Idea
Because a graph can contain **cycles** (nodes pointing back to each other), blindly creating copies during traversal would cause an infinite loop. Use a `HashMap` (`vis`) to map every **original node** to its **cloned copy**. Whenever you visit a node, check the map first: if you already cloned it, return that existing copy immediately; otherwise, create the clone, register it in the map right away, and recursively clone all of its neighbors.

---

### Step-by-Step Logic
1. **Create a visited mapping:** Maintain a `HashMap<Node, Node>` (`vis`) outside the recursive calls that links each original node to its newly created clone.
2. **Handle the empty graph base case:** If the input node is `null`, return `null` immediately.
3. **Check if the node is already cloned:** Look up the current original node in `vis`. If it is already present, return its mapped clone right away—this prevents infinite recursion on cycles and ensures shared neighbors point to the exact same copied object.
4. **Create and register the clone:** Make a brand-new `Node` with the same value (`node.val`) and an empty neighbor list. **Immediately save `(node → clonenode)` into `vis`** before exploring any neighbors.
5. **Recursively clone all neighbors:** Loop through every neighbor (`nei`) of the original node:
   - Call `cloneGraph(nei)` to get the cloned version of that neighbor.
   - Add that returned clone into `clonenode.neighbors`.
6. **Return the cloned node:** Once every neighbor is attached, return `clonenode`.

---

### Quick Dry Run
**Input:** A 2-node connected cycle: `Node 1 ↔ Node 2` (starting at `Node 1`)
- **`cloneGraph(1)`:** Not in `vis`. Create `Clone 1`, save `{1 → Clone 1}` in `vis`.
  - Loop neighbors of `1` → calls **`cloneGraph(2)`**:
    - Not in `vis`. Create `Clone 2`, save `{1 → Clone 1, 2 → Clone 2}` in `vis`.
    - Loop neighbors of `2` → calls **`cloneGraph(1)`**:
      - Already in `vis`! Return `Clone 1` immediately (cycle broken cleanly).
    - Attach `Clone 1` to `Clone 2.neighbors`. Return `Clone 2`.
  - Attach `Clone 2` to `Clone 1.neighbors`. Return `Clone 1`.
- **Final Output:** `Clone 1` (deep copy where `Clone 1 ↔ Clone 2`)

---

### Cheat Sheet Notes
- **Time Complexity:** O(V + E) — visits every vertex (`V`) and traverses every edge (`E`) once.
- **Space Complexity:** O(V) — stores all `V` nodes in the `HashMap`, plus recursion stack depth up to O(V) in the worst case.
- **Key Trap:** Always put `vis.put(node, clonenode);` **before** looping over the neighbors. If you put it after the loop, any cycle (like `1 → 2 → 1`) will keep calling `cloneGraph(1)` infinitely and crash with a `StackOverflowError`.
