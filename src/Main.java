import java.io.IOException;
import java.util.Scanner;

/**
 * A program that captures a Food Quick order, assigns a driver
 * and generates an invoice.
 */
public class Main {
  public static void main(String[] args) {
    try (Scanner input = new Scanner(System.in)) {
      System.out.println("Food Quick");

      String orderNumber = InputHelper.readRequired(input, "Enter the order number: ");

      // Collect customer and restaurant details.
      Customer customer = Customer.readFrom(input);
      Restaurant restaurant = Restaurant.readFrom(input);

      // Collect meal details and calculate the total cost.
      Order order = Order.readFrom(input, orderNumber);

      // Find the least busy driver in the restaurant's city.
      String driverName = Driver.findDriver(restaurant.getCity(), customer.getCity());

      Invoice.writeInvoice(customer, restaurant, order, driverName);

      System.out.println("Invoice saved to invoice.txt.");
    } catch (IOException e) {
      System.out.println("File error: " + e.getMessage());
    }
  }
}