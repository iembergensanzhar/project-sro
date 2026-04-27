import java.util.Scanner;

public class InputHandler {
    private Scanner scanner = new Scanner(System.in);

    public int getTimeFromUser() {
        System.out.print("Уақытты секундпен енгізіңіз: ");
        return scanner.nextInt();
    }
}