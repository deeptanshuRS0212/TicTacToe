import java.util.Scanner;

public class TicTacToeUC8 {
    public static boolean hasWinner(char[][] board, char symbol) {
        for (int row = 0; row < 3; row++) {
            if (board[row][0] == symbol && board[row][1] == symbol && board[row][2] == symbol) {
                return true;
            }
        }

        for (int column = 0; column < 3; column++) {
            if (board[0][column] == symbol && board[1][column] == symbol && board[2][column] == symbol) {
                return true;
            }
        }

        if (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) {
            return true;
        }

        if (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol) {
            return true;
        }

        return false;
    }

    public static boolean isDraw(char[][] board, char emptyCell) {
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 3; column++) {
                if (board[row][column] == emptyCell) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void printBoard(char[][] board) {
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 3; column++) {
                System.out.print(board[row][column] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char emptyCell = '-';

        char[][] board = {
            { emptyCell, emptyCell, emptyCell },
            { emptyCell, emptyCell, emptyCell },
            { emptyCell, emptyCell, emptyCell }
        };

        char currentPlayerSymbol = 'X';
        boolean gameOver = false;

        while (!gameOver) {
            printBoard(board);
            System.out.print("Player " + currentPlayerSymbol + " enter row and column (0-2): ");
            int row = input.nextInt();
            int column = input.nextInt();

            boolean validRow = row >= 0 && row < 3;
            boolean validColumn = column >= 0 && column < 3;

            if (!validRow || !validColumn || board[row][column] != emptyCell) {
                System.out.println("Invalid move. Try again.");
                continue;
            }

            board[row][column] = currentPlayerSymbol;

            if (hasWinner(board, currentPlayerSymbol)) {
                printBoard(board);
                System.out.println("Player " + currentPlayerSymbol + " wins.");
                gameOver = true;
            } else if (isDraw(board, emptyCell)) {
                printBoard(board);
                System.out.println("Game is draw.");
                gameOver = true;
            } else {
                currentPlayerSymbol = (currentPlayerSymbol == 'X') ? 'O' : 'X';
            }
        }

        input.close();
    }
}
