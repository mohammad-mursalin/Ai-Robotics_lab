import java.util.*;

public class T2 {
    static char[] board = {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '};
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Simple Tic Tac Toe ===");
        printBoard();

        while (true) {
            playerMove();
            if (checkGameOver()) break;

            computerMove();
            if (checkGameOver()) break;
        }
    }

    static void printBoard() {
        System.out.println();
        for (int i = 0; i < 9; i += 3) {
            System.out.println(" " + board[i] + " | " + board[i+1] + " | " + board[i+2]);
            if (i < 6) System.out.println("---+---+---");
        }
        System.out.println();
    }

    static void playerMove() {
        while (true) {
            System.out.print("Enter your move (1-9): ");
            int move = sc.nextInt() - 1;
            if (move >= 0 && move < 9 && board[move] == ' ') {
                board[move] = 'X';
                break;
            } else {
                System.out.println("Invalid move, try again.");
            }
        }
        printBoard();
    }

    static void computerMove() {
        Random rand = new Random();
        int move;
        do {
            move = rand.nextInt(9);
        } while (board[move] != ' ');
        System.out.println("Computer chose position " + (move + 1));
        board[move] = 'O';
        printBoard();
    }

    static boolean checkGameOver() {
        int[][] wins = {
            {0,1,2},{3,4,5},{6,7,8},
            {0,3,6},{1,4,7},{2,5,8},
            {0,4,8},{2,4,6}
        };
        for (int[] w : wins) {
            if (board[w[0]] != ' ' && board[w[0]] == board[w[1]] && board[w[1]] == board[w[2]]) {
                System.out.println(board[w[0]] + " wins!");
                return true;
            }
        }
        if (isFull()) {
            System.out.println("It's a draw!");
            return true;
        }
        return false;
    }

    static boolean isFull() {
        for (char c : board) {
            if (c == ' ') return false;
        }
        return true;
    }
}
