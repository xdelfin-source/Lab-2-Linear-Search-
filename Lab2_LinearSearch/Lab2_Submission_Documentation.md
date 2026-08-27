# Lab 2 Submission Documentation

## AI-Use Declaration

**Instructor-Approved Model:** OpenCode Agentic AI

### Prompts Used

1. Initial design & pseudocode prompt for LibraryFinder class.
2. Implementation prompt asking for standalone LibraryFinder.java with test cases.

### AI Suggestions Adopted

- Used `.equals()` for String comparison (implemented via `Objects.equals()` for null safety).
- Printed index and value during loop inspection for both methods.
- Used early exit for `findFirst()` (returns on first match).
- Used full-array traversal for `countMatches()` (counts all occurrences).

### AI Suggestions Rejected

- Rejected case-insensitive search (`equalsIgnoreCase`) to maintain exact-string matching per requirements.

---

## Student Verification

Verified execution via VS Code terminal. Confirmed:
- `findFirst` exited early at index 1 for "Java" (2 comparisons).
- `countMatches` checked all 5 indices for "Java" (5 comparisons).

---

## Completed Manual Trace and Test Evidence Table

| Test Case | Target | Expected Result | Actual Result | Comparisons |
|-----------|--------|-----------------|---------------|-------------|
| Target at first position | "C" | Index 0 | Index 0 | 1 |
| Target at last position | "SQL" | Index 4 | Index 4 | 5 |
| Target missing | "Python" | -1 | -1 | 5 |
| Repeated titles/duplicates | "Java" | Count 2 | Count 2 | 5 |

---

## Viva Question & Answer

**Question:** Why does Linear Search work on unsorted data, and when should it be avoided?

**Answer:** Linear Search works on unsorted data because it checks elements sequentially from start to end without requiring any predefined order—the algorithm simply compares each element to the target until a match is found or the array is exhausted. It should be avoided on large datasets due to its $\mathcal{O}(n)$ time complexity, which becomes inefficient compared to $\mathcal{O}(\log n)$ algorithms like Binary Search (which requires sorted data) or $\mathcal{O}(1)$ hash-based lookups.