import java.util.InputMismatchException;
import java.util.Scanner;

public class Console {
    static Scanner scanner = new Scanner(System.in);

    public static float readInput(String prompt) {
        System.out.print(prompt);
        var input = scanner.nextFloat();
        return input;
    }

    public static int handleInt(String prompt, int lowLimit, int highLimit, String errorMessage) {
        int input;
        while (true) {
            System.out.print(prompt);

            try {
                input = scanner.nextInt();

                if (input <= lowLimit && input >= highLimit)
                    System.out.print(errorMessage);
                    break;

            } catch (InputMismatchException e) {
                System.out.println("Nederīga ievade. Lūdzu, ievadiet skaitli.");
                scanner.next();
            }
        }
        return (int) input;

    }

    public static float handleFloat(String prompt, int lowLimit, int highLimit, String errorMessage) {
        float input;
        while (true) {
            System.out.print(prompt);

            try {
                input = scanner.nextFloat();

                if (input >= highLimit && input <= lowLimit)
                    System.out.print(errorMessage);
                    break;

            } catch (InputMismatchException e) {
                System.out.println("Nederīga ievade. Lūdzu, ievadiet skaitli.");
                scanner.next();
            }
        }
        return (float) input;

    }
}