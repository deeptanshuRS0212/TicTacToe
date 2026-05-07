public class TicTacToeUC9 {
    public static boolean hasPlayerWon(char[][] board, char symbol) {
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

    public static void main(String[] args) {
        char[][] board = {
            { 'X', 'O', 'X' },
            { 'O', 'X', 'O' },
            { 'O', '-', 'X' }
        };

        char symbol = 'X';
        boolean hasWon = hasPlayerWon(board, symbol);

        System.out.println("Has player " + symbol + " won: " + hasWon);
    }
}
