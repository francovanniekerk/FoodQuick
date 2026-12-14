import java.util.Locale;
import java.util.Scanner;

/**
 * Stores the meal details and total cost of a customer's order.
 */
public class Order {
  private String orderNumber;
  private String mealDetails;
  private String instructions;
  private double total;

  /**
   * Creates an order using the supplied details.
   */
  public Order(String orderNumber, String mealDetails, String instructions,
               double total) {
    this.orderNumber = orderNumber;
    this.mealDetails = mealDetails;
    this.instructions = instructions;
    this.total = total;
  }

  /**
   * Collects the meals and preparation instructions and calculates the total.
   *
   * @param input       the scanner used to read console input
   * @param orderNumber the number identifying the order
   * @return a new order containing the supplied order number and meal details
   */
  public static Order readFrom(Scanner input, String orderNumber) {
    System.out.println("\nMeal details");

    int numberOfMeals = InputHelper.readInteger(input,
        "How many different meals are being ordered? ");

    String mealDetails = "";
    double total = 0.0;

    for (int i = 1; i <= numberOfMeals; i++) {
      System.out.println("\nMeal " + i);

      String mealName = InputHelper.readRequired(input, "Enter the meal name: ");
      int quantity = InputHelper.readInteger(input, "Enter the quantity: ");
      double price = InputHelper.readDouble(input, "Enter the price of one meal: ");

      // Calculate the cost of the meal and add it to the order total.
      double mealTotal = quantity * price;
      total += mealTotal;

      // Format the meal information for the invoice.
      mealDetails += String.format(Locale.US, "%d x %s (R%.2f)%n",
          quantity, mealName, price);
    }

    String instructions = InputHelper.readInput(input,
        "\nEnter any special preparation instructions: ");

    return new Order(orderNumber, mealDetails, instructions, total);
  }

  /**
   * Returns the number shown at the top of the invoice.
   *
   * @return the order number
   */
  public String getOrderNumber() {
    return orderNumber;
  }

  /**
   * Returns the meal list for the invoice.
   *
   * @return one formatted line per meal with its quantity, name and unit price
   */
  public String getMealDetails() {
    return mealDetails;
  }

  /**
   * Returns any special preparation instructions.
   *
   * @return the instructions, or an empty string if none were given
   */
  public String getInstructions() {
    return instructions;
  }

  /**
   * Returns the total cost of all meals in the order.
   *
   * @return the order total in rand
   */
  public double getTotal() {
    return total;
  }
}