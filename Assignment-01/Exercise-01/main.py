from solution import is_duplicate

# test strings from textbook (problem 19)
words = [
    "ALLALL",
    "HTMMTMMHTMMTMM",
    "POP",
    "HPOPOHPOPO",
    "ALILIALILI"
]

for w in words:
    print(w, "->", is_duplicate(w))
