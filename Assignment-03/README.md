# Assignment 03 - N-Dimensional Array (NDArray)

## Problem
Implement an $N$-dimensional array (`NDArray`) in Java with two main access operations:
- `assign(indices, value)`: stores a value at the given $N$-dimensional index.
- `read(indices)`: returns the value stored at the given $N$-dimensional index.

Key requirements:
1. Use only basic primitive arrays (`int[]`) for storing data (no `ArrayList` or external collections).
2. Handle invalid inputs and edge cases with proper exceptions.
3. Clearly calculate the 1D memory offset and logical memory address of each element.

## How It Works (Memory Layout & Offset Calculation)
Computer memory is linear (1D), so an $N$-dimensional array with shape $(d_0, d_1, \dots, d_{n-1})$ is stored inside a single flat 1D array `data` of size:

$$\text{totalSize} = d_0 \times d_1 \times \dots \times d_{n-1}$$

We use **Row-Major Order** to map an $N$-dimensional index $(i_0, i_1, \dots, i_{n-1})$ to a 1D index (`offset`):

1. **Strides Calculation (in Constructor):**
   For each dimension $k$, its stride is the number of elements to skip in the 1D array to move by $1$ step along dimension $k$:
   $$\text{stride}_{n-1} = 1, \quad \text{stride}_k = \text{stride}_{k+1} \times d_{k+1}$$

2. **Element Offset (`getOffset`):**
   $$\text{offset} = \sum_{k=0}^{n-1} i_k \cdot \text{stride}_k$$

3. **Memory Address Formula:**
   Since each `int` in Java takes `4` bytes (`Integer.BYTES`), the logical address of an element relative to the base address of `data` is:
   $$\text{Address}(i_0, \dots, i_{n-1}) = \text{Base} + \text{offset} \times 4$$

## Example Walkthrough
Consider a 3D array with shape `(2, 3, 4)`:
- `totalSize = 2 * 3 * 4 = 24`
- `strides`:
  - `strides[2] = 1`
  - `strides[1] = 1 * 4 = 4`
  - `strides[0] = 4 * 3 = 12`
  - So `strides = [12, 4, 1]`

For index `(1, 1, 2)`:
- `offset = 1 * 12 + 1 * 4 + 2 * 1 = 18`
- `byte offset = 18 * 4 = 72 bytes`
- Logical memory address: `Base + 72`

## Error & Exception Handling
- **Null or empty dimensions** (`new NDArray()`) $\rightarrow$ `IllegalArgumentException`
- **Zero or negative dimension size** (`new NDArray(2, -3, 4)`) $\rightarrow$ `IllegalArgumentException`
- **Total size integer overflow** $\rightarrow$ `IllegalArgumentException`
- **Null indices or wrong number of indices** (`arr3D.read(1, 2)`) $\rightarrow$ `IllegalArgumentException`
- **Index out of bounds** (`indices[i] < 0` or `indices[i] >= shape[i]`) $\rightarrow$ `IndexOutOfBoundsException`

## Complexity Analysis
Let $N$ be the number of dimensions and $M = \prod_{k=0}^{N-1} d_k$ be the total number of elements:
- **Constructor Time Complexity:** $O(N + M)$ — validates dimensions, computes strides in $O(N)$, and allocates the 1D array of size $M$.
- **`assign` / `read` / `getOffset` Time Complexity:** $O(N)$ — validates each index and computes the dot product with `strides` in a single loop of length $N$.
- **Space Complexity:** $O(M + N)$ — stores the flat `data` array of size $M$, plus `shape` and `strides` arrays of size $N$.

## How to Run
```bash
javac NDArray.java Main.java
java Main
```

### Sample Output
```text
Created 3D array (2 x 3 x 4), total elements = 24
arr3D[0][0][0] = 10 | offset = 0 | byte offset = 0 bytes
arr3D[0][2][3] = 25 | offset = 11 | byte offset = 44 bytes
arr3D[1][1][2] = 77 | offset = 18 | byte offset = 72 bytes
arr3D[1][2][3] = 99 | offset = 23 | byte offset = 92 bytes

2D array (3 x 3):
1	2	3	
4	5	6	
7	8	9	

Exception tests:
Caught empty dimensions: Dimensions cannot be null or empty.
Caught invalid dimension: Dimension sizes must be positive.
Caught wrong dimension count: Expected 3 indices, but got 2.
Caught out of bounds: Index 3 is out of bounds for dimension 1 (valid range: 0 to 2).
Caught null indices: Indices cannot be null.
```
