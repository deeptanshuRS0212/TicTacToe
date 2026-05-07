import java.util.Scanner;

public class TicTacToeUC4 {
    public static int[] convertSlotToIndex(int slotNumber) {
        int adjustedSlot = slotNumber - 1;
        int row = adjustedSlot / 3;
        int column = adjustedSlot % 3;
        return new int[] { row, column };
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter slot number (1-9): ");
        int slotNumber = input.nextInt();

        int[] indices = convertSlotToIndex(slotNumber);

        System.out.println("Row index: " + indices[0]);
        System.out.println("Column index: " + indices[1]);
        input.close();
    }
}
