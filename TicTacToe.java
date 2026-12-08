import java.util.Scanner;
public class TicTacToe {
        private static final int ROW = 3;
        private static final int COL = 3;
        private static String[][] board = new String[ROW][COL];

        private static void clearBoard() {
        for (int row = 0; row < ROW; row++) {
            for (int col = 0; col < COL; col++) {
                board[row][col] = " "; }}}

    private static void display() {
        System.out.println("-------------");

        for (int row = 0; row < ROW; row++) {
            System.out.print("| ");

            for (int col = 0; col < COL; col++) {
                System.out.print(board[row][col] + " | "); }

            System.out.println();
            System.out.println("-------------"); }}

    private static boolean isValidMove(int row, int col) {
        return board[row][col].equals(" "); }

    private static boolean isRowWin(String player) {
        for (int row = 0; row < ROW; row++) {
            if (board[row][0].equals(player) &&
                    board[row][1].equals(player) &&
                    board[row][2].equals(player)) {
                return true; }} return false; }

    private static boolean isColWin(String player) {
        for (int col = 0; col < COL; col++) {
            if (board[0][col].equals(player) &&
                    board[1][col].equals(player) &&
                    board[2][col].equals(player)) {
                return true; }} return false; }

    private static boolean isDiagonalWin(String player) {
        if (board[0][0].equals(player) &&
                board[1][1].equals(player) &&
                board[2][2].equals(player)) {
            return true; }

        if (board[0][2].equals(player) &&
                board[1][1].equals(player) &&
                board[2][0].equals(player)) {
            return true; } return false; }

    private static boolean isWin(String player) {
        return isRowWin(player) ||
                isColWin(player) ||
                isDiagonalWin(player); }

    private static boolean isTie() {
        for (int row = 0; row < ROW; row++) {
            for (int col = 0; col < COL; col++) {
                if (board[row][col].equals(" ")) {
                    return false; }}} return true; }

    public static void main(String[] args) {

        Scanner console = new Scanner(System.in);

        String player = "X";
        boolean playAgain = true;

        while (playAgain) {

            clearBoard();
            player = "X";

            boolean gameOver = false;

            while (!gameOver) {

                display();

                System.out.println("Player " + player + "'s turn!");

                int row = SafeInput.getRangedInt(console, "Enter row (1-3): ", 1, 3);
                int col = SafeInput.getRangedInt(console, "Enter column (1-3): ", 1, 3);

                row--;
                col--;

                while (!isValidMove(row, col)) {
                    System.out.println("That space is already taken! Try again.");

                    row = SafeInput.getRangedInt(console, "Enter row (1-3): ", 1, 3);
                    col = SafeInput.getRangedInt(console, "Enter column (1-3): ", 1, 3);

                    row--;
                    col--;
                }

                board[row][col] = player;

                if (isWin(player)) {
                    display();
                    System.out.println("Player " + player + " wins!");
                    gameOver = true;
                }
                else if (isTie()) {
                    display();
                    System.out.println("It's a tie!");
                    gameOver = true;
                }
                else {
                    if (player.equals("X")) {
                        player = "O";
                    }
                    else {
                        player = "X";
                    }
                }
            }

            playAgain = SafeInput.getYNConfirm(console, "Play again? (Y/N): ");
        }

        System.out.println("Thanks for playing!");

    }}