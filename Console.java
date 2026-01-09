import java.util.InputMismatchException;
import java.util.Scanner;

public class Console {
    Scanner scanner = new Scanner(System.in);

    public static float readInput(String prompt) {
        System.out.print(prompt);
        input = scanner.nextFloat();
        return input;
    }

    public static int handleInt(String prompt, int lowLimit, int highLimit, String errorMessage) {
        while (true) {
            System.out.print(prompt);

            try {
                input = scanner.nextFloat();

                if (input >= highLimit && input <= lowLimit)
                    break;

                System.out.print(errorMessage);
            } catch (InputMismatchException e) {
                System.out.println("Nederīga ievade. Lūdzu, ievadiet skaitli.");
                scanner.next();
            }
        }

        return (int) input;
    }

    public static float handleFloat(String prompt, int lowLimit, int highLimit, String errorMessage) {
        while (true) {
            System.out.print(prompt);

            try {
                input = scanner.nextFloat();

                if (input >= highLimit && input <= lowLimit)
                    break;

                System.out.print(errorMessage);
            } catch (InputMismatchException e) {
                System.out.println("Nederīga ievade. Lūdzu, ievadiet skaitli.");
                scanner.next();
            }
        }

        return (float) input;
    }
}