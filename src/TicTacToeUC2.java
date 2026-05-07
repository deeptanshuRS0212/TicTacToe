import java.util.Random;

public class TicTacToeUC2 {
    public static void main(String[] args) {
        String playerOneName = "Player 1";
        String playerTwoName = "Player 2";

        char playerOneSymbol;
        char playerTwoSymbol;
        String currentPlayerName;
        char currentPlayerSymbol;

        Random random = new Random();
        int tossResult = random.nextInt(2);

        if (tossResult == 0) {
            currentPlayerName = playerOneName;
            currentPlayerSymbol = 'X';
            playerOneSymbol = 'X';
            playerTwoSymbol = 'O';
        } else {
            currentPlayerName = playerTwoName;
            currentPlayerSymbol = 'X';
            playerOneSymbol = 'O';
            playerTwoSymbol = 'X';
        }

        System.out.println("Toss completed.");
        System.out.println(playerOneName + " symbol: " + playerOneSymbol);
        System.out.println(playerTwoName + " symbol: " + playerTwoSymbol);
        System.out.println("First turn: " + currentPlayerName + " (" + currentPlayerSymbol + ")");
    }
}
