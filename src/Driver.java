import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * Finds an available driver with the smallest delivery load.
 */
public class Driver {
  /**
   * Finds the least busy driver in the restaurant's city.
   * Delivery also requires a valid driver in the customer's city.
   *
   * @param restaurantCity the city where the restaurant prepares the order
   * @param customerCity   the city where the customer wants the order delivered
   * @return the selected driver's name, or an empty string if delivery is unavailable
   * @throws FileNotFoundException if driver-info.txt cannot be opened
   */
  public static String findDriver(String restaurantCity, String customerCity)
      throws FileNotFoundException {
    String selectedDriver = "";
    int lowestDeliveryLoad = Integer.MAX_VALUE;
    boolean customerCityCovered = false;

    File drivers = new File("driver-info.txt");

    try (Scanner driverFile = new Scanner(drivers)) {
      while (driverFile.hasNextLine()) {
        String line = driverFile.nextLine();

        // The -1 keeps the last field even when the load is missing.
        String[] details = line.split(",", -1);

        // Skip lines that do not contain all three fields.
        if (details.length != 3) {
          continue;
        }

        String driverName = details[0].trim();
        String driverCity = details[1].trim();
        int load = readLoad(details[2].trim());

        // Only a usable driver can provide coverage or receive an order.
        if (driverName.isEmpty() || driverCity.isEmpty() || load < 0) {
          continue;
        }

        if (driverCity.equalsIgnoreCase(customerCity)) {
          customerCityCovered = true;
        }

        if (!driverCity.equalsIgnoreCase(restaurantCity)) {
          continue;
        }

        // Keep the first driver if two loads are equal.
        if (selectedDriver.isEmpty() || load < lowestDeliveryLoad) {
          lowestDeliveryLoad = load;
          selectedDriver = driverName;
        }
      }
    }

    if (!customerCityCovered) {
      return "";
    }

    return selectedDriver;
  }

  /**
   * Converts the driver's delivery load to a whole number.
   *
   * @param loadText the delivery load read from the driver's record
   * @return the parsed integer, or -1 if the text cannot be parsed as an integer
   */
  private static int readLoad(String loadText) {
    try {
      return Integer.parseInt(loadText);
    } catch (NumberFormatException e) {
      return -1;
    }
  }
}