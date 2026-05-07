public class TicTacToeUC5 {
    public static boolean isMoveValid(char[][] board, int row, int column, char emptyCell) {
        boolean validRow = row >= 0 && row < 3;
        boolean validColumn = column >= 0 && column < 3;

        if (!validRow || !validColumn) {
            return false;
        }

        return board[row][column] == emptyCell;
    }

    public static void main(String[] args) {
        int boardSize = 3;
        char emptyCell = '-';

        char[][] board = {
            { 'X', emptyCell, 'O' },
            { emptyCell, 'X', emptyCell },
            { 'O', emptyCell, emptyCell }
        };

        int row = 1;
        int column = 0;

        boolean validMove = isMoveValid(board, row, column, emptyCell);

        System.out.println("Move at (" + row + ", " + column + ") valid: " + validMove);
    }
}
