# Java Data Structures and Algorithms Practice

A topic-wise roadmap for practising Data Structures and Algorithms using Java. The goal is to build problem-solving fundamentals, write readable code, and explain algorithmic decisions clearly.

> This is an ongoing learning log. A problem should be marked complete only after its implementation has been tested and the approach can be explained independently.

## Learning goals

- Understand the problem statement and constraints before coding.
- Identify a suitable data structure or algorithm.
- Explain the approach and edge cases.
- Write readable, maintainable Java code.
- Analyse time and auxiliary space complexity.
- Review and improve solutions incrementally.

## Topic roadmap

1. **Java foundations** — methods, arrays, strings, and complexity basics.
2. **Arrays** — traversal, searching, prefix sums, two pointers, sliding window.
3. **Strings** — character frequency, palindrome, anagrams, substring problems.
4. **Hashing** — HashMap, HashSet, frequency counting, lookup optimisation.
5. **Sorting and searching** — binary search and sorting techniques.
6. **Recursion and backtracking** — recursion trees, subsets, permutations.
7. **Linked lists** — traversal, reversal, cycle detection.
8. **Stacks and queues** — stack operations, queue operations, monotonic stack.
9. **Trees and graphs** — traversals, BFS, DFS.
10. **Dynamic programming** — memoization, tabulation, common patterns.

## Solution documentation standard

For every algorithmic problem, include:

1. **Problem statement** — task, inputs, outputs, and constraints.
2. **Examples** — representative input and expected output.
3. **Approach** — reasoning and algorithm steps.
4. **Java implementation** — one public class per file.
5. **Complexity** — time and auxiliary space.
6. **Testing** — normal cases, boundary cases, and edge cases.

Use descriptive filenames such as `PivotIndex.java`, `TwoSum.java`, and `ValidAnagram.java`. Make sure the code solves the named problem; use distinct names for basic arithmetic exercises.

## Suggested folder structure

```text
DSA/
├── README.md
├── 01-Basics/
├── 02-Arrays/
├── 03-Strings/
├── 04-Searching-Sorting/
├── 05-Recursion/
├── 06-Linked-List/
├── 07-Stack-Queue/
├── 08-Hashing/
├── 09-Trees/
├── 10-Graphs/
└── 11-Dynamic-Programming/
```

Create a topic folder when you have actual solutions to add. Avoid creating empty folders only to make the repository look larger.

## Run a solution

From the directory containing the source file:

```bash
javac PivotIndex.java
java PivotIndex
```

Use the exact public class name when running the program.

## Progress tracker

Update this list as topics are studied and solutions are added:

- [ ] Java foundations and Big-O analysis
- [ ] Arrays
- [ ] Strings
- [ ] Hashing
- [ ] Searching and sorting
- [ ] Recursion and backtracking
- [ ] Linked lists
- [ ] Stacks and queues
- [ ] Trees
- [ ] Graphs
- [ ] Dynamic programming

## Problem log

| Date | Topic | Problem | Time complexity | Space complexity | Status |
|---|---|---|---|---|---|
| YYYY-MM-DD | Arrays | Problem name | O(...) | O(...) | Attempted / Solved / Reviewed |

Only record a problem here after you have attempted it. Use **Solved** only after testing it and being able to explain the solution without copying.

## Git commit convention

Use focused commit messages that describe the change:

- `Add array traversal practice`
- `Solve pivot index using prefix sums`
- `Document binary search edge cases`
- `Refactor linked list reversal solution`

## Current status

The roadmap and documentation standard are in place. Individual algorithm solutions will be added as they are implemented and verified.
