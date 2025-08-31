import java.util.*;

public class TicTacToe {

    char[] board = {'1','2','3','4','5','6','7','8','9'};
    List<Integer> filledPositions = new ArrayList<>();
    int[][] wins = {{0,1,2},{3,4,5},{6,7,8},{0,3,6},{1,4,7},{2,5,8},{0,4,8},{2,4,6}};
    List<Integer> playerPositions = new ArrayList<>();
    List<Integer> computerPositions = new ArrayList<>();
    boolean endGame = false;

    Scanner scanner = new Scanner(System.in);

    public void printBoard() {
        System.out.println();
        for (int i = 0; i < 9; i += 3) {
            System.out.println(" " + board[i] + " | " + board[i+1] + " | " + board[i+2]);
            if (i < 6) System.out.println("---+---+---");
        }
        System.out.println();
    }

    public void playerInput() {
        System.out.print("Choose your position (1-9): ");
        int playerInput = scanner.nextInt() - 1;

        if (playerInput < 0 || playerInput > 8 || filledPositions.contains(playerInput)) {
            System.out.println("Invalid input! Try choosing empty positions between 1 to 9.");
            playerInput();
        } else {
            filledPositions.add(playerInput);
            playerPositions.add(playerInput);
            board[playerInput] = 'X';
            printBoard();
        }
    }

    public void computerInput() {
        Random rand = new Random();
        int  computerInput = rand.nextInt(9);

        while (filledPositions.contains(computerInput)) {
            computerInput = rand.nextInt(9);
        }

        filledPositions.add(computerInput);
        computerPositions.add(computerInput);
        board[computerInput] = 'O';
        System.out.println("Computer chose position " + (computerInput + 1));
        printBoard();
    }

    public void checkWinner() {
        for (int[] win : wins) {
            if (playerPositions.contains(win[0]) && playerPositions.contains(win[1]) && playerPositions.contains(win[2])) {
                endGame = true;
                System.out.println("Player wins!");
                return;
            }
            if (computerPositions.contains(win[0]) && computerPositions.contains(win[1]) && computerPositions.contains(win[2])) {
                endGame = true;
                System.out.println("Computer wins!");
                return;
            }
        }
        if (filledPositions.size() == 9) {
            endGame = true;
            System.out.println("Match drawn!");
        }
    }

    public static void main(String[] args) {
        TicTacToe ticTacToe = new TicTacToe();

        System.out.println();
        System.out.println("Simple Tic Tac Toe Game : ");
        ticTacToe.printBoard();

        while (!ticTacToe.endGame) {
            ticTacToe.playerInput();
            ticTacToe.checkWinner();
            if (ticTacToe.endGame) break;

            ticTacToe.computerInput();
            ticTacToe.checkWinner();
        }
    }
}
