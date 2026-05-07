import java.util.Random;

public class TicTacToeUC7 {
    public static int[] convertSlotToIndex(int slotNumber) {
        int adjustedSlot = slotNumber - 1;
        int row = adjustedSlot / 3;
        int column = adjustedSlot % 3;
        return new int[] { row, column };
    }

    public static boolean isMoveValid(char[][] board, int row, int column, char emptyCell) {
        boolean validRow = row >= 0 && row < 3;
        boolean validColumn = column >= 0 && column < 3;

        if (!validRow || !validColumn) {
            return false;
        }

        return board[row][column] == emptyCell;
    }

    public static void placeMove(char[][] board, int row, int column, char symbol) {
        board[row][column] = symbol;
    }

    public static int makeComputerMove(char[][] board, char computerSymbol, char emptyCell) {
        Random random = new Random();

        while (true) {
            int slotNumber = random.nextInt(9) + 1;
            int[] indices = convertSlotToIndex(slotNumber);
            int row = indices[0];
            int column = indices[1];

            if (isMoveValid(board, row, column, emptyCell)) {
                placeMove(board, row, column, computerSymbol);
                return slotNumber;
            }
        }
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
        char computerSymbol = 'O';

        char[][] board = {
            { 'X', emptyCell, 'O' },
            { emptyCell, 'X', emptyCell },
            { emptyCell, emptyCell, emptyCell }
        };

        int selectedSlot = makeComputerMove(board, computerSymbol, emptyCell);

        System.out.println("Computer selected slot: " + selectedSlot);
        printBoard(board);
    }
}
