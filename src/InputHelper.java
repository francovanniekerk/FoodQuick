import java.util.Scanner;

/**
 * Provides reusable methods for reading and validating user input.
 */
public class InputHelper {
  /**
   * Displays a prompt and reads one line of text.
   *
   * @param input   the scanner used to read console input
   * @param message the prompt displayed to the user
   * @return the text without leading or trailing spaces, which may be empty
   */
  public static String readInput(Scanner input, String message) {
    System.out.print(message);
    return input.nextLine().trim();
  }

  /**
   * Repeats the prompt until the user enters a non-blank value.
   *
   * @param input   the scanner used to read console input
   * @param message the prompt displayed to the user
   * @return the trimmed text entered by the user
   */
  public static String readRequired(Scanner input, String message) {
    while (true) {
      String value = readInput(input, message);

      if (!value.isEmpty()) {
        return value;
      }

      System.out.println("This field is required.");
    }
  }

  /**
   * Asks for a whole number and repeats the prompt if the input is invalid.
   *
   * @param input   the scanner used to read console input
   * @param message the prompt displayed to the user
   * @return a whole number greater than zero
   */
  public static int readInteger(Scanner input, String message) {
    while (true) {
      try {
        int number = Integer.parseInt(readInput(input, message));

        if (number > 0) {
          return number;
        }

        System.out.println("Please enter a number greater than zero.");
      } catch (NumberFormatException e) {
        System.out.println("Invalid input. Please enter a whole number.");
      }
    }
  }

  /**
   * Asks for a meal price and repeats the prompt if the input is invalid.
   *
   * @param input   the scanner used to read console input
   * @param message the prompt displayed to the user
   * @return a positive, finite price in rand
   */
  public static double readDouble(Scanner input, String message) {
    while (true) {
      try {
        double number = Double.parseDouble(readInput(input, message));

        if (number > 0 && Double.isFinite(number)) {
          return number;
        }

        System.out.println("Please enter a valid number greater than zero.");
      } catch (NumberFormatException e) {
        System.out.println("Invalid input. Please enter a valid price.");
      }
    }
  }
}