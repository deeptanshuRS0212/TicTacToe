public class TicTacToeUC1 {
    public static void main(String[] args) {
        int boardSize = 3;
        char emptyCell = '-';

        char[][] board = new char[boardSize][boardSize];

        for (int row = 0; row < boardSize; row++) {
            for (int column = 0; column < boardSize; column++) {
                board[row][column] = emptyCell;
            }
        }

        for (int row = 0; row < boardSize; row++) {
            for (int column = 0; column < boardSize; column++) {
                System.out.print(board[row][column] + " ");
            }
            System.out.println();
        }
    }
}
