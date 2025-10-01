//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner; // before the class at top of the file

public class Main {
    public static void main(String[] args) {
        // Ask user for birth month (1 - 12)
        // If input is between 1 and 12 → print month
        // Else → print error message with value

        Scanner in = new Scanner(System.in);
        int month = 0;
        String trash = ""; // for bad input

        System.out.print("Enter your birth month (1 - 12): ");

        if (in.hasNextInt()) {
            // OK safe to read an int
            month = in.nextInt();
            in.nextLine(); // clear buffer

            if (month >= 1 && month <= 12) {
                System.out.println("Your birth month is: " + month);
            } else {
                System.out.println("You entered an incorrect month value: " + month);
            }
        } else {
            // Not an int, read as String instead
            trash = in.nextLine();
            System.out.println("\nYou said your birth month was: " + trash);
            System.out.println("Run the program again and enter a number between 1 and 12!");
        }
    }
}