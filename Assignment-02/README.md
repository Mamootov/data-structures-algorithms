# Assignment 02 - Determinant via Laplace Expansion

## Problem
Implement the determinant of an $n \times n$ square matrix using **Laplace expansion** (cofactor expansion) and analyze its time and space complexity.

## How It Works (Approach)
Laplace expansion computes the determinant recursively by expanding along one row or column (here we always expand along the first row, index `0`):

1. **Base Cases:**
   - If the matrix is empty (`n == 0`), return `0`.
   - If `n == 1`, return the single element `matrix[0][0]`.
   - If `n == 2`, return `matrix[0][0] * matrix[1][1] - matrix[0][1] * matrix[1][0]` directly.

2. **Minor Matrix (`get_minor`):**
   Build a smaller $(n - 1) \times (n - 1)$ matrix by skipping the given `row` and `col`.

3. **Recursive Expansion:**
   Loop over each column `j` in the first row, compute its sign `(-1) ** j`, multiply it by `matrix[0][j]` and the recursive determinant of its minor, and add everything to `det`.

## Example Walkthrough
For matrix `A`:
```python
A = [
    [6, 1, 1],
    [4, -2, 5],
    [2, 8, 7]
]
```
Expanding along row `0`:
- `j = 0`: `(+1) * 6 * det([[-2, 5], [8, 7]]) = 6 * (-14 - 40) = -324`
- `j = 1`: `(-1) * 1 * det([[4, 5], [2, 7]]) = -1 * (28 - 10) = -18`
- `j = 2`: `(+1) * 1 * det([[4, -2], [2, 8]]) = 1 * (32 - (-4)) = 36`
- **Total:** `-324 - 18 + 36 = -306`

## Complexity Analysis
- **Time Complexity:** $O(n!)$  
  For a matrix of size $n$, the function loops $n$ times and makes a recursive call on a matrix of size $n - 1$ in each step. Building the minor matrix also takes $O(n^2)$ time:
  $$T(n) = n \cdot T(n - 1) + O(n^2)$$
  Expanding this recurrence gives $n \times (n - 1) \times \dots \times 1 = n!$ recursive calls in total, so the time complexity is $O(n!)$. Because factorial growth is very fast, this method is only practical for small matrices ($n \le 9$ or $10$). For larger matrices, methods like Gaussian elimination ($O(n^3)$) are used instead.

- **Space Complexity:** $O(n^3)$  
  The recursion goes up to $n$ levels deep, so at most $n$ calls are active on the call stack at the same time. Since each level creates and holds a new submatrix of size $(n - 1) \times (n - 1)$, $(n - 2) \times (n - 2)$, ..., down to $2 \times 2$, the total memory used at the deepest point is roughly $n^2 + (n - 1)^2 + \dots + 1^2 = O(n^3)$. *(If we passed row/column indices instead of copying submatrices, the extra space would drop to $O(n)$ for the call stack.)*

## Sample Runtime Output (`main.py`)
Running `python main.py` on random matrices from $n = 2$ to $n = 9$:

| Size ($n$) | Runtime (seconds) |
| :---: | :---: |
| 2 | `0.0` |
| 3 | `0.0` |
| 4 | `0.0` |
| 5 | `0.0` |
| 6 | `0.001` |
| 7 | `0.004` |
| 8 | `0.03458` |
| 9 | `0.31185` |
