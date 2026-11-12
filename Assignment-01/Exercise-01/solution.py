# Exercise 01: Duplicate String Checker
# Course: Data Structures & Algorithms
# Problem 18 & 19 (Page 13)

def is_duplicate(s):
    """
    Check if string s is a Duplicate string according to textbook rules:
    a) Length 0 is Duplicate.
    b) Must be in form of s1 + s1.
    c) After removing first char of s1, remaining substring must also be Duplicate.
    """
    # base case: empty string
    if len(s) == 0:
        return True

    # odd length cannot be s1 + s1
    if len(s) % 2 != 0:
        return False

    mid = len(s) // 2
    s1 = s[:mid]
    s2 = s[mid:]

    # check if halves match
    if s1 != s2:
        return False

    # remove first char of s1 and check recursively
    return is_duplicate(s1[1:])


