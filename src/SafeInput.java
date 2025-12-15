import java.util.Scanner;

public class SafeInput {


    public static int getRangedInt(Scanner console, String prompt, int low, int high) {
        int value = 0;
        boolean ok = false;
        while (!ok) {
            System.out.print(prompt + " [" + low + "-" + high + "]: ");
            if (console.hasNextInt()) {
                value = console.nextInt();
                console.nextLine(); // consume newline
                if (value >= low && value <= high) {
                    ok = true;
                } else {
                    System.out.println("Error: value must be between " + low + " and " + high + ".");
                }
            } else {
                String bad = console.nextLine();
                System.out.println("Error: '" + bad + "' is not an integer.");
            }
        }
        return value;
    }

    public static boolean getYNConfirm(Scanner console, String prompt) {
        while (true) {
            System.out.print(prompt + " [Y/N]: ");
            String resp = console.nextLine().trim();
            if (resp.equalsIgnoreCase("y") || resp.equalsIgnoreCase("yes")) {
                return true;
            } else if (resp.equalsIgnoreCase("n") || resp.equalsIgnoreCase("no")) {
                return false;
            } else {
                System.out.println("Please enter Y or N.");
            }
        }
    }
}
