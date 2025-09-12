N = 8  # number of queens and size of chessboard

def solve(row=0, placed=[]):
    if row == N:
        print("Positions:", ",".join(str(c+1) for c in placed))
        for r in range(N):
            print(" ".join("Q" if placed[r] == c else "." for c in range(N)))
        print()
        return

    for col in range(N):
        if all(col != placed[r] and abs(col - placed[r]) != row - r for r in range(row)):
            solve(row + 1, placed + [col])

solve()
