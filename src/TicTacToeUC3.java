import java.util.Scanner;

public class TicTacToeUC3 {
    public static int readSlotFromUser(Scanner input) {
        System.out.print("Enter slot number (1-9): ");
        int slotNumber = input.nextInt();
        return slotNumber;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int selectedSlot = readSlotFromUser(input);

        System.out.println("You selected slot: " + selectedSlot);
        input.close();
    }
}
