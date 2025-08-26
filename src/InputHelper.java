import java.util.Scanner;

public class InputHelper {
    private static Scanner input = new Scanner(System.in);

    public static double inputDecimal(String label) {
        while (true) {
            try {
                System.out.print(label + ": ");
                return Double.parseDouble(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid format. Please enter decimal number.");
            }
        }
    }

    public static int inputOvertime(String label) {
        while (true) {
            try {
                System.out.print(label + ": ");
                int overtime = Integer.parseInt(input.nextLine());
                if (overtime >= 0 && overtime <= 60) {
                    return overtime;
                } else {
                    System.out.println("Overtime hours over limit. Only 60 hours allowed per week.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid format. Please enter integer number.");
            }
        }
    }
}
