import java.util.Scanner;

/** A two-player console Tic-Tac-Toe game. */
public class TicTacToe {
    private static final int SIZE = 3;
    private static final char EMPTY = ' ';

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to Tic-Tac-Toe!");
        boolean playAgain;
        do {
            playRound(scanner);
            playAgain = askToPlayAgain(scanner);
        } while (playAgain);
        System.out.println("Thanks for playing!");
        scanner.close();
    }

    private static void playRound(Scanner scanner) {
        char[][] board = new char[SIZE][SIZE];
        initializeBoard(board);
        char player = 'X';
        displayBoard(board);
        while (true) {
            int[] move = getMove(scanner, board, player);
            board[move[0]][move[1]] = player;
            displayBoard(board);
            if (hasWon(board, player)) {
                System.out.println("Player " + player + " wins!");
                return;
            }
            if (isBoardFull(board)) {
                System.out.println("It's a draw!");
                return;
            }
            player = player == 'X' ? 'O' : 'X';
        }
    }

    private static void initializeBoard(char[][] board) {
        for (int row = 0; row < SIZE; row++) {
            for (int column = 0; column < SIZE; column++) {
                board[row][column] = EMPTY;
            }
        }
    }

    private static void displayBoard(char[][] board) {
        System.out.println();
        for (int row = 0; row < SIZE; row++) {
            System.out.println(" " + cell(board[row][0]) + " | " + cell(board[row][1]) + " | " + cell(board[row][2]));
            if (row < SIZE - 1) {
                System.out.println("---+---+---");
            }
        }
        System.out.println();
    }

    private static String cell(char value) {
        return value == EMPTY ? " " : String.valueOf(value);
    }

    /** Reads and validates a row and column numbered from 1 to 3. */
    private static int[] getMove(Scanner scanner, char[][] board, char player) {
        while (true) {
            System.out.print("Player " + player + ", enter row and column (1-3), separated by a space: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter numbers only.");
                scanner.next();
                continue;
            }
            int row = scanner.nextInt();
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter both a row and a column.");
                scanner.nextLine();
                continue;
            }
            int column = scanner.nextInt();
            if (row < 1 || row > SIZE || column < 1 || column > SIZE) {
                System.out.println("Row and column must be between 1 and 3.");
            } else if (board[row - 1][column - 1] != EMPTY) {
                System.out.println("That cell is already occupied. Choose another.");
            } else {
                return new int[] { row - 1, column - 1 };
            }
        }
    }

    private static boolean hasWon(char[][] board, char player) {
        for (int index = 0; index < SIZE; index++) {
            if ((board[index][0] == player && board[index][1] == player && board[index][2] == player)
                    || (board[0][index] == player && board[1][index] == player && board[2][index] == player)) {
                return true;
            }
        }
        return (board[0][0] == player && board[1][1] == player && board[2][2] == player)
                || (board[0][2] == player && board[1][1] == player && board[2][0] == player);
    }

    private static boolean isBoardFull(char[][] board) {
        for (char[] row : board) {
            for (char cell : row) {
                if (cell == EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean askToPlayAgain(Scanner scanner) {
        while (true) {
            System.out.print("Would you like to play another round? (y/n): ");
            String answer = scanner.next();
            if (answer.equalsIgnoreCase("y") || answer.equalsIgnoreCase("yes")) {
                return true;
            }
            if (answer.equalsIgnoreCase("n") || answer.equalsIgnoreCase("no")) {
                return false;
            }
            System.out.println("Please enter y or n.");
        }
    }
}
