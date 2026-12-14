import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Formatter;
import java.util.Locale;

/**
 * Creates an invoice containing the order and delivery details.
 */
public class Invoice {

  /**
   * Saves the invoice or delivery unavailable message to invoice.txt.
   *
   * @param customer   the customer receiving the order
   * @param restaurant the restaurant preparing the meals
   * @param order      the order containing the meals, instructions and total
   * @param driverName the selected driver's name, or an empty string if delivery is unavailable
   * @throws IOException if the invoice file cannot be created or written
   */
  public static void writeInvoice(Customer customer, Restaurant restaurant,
                                  Order order, String driverName) throws IOException {
    String text = createInvoiceText(customer, restaurant, order, driverName);
    Files.writeString(Paths.get("invoice.txt"), text);
  }

  /**
   * Formats the order and delivery details for the invoice.
   *
   * @param customer   the customer receiving the order
   * @param restaurant the restaurant preparing the meals
   * @param order      the order containing the meals, instructions and total
   * @param driverName the selected driver's name, or an empty string if delivery is unavailable
   * @return the complete invoice text or a message explaining that delivery is unavailable
   */
  private static String createInvoiceText(Customer customer, Restaurant restaurant,
                                          Order order, String driverName) {
    if (driverName.isEmpty()) {
      return "Sorry! Our drivers are too far away from you "
          + "to be able to deliver to your location." + System.lineSeparator();
    }

    try (Formatter invoice = new Formatter(Locale.US)) {
      invoice.format("Order number %s%n", order.getOrderNumber());
      invoice.format("%s%n", customer.getInvoiceDetails());
      invoice.format("Location: %s%n%n", customer.getCity());

      invoice.format("You have ordered the following from %s in %s:%n%n",
          restaurant.getName(), restaurant.getCity());

      invoice.format("%s%n", order.getMealDetails());

      invoice.format("Special instructions: %s%n%n", order.getInstructions());
      invoice.format("Total: R%.2f%n%n", order.getTotal());

      invoice.format("%s is nearest to the restaurant and so will be "
          + "delivering your order to you at:%n%n", driverName);

      invoice.format("%s%n%n", customer.getAddress());

      invoice.format("%s%n", restaurant.getContactMessage());
      return invoice.toString();
    }
  }
}