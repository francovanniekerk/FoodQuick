import java.util.Scanner;

/**
 * Stores the details of the restaurant preparing the order.
 */
public class Restaurant {
  private String name;
  private String city;
  private String phoneNumber;

  /**
   * Creates a restaurant using the supplied details.
   */
  public Restaurant(String name, String city, String phoneNumber) {
    this.name = name;
    this.city = city;
    this.phoneNumber = phoneNumber;
  }

  /**
   * Prompts the user for the restaurant's details.
   *
   * @param input the scanner used to read console input
   * @return a new restaurant containing the entered details
   */
  public static Restaurant readFrom(Scanner input) {
    System.out.println("\nRestaurant details");

    String name = InputHelper.readRequired(input, "Enter the restaurant's name: ");
    String city = InputHelper.readRequired(input, "Enter the restaurant's city: ");
    String phoneNumber = InputHelper.readRequired(input,
        "Enter the restaurant's phone number: ");

    return new Restaurant(name, city, phoneNumber);
  }

  /**
   * Returns the restaurant name shown on the invoice.
   *
   * @return the restaurant's name
   */
  public String getName() {
    return name;
  }

  /**
   * Returns the city used to find a driver for the restaurant.
   *
   * @return the restaurant's city
   */
  public String getCity() {
    return city;
  }

  /**
   * Creates the contact message shown at the end of the invoice.
   *
   * @return a message containing the restaurant's phone number
   */
  public String getContactMessage() {
    return "If you need to contact the restaurant, their number is "
        + phoneNumber + ".";
  }
}