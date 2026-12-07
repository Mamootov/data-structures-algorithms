import time
import random
from solution import determinant

# simple test cases
A = [
    [6, 1, 1],
    [4, -2, 5],
    [2, 8, 7]
]
print("det(A) =", determinant(A))

B = [
    [1, 0, 2, -1],
    [3, 0, 0, 5],
    [2, 1, 4, -3],
    [1, 0, 5, 0]
]
print("det(B) =", determinant(B))

# runtime test on random matrices
print("\nTime test:")
for n in range(2, 10):
    mat = []
    for i in range(n):
        row = []
        for j in range(n):
            row.append(random.randint(1, 9))
        mat.append(row)

    t1 = time.time()
    determinant(mat)
    t2 = time.time()
    print("n =", n, "-> time:", round(t2 - t1, 5), "s")
