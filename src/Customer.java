import java.util.Scanner;

/**
 * Stores the customer's contact and delivery details.
 */
public class Customer {
  private String name;
  private String phoneNumber;
  private String address;
  private String city;
  private String email;

  /**
   * Creates a customer using the supplied details.
   */
  public Customer(String name, String phoneNumber, String address,
                  String city, String email) {
    this.name = name;
    this.phoneNumber = phoneNumber;
    this.address = address;
    this.city = city;
    this.email = email;
  }

  /**
   * Prompts the user for the customer's details.
   *
   * @param input the scanner used to read console input
   * @return a new customer containing the entered details
   */
  public static Customer readFrom(Scanner input) {
    System.out.println("\nCustomer details");

    String name = InputHelper.readRequired(input, "Enter the customer's name: ");
    String phoneNumber = InputHelper.readRequired(input,
        "Enter the customer's phone number: ");
    String address = InputHelper.readRequired(input,
        "Enter the delivery address, including the suburb: ");
    String city = InputHelper.readRequired(input, "Enter the customer's city: ");
    String email = InputHelper.readRequired(input, "Enter the customer's email address: ");

    return new Customer(name, phoneNumber, address, city, email);
  }

  /**
   * Returns the address used for delivery.
   *
   * @return the customer's delivery address
   */
  public String getAddress() {
    return address;
  }

  /**
   * Returns the city used to check delivery coverage.
   *
   * @return the customer's city
   */
  public String getCity() {
    return city;
  }

  /**
   * Formats the customer details for the invoice.
   *
   * @return the customer's name, email address and phone number on separate lines
   */
  public String getInvoiceDetails() {
    String details = "Customer: " + name;
    details += "\nEmail: " + email;
    details += "\nPhone number: " + phoneNumber;

    return details;
  }
}