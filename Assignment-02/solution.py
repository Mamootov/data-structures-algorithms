# Assignment 02: Determinant via Laplace Expansion
# Course: Data Structures & Algorithms


def get_minor(matrix, row, col):
    # create submatrix by skipping the given row and col
    minor = []
    for i in range(len(matrix)):
        if i != row:
            new_row = []
            for j in range(len(matrix)):
                if j != col:
                    new_row.append(matrix[i][j])
            minor.append(new_row)
    return minor


def determinant(matrix):
    n = len(matrix)

    # base cases
    if n == 0:
        return 0
    if n == 1:
        return matrix[0][0]
    if n == 2:
        return matrix[0][0] * matrix[1][1] - matrix[0][1] * matrix[1][0]

    # laplace expansion along the first row
    det = 0
    for j in range(n):
        minor = get_minor(matrix, 0, j)
        det += ((-1) ** j) * matrix[0][j] * determinant(minor)

    return det
