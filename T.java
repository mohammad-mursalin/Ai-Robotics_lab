import java.util.*;

/**
 * Terminal Tic-Tac-Toe with a Minimax AI (perfect play).
 * Single-file. Compile with: javac TicTacToe.java
 * Run with: java TicTacToe
 *
 * Controls:
 * - Board cells numbered 1..9 as:
 *   1 | 2 | 3
 *  ---+---+---
 *   4 | 5 | 6
 *  ---+---+---
 *   7 | 8 | 9
 *
 * - Enter 1..9 to place your mark; invalid/occupied inputs are rejected.
 *
 * AI uses Minimax and will not lose.
 */
public class T {
    private static final char EMPTY = ' ';
    private char[] board = new char[9];
    private char human, ai;
    private Scanner scanner = new Scanner(System.in);

    public T() {
        Arrays.fill(board, EMPTY);
    }

    public void start() {
        System.out.println("=== Tic-Tac-Toe (Terminal) ===");
        chooseSide();
        chooseStarter();
        playLoop();
    }

    private void chooseSide() {
        while (true) {
            System.out.print("Choose your side (X or O): ");
            String s = scanner.nextLine().trim().toUpperCase();
            if (s.equals("X")) { human = 'X'; ai = 'O'; return; }
            if (s.equals("O")) { human = 'O'; ai = 'X'; return; }
            System.out.println("Invalid. Type X or O.");
        }
    }

    private void chooseStarter() {
        while (true) {
            System.out.print("Who starts? (me / ai) : ");
            String s = scanner.nextLine().trim().toLowerCase();
            if (s.equals("me") || s.equals("human") || s.equals("h")) {
                // human starts -> do nothing special
                return;
            } else if (s.equals("ai") || s.equals("computer") || s.equals("c")) {
                // AI first: let AI make first move now
                int move = findBestMove();
                makeMove(move, ai);
                System.out.println("\nAI made the first move:");
                printBoard();
                return;
            } else {
                System.out.println("Type 'me' or 'ai' (or 'human' / 'computer').");
            }
        }
    }

    private void playLoop() {
        while (true) {
            if (isTerminal()) break;

            // Human turn
            humanTurn();
            printBoard();
            if (isTerminal()) break;

            // AI turn
            System.out.println("AI is thinking...");
            int aiMove = findBestMove();
            makeMove(aiMove, ai);
            printBoard();
        }

        char winner = checkWinner();
        if (winner == human) System.out.println("You win! 🎉");
        else if (winner == ai) System.out.println("AI wins. Good game!");
        else System.out.println("It's a draw.");
    }

    private void humanTurn() {
        while (true) {
            System.out.print("Enter your move (1-9): ");
            String in = scanner.nextLine().trim();
            int pos;
            try {
                pos = Integer.parseInt(in);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
                continue;
            }
            if (pos < 1 || pos > 9) {
                System.out.println("Choose a number between 1 and 9.");
                continue;
            }
            int idx = pos - 1;
            if (board[idx] != EMPTY) {
                System.out.println("Cell already taken. Choose another.");
                continue;
            }
            makeMove(idx, human);
            return;
        }
    }

    private void makeMove(int idx, char player) {
        board[idx] = player;
    }

    private void printBoard() {
        System.out.println();
        for (int r = 0; r < 3; r++) {
            int i = r * 3;
            System.out.printf(" %s | %s | %s%n",
                    printableCell(i), printableCell(i + 1), printableCell(i + 2));
            if (r < 2) System.out.println("---+---+---");
        }
        System.out.println();
    }

    private String printableCell(int idx) {
        return board[idx] == EMPTY ? String.valueOf(idx + 1) : String.valueOf(board[idx]);
    }

    // Check for winner: returns 'X' or 'O' if someone won, or EMPTY if no winner, or 'D' for draw (we return EMPTY for draw here)
    private char checkWinner() {
        int[][] wins = {
            {0,1,2},{3,4,5},{6,7,8}, // rows
            {0,3,6},{1,4,7},{2,5,8}, // cols
            {0,4,8},{2,4,6}          // diags
        };
        for (int[] w : wins) {
            if (board[w[0]] != EMPTY && board[w[0]] == board[w[1]] && board[w[1]] == board[w[2]]) {
                return board[w[0]];
            }
        }
        return EMPTY;
    }

    private boolean boardFull() {
        for (char c : board) if (c == EMPTY) return false;
        return true;
    }

    private boolean isTerminal() {
        return checkWinner() != EMPTY || boardFull();
    }

    // Minimax wrapper: returns best index (0..8) for the AI
    private int findBestMove() {
        int bestScore = Integer.MIN_VALUE;
        int bestMove = -1;
        for (int i = 0; i < 9; i++) {
            if (board[i] == EMPTY) {
                board[i] = ai;
                int score = minimax(0, false);
                board[i] = EMPTY;
                if (score > bestScore) {
                    bestScore = score;
                    bestMove = i;
                }
            }
        }
        // If bestMove still -1 (shouldn't happen), pick first empty
        if (bestMove == -1) {
            for (int i = 0; i < 9; i++) if (board[i] == EMPTY) { bestMove = i; break; }
        }
        return bestMove;
    }

    /**
     * Minimax:
     * - `depth` is current depth to prefer faster wins (score +/- depth).
     * - `isMaximizing` indicates whose turn (true -> AI).
     * Scores:
     *   +10 -> AI win
     *   -10 -> Human win
     *    0  -> draw
     */
    private int minimax(int depth, boolean isMaximizing) {
        char winner = checkWinner();
        if (winner == ai) return 10 - depth;      // prefer faster wins
        if (winner == human) return -10 + depth;  // prefer slower losses
        if (boardFull()) return 0;

        if (isMaximizing) {
            int best = Integer.MIN_VALUE;
            for (int i = 0; i < 9; i++) {
                if (board[i] == EMPTY) {
                    board[i] = ai;
                    int val = minimax(depth + 1, false);
                    board[i] = EMPTY;
                    best = Math.max(best, val);
                }
            }
            return best;
        } else {
            int best = Integer.MAX_VALUE;
            for (int i = 0; i < 9; i++) {
                if (board[i] == EMPTY) {
                    board[i] = human;
                    int val = minimax(depth + 1, true);
                    board[i] = EMPTY;
                    best = Math.min(best, val);
                }
            }
            return best;
        }
    }

    // Entry
    public static void main(String[] args) {
        T t = new T();
        t.start();
    }
}
