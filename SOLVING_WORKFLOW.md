# Problem Solving Workflow

**Read this before every problem.** Takes 30 seconds. Keeps you honest.

---

## ⏱ THE TIMED WORKFLOW

| Time | Phase | What to do |
|---|---|---|
| **0–5 min** | **Read + guess pattern** | Read the problem. Draw 2–3 examples by hand. Ask yourself: *"What pattern could this be?"* Write 2–3 guesses in a comment at the top of your file. |
| **5–15 min** | **First attempt** | Code a solution based on your best guess. No Google. No LeetCode discussion. Just you + the IDE. |
| **15–25 min** | **Pattern-level help** | Still stuck? Google the **PATTERN NAME**, not the solution. Example: `"2D grid DP pattern"` — ✅. `"LeetCode 1143 solution"` — ❌. |
| **25–35 min** | **Re-attempt** | Close the browser. Code it again with the pattern knowledge. From memory. |
| **35+ min** | **Read solution** | Only now. Read the top editorial or NeetCode video. Then **close everything** and code it from scratch. |
| **Next day** | **Re-solve** | Solve the SAME problem from scratch. No peeking. If you can't → the lesson didn't stick. Repeat in 3 days. |

---

## 🚦 SIGNS YOU'RE DOING IT RIGHT vs WRONG

### ✅ Healthy Googling
- Looking up API signatures (`groupingBy`, `fold`, `TreeMap.floorKey`)
- Searching the **pattern name** after attempting
- Checking time complexity of a data structure method
- Verifying your solution matches a known pattern

### ❌ Unhealthy Googling
- Reading the solution in the first 2 minutes
- Copying code you can't explain in your own words
- Googling the SAME pattern 5+ times without consolidating
- Using "I'll Google it" as an excuse to skip the struggle

---

## 📝 QUICK PATTERN CHECKLIST (for Step 0–5)

Before coding, ask: *"Is this one of these?"*

### Arrays / Strings
- [ ] Two pointers (sorted array, palindrome check)
- [ ] Sliding window (max/min window of size K, variable window)
- [ ] Prefix sum (range sum queries, subarray sum)
- [ ] Hash map frequency (anagrams, top-K, deduplication)

### Linked Lists
- [ ] Two pointers (fast/slow, cycle detection, nth from end)
- [ ] Reverse (iterative or recursive)
- [ ] Merge / split

### Trees / Graphs
- [ ] BFS (level order, shortest path in unweighted graph)
- [ ] DFS (traversal, path sum, backtracking)
- [ ] Recursion with helper (diameter, max depth, LCA)
- [ ] Topological sort (course schedule, build order)
- [ ] Union-Find (connected components, Kruskal's)

### Dynamic Programming
- [ ] 1D DP (climbing stairs, house robber, LIS)
- [ ] 2D grid DP (unique paths, min path sum)
- [ ] 2D string DP (LCS, edit distance, word break)
- [ ] Unbounded knapsack (coin change, word break)
- [ ] 0/1 knapsack (partition equal sum, target sum)
- [ ] Interval DP (matrix chain, burst balloons)

### Heap / Priority Queue
- [ ] Top K elements (K largest, K closest)
- [ ] Merge K sorted
- [ ] Median from stream (two heaps)

### Search / Divide and Conquer
- [ ] Binary search (sorted array, answer space binary search)
- [ ] Backtracking (permutations, combinations, N-queens)

---

## ⚖️ SELF-CHECK AFTER EACH PROBLEM

Ask yourself 3 questions before moving on:

1. **"What pattern was this?"** — Say the name out loud. Write it in your file.
2. **"Can I re-explain the solution in 60 seconds without looking?"** — If no, you haven't learned it.
3. **"What was the key insight?"** — Write 1 sentence at the bottom of your file.

Example comment to add to your Kotlin solution:

```kotlin
/*
 * Pattern: 2D string DP (LCS variant)
 * Key insight: Compare last characters; if match → diagonal+1; if not → max(up, left)
 * Time: O(m*n), Space: O(m*n) — can be optimised to O(min(m,n))
 */
```

---

## 🧠 WHEN YOU GOOGLE — DO IT RIGHT

### ✅ Good searches
- `kotlin groupingBy with downstream`
- `interval DP pattern explanation`
- `0/1 knapsack recurrence derivation`
- `topological sort Kahn's algorithm vs DFS`

### ❌ Bad searches
- `leetcode 322 kotlin solution`
- `coin change full solution`
- `copy paste dynamic programming answer`

**Rule of thumb:** Google concepts, never full solutions on first lookup.

---

## 🔁 SPACED REPETITION RULES

Not everything you solve will stick on first attempt. That's normal.

| What happened | When to re-solve |
|---|---|
| Solved comfortably on first try | No re-solve needed. Move on. |
| Solved but had to Google pattern | Re-solve in 2 days |
| Solved only after reading editorial | Re-solve in 1 day, then 3 days, then 7 days |
| Didn't solve at all | Re-solve tomorrow. If still stuck, move to another problem of the same pattern first. |

Keep a short `patterns.md` file in this repo tracking:
- Which patterns feel SOLID (can solve without hints)
- Which feel SHAKY (sometimes need hints)
- Which feel WEAK (always need help)

Focus weekly practice on the SHAKY and WEAK rows.

---

## ⏰ TIME BUDGETING FOR THE WEEK

7 problems/week target (Kotlin katas):
- 5 problems: ~30-40 min each = **3 hours**
- 2 problems: deeper 60 min each = **2 hours**
- **Weekly total: ~5 hours** of pure solving

Add 1 hour for pattern notes + re-solves = **6 hrs/week** for katas.

If you're spending 3+ hours on one problem, you're over-grinding. Move on, come back later.

---

## 💡 ONE MINDSET SHIFT

**You're not solving problems to prove you're smart.** You're training a pattern-recognition muscle. Every struggle, every Google search, every re-solve is a rep.

The engineers who get strong aren't the ones who solve everything alone. They're the ones who keep showing up.

---

## 🎯 ONE SENTENCE TO ANCHOR

> **"Googling after struggle is learning. Googling without struggle is avoidance. I'll keep struggling first."**

---

*Read before every coding session. Trust the workflow.*
