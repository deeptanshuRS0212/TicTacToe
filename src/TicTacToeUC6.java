public class TicTacToeUC6 {
    public static void placeMove(char[][] board, int row, int column, char symbol) {
        board[row][column] = symbol;
    }

    public static void printBoard(char[][] board) {
        for (int row = 0; row < board.length; row++) {
            for (int column = 0; column < board[row].length; column++) {
                System.out.print(board[row][column] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        char emptyCell = '-';

        char[][] board = {
            { emptyCell, emptyCell, emptyCell },
            { emptyCell, emptyCell, emptyCell },
            { emptyCell, emptyCell, emptyCell }
        };

        int row = 1;
        int column = 1;
        char playerSymbol = 'X';

        placeMove(board, row, column, playerSymbol);

        System.out.println("Updated board:");
        printBoard(board);
    }
}
