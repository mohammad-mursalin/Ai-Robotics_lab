def print_board(b):
    for row in b:
        print(" | ".join(row))
        print("--"*5)

def check_winner(b, p):
    return any(all(cell==p for cell in row) for row in b) or \
           any(all(b[i][j]==p for i in range(3)) for j in range(3)) or \
           all(b[i][i]==p for i in range(3)) or \
           all(b[i][2-i]==p for i in range(3))

board = [[" "]*3 for _ in range(3)]
players = ["X", "O"]
turn = 0

for _ in range(9):
    print_board(board)
    r, c = map(int, input(f"Player {players[turn]} (row col): ").split())
    if board[r][c] != " ":
        print("Spot taken! Try again."); continue
    board[r][c] = players[turn]
    if check_winner(board, players[turn]):
        print_board(board); print(f"Player {players[turn]} wins!"); break
    turn = 1 - turn
else:
    print_board(board); print("It's a draw!")
