/**
 * Name: Issam Alaga
 * Course: CS-665 Software Designs & Patterns
 * Date: 04/02/2026
 * File Name: CustomerDataAdapter.java
 * Description: This class is the Adapter that bridges the legacy USB system
 *              with the new HTTPS system. It implements the new system's
 *              interface while internally using the legacy USB system's API,
 *              following the Object Adapter design pattern.
 */

package edu.bu.met.cs665.adapter;

/**
 * This class acts as an adapter between the legacy USB customer data system
 * and the new HTTPS customer data system. It implements CustomerDataViaHttps
 * (the Target interface) and wraps an instance of CustomerDataViaUsb
 * (the Adaptee) using composition.
 */
public class CustomerDataAdapter implements CustomerDataViaHttps {

  private final CustomerDataViaUsb usbCustomerData;

  /**
   * Constructor for CustomerDataAdapter.
   * Takes a legacy USB system instance and wraps it.
   *
   * @param usbCustomerData the legacy USB customer data system to adapt
   */
  public CustomerDataAdapter(CustomerDataViaUsb usbCustomerData) {
    this.usbCustomerData = usbCustomerData;
  }

  /**
   * Prints the customer information by delegating to the legacy USB system.
   *
   * @param customerId the unique identifier of the customer
   */
  @Override
  public void printCustomer(int customerId) {
    usbCustomerData.printCustomer(customerId);
  }

  /**
   * Retrieves a Customer object via the new HTTPS interface by internally
   * calling the legacy USB system's getCustomerViaUsb method.
   * This is the key adaptation — the new interface is satisfied while
   * the old system's API is used under the hood.
   *
   * @param customerId the unique identifier of the customer
   * @return Customer the customer object retrieved via the adapted USB system
   */
  @Override
  public Customer getCustomerViaHttps(int customerId) {
    return usbCustomerData.getCustomerViaUsb(customerId);
  }

}