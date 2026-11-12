# Exercise 01 - Duplicate String

## Problem
According to textbook problem 18 and 19 (page 13), a string $s$ is defined as **Duplicate** if:
1. Strings of length 0 are Duplicate.
2. $s$ is of the form $s_1 s_1$ (it is made by repeating substring $s_1$).
3. If we remove the first character of $s_1$, whatever remains must also be a Duplicate string.

Write a recursive function that takes a string and returns whether it is Duplicate.

## How to Reach the Solution (Approach)
To turn the textbook definition into code, we can break it down into four simple steps:

1. **Base Case:** 
   First check if the string is empty (`len(s) == 0`). If it is, return `True` directly (Rule 1).

2. **Parity Check:** 
   Since $s$ must be two identical copies of $s_1$ ($s = s_1 s_1$), its length has to be even. If `len(s) % 2 != 0`, it cannot be a Duplicate string, so return `False`.

3. **Split and Compare:** 
   Find the middle index `mid = len(s) // 2`. Split the string into:
   - `s1 = s[:mid]` (left half)
   - `s2 = s[mid:]` (right half)  
   If `s1 != s2`, the string does not follow the $s_1 s_1$ structure, so return `False` (Rule 2).

4. **Recursive Step:** 
   If both halves match, we apply Rule 3: remove the first character from $s_1$ (`remaining = s1[1:]`) and recursively call `is_duplicate(remaining)`.

## Example Walkthrough

### Positive Example: `"ALLALL"`
- **Call 1:** `s = "ALLALL"` (length = 6)
  - `s1 = "ALL"`, `s2 = "ALL"` $\rightarrow$ Match!
  - Remove first character of `s1` $\rightarrow$ `"LL"`
- **Call 2:** `s = "LL"` (length = 2)
  - `s1 = "L"`, `s2 = "L"` $\rightarrow$ Match!
  - Remove first character of `s1` $\rightarrow$ `""`
- **Call 3:** `s = ""` (length = 0)
  - Base case reached $\rightarrow$ Returns `True`
- **Final Result:** `True`

### Negative Example: `"ALILIALILI"`
- **Call 1:** `s = "ALILIALILI"` $\rightarrow$ halves match $\rightarrow$ removes `'A'` $\rightarrow$ `"LILI"`
- **Call 2:** `s = "LILI"` $\rightarrow$ halves match $\rightarrow$ removes `'L'` $\rightarrow$ `"I"`
- **Call 3:** `s = "I"` $\rightarrow$ length is 1 (odd) $\rightarrow$ Returns `False`

## Complexity Analysis
- **Time Complexity:** $\mathcal{O}(n)$ — In each step the string size shrinks to about half ($k - 1$). Slicing and comparing strings of length $k$ takes $\mathcal{O}(k)$, and summing these sizes over all recursive calls forms a geometric series bounded by $\mathcal{O}(n)$.
- **Space Complexity:** $\mathcal{O}(n)$ — The recursion depth is $\mathcal{O}(\log n)$, and string slicing in Python creates substrings in memory totaling $\mathcal{O}(n)$.


