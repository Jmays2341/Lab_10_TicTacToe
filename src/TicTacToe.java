import java.util.Scanner;

public class TicTacToe {

    // Board dimensions and board storage
    private static final int ROWS = 3;
    private static final int COLS = 3;
    private static String board[][] = new String[ROWS][COLS];

    // Main entry point
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);

        /*
         PSEUDOCODE OUTLINE
         - Loop: play games until players say no
           - clearBoard()
           - currentPlayer = "X"
           - moves = 0
           - loop until win or tie:
               - display()
               - prompt row 1-3 and col 1-3 using SafeInput.getRangedInt
               - convert to indices (row-1, col-1)
               - while not isValidMove: re-prompt (display message)
               - place currentPlayer on board
               - moves++
               - if moves >= 5 check isWin(currentPlayer)
                   - if win: display board, announce winner, break
               - if moves == 9 and not win: announce tie, break
               - toggle currentPlayer
           - ask to play again using SafeInput.getYNConfirm
         */

        System.out.println("Welcome to Tic Tac Toe!");
        boolean playAgain = true;
        while (playAgain) {
            clearBoard();
            String currentPlayer = "X";
            int moves = 0;
            boolean gameOver = false;

            while (!gameOver) {
                display();

                int row = SafeInput.getRangedInt(console, currentPlayer + " - Enter row", 1, 3) - 1;
                int col = SafeInput.getRangedInt(console, currentPlayer + " - Enter column", 1, 3) - 1;


                while (!isValidMove(row, col)) {
                    System.out.println("That cell is already occupied. Please choose another.");
                    row = SafeInput.getRangedInt(console, currentPlayer + " - Enter row", 1, 3) - 1;
                    col = SafeInput.getRangedInt(console, currentPlayer + " - Enter column", 1, 3) - 1;
                }


                board[row][col] = currentPlayer;
                moves++;


                if (moves >= 5 && isWin(currentPlayer)) {
                    display();
                    System.out.println("Player " + currentPlayer + " wins!");
                    gameOver = true;
                    continue;
                }


                if (moves == ROWS * COLS) {
                    display();
                    System.out.println("The game is a tie.");
                    gameOver = true;
                    continue;
                }


                currentPlayer = currentPlayer.equals("X") ? "O" : "X";
            }

            playAgain = SafeInput.getYNConfirm(console, "Play again?");
        }

        System.out.println("Thanks for playing Tic Tac Toe!");
        console.close();
    }


    private static void clearBoard() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                board[r][c] = " ";
            }
        }
    }


    private static void display() {
        System.out.println();
        System.out.println("    1   2   3");
        System.out.println("  -------------");
        for (int r = 0; r < ROWS; r++) {
            System.out.print((r + 1) + " |");
            for (int c = 0; c < COLS; c++) {
                System.out.print(" " + board[r][c] + " |");
            }
            System.out.println();
            System.out.println("  -------------");
        }
        System.out.println();
    }


    private static boolean isValidMove(int row, int col) {
        if (row < 0 || row >= ROWS || col < 0 || col >= COLS) {
            return false;
        }
        return board[row][col].equals(" ");
    }


    private static boolean isWin(String player) {
        return isRowWin(player) || isColWin(player) || isDiagonalWin(player);
    }


    private static boolean isRowWin(String player) {
        for (int r = 0; r < ROWS; r++) {
            boolean rowWin = true;
            for (int c = 0; c < COLS; c++) {
                if (!board[r][c].equals(player)) {
                    rowWin = false;
                    break;
                }
            }
            if (rowWin) return true;
        }
        return false;
    }


    private static boolean isColWin(String player) {
        for (int c = 0; c < COLS; c++) {
            boolean colWin = true;
            for (int r = 0; r < ROWS; r++) {
                if (!board[r][c].equals(player)) {
                    colWin = false;
                    break;
                }
            }
            if (colWin) return true;
        }
        return false;
    }


    private static boolean isDiagonalWin(String player) {
        // top-left to bottom-right
        boolean diag1 = true;
        for (int i = 0; i < ROWS; i++) {
            if (!board[i][i].equals(player)) {
                diag1 = false;
                break;
            }
        }
        if (diag1) return true;


        boolean diag2 = true;
        for (int i = 0; i < ROWS; i++) {
            if (!board[i][COLS - 1 - i].equals(player)) {
                diag2 = false;
                break;
            }
        }
        return diag2;
    }


    private static boolean isTie() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (board[r][c].equals(" ")) {
                    return false;
                }
            }
        }

        return !isWin("X") && !isWin("O");
    }
}
