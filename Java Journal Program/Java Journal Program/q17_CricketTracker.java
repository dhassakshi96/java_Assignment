import java.util.Scanner;

class NoBallException extends Exception {
    public NoBallException(String message) {
        super(message);
    }
}

public class q17_CricketTracker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int totalRuns = 0;
        int legalBalls = 0;
        int ballNumber = 1;

        System.out.println("Enter runs per ball (-1 for No Ball):");

        while (legalBalls < 6) {
            System.out.print("Ball " + (legalBalls + 1) + " entry: ");
            int input = scanner.nextInt();

            try {
                if (input == -1) {
                    totalRuns += 1; // Extra run for No Ball
                    throw new NoBallException("No Ball declared! 1 extra run added.");
                } else if (input >= 0) {
                    totalRuns += input;
                    legalBalls++;
                } else {
                    System.out.println("Invalid input. Enter runs >= 0 or -1 for No Ball.");
                }
            } catch (NoBallException e) {
                System.out.println("EXCEPTION: " + e.getMessage());
            }
        }

        System.out.println("\nTotal runs scored in the over: " + totalRuns);
        scanner.close();
    }
}