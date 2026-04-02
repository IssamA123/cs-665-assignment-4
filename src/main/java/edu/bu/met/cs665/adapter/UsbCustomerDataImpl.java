/**
 * Name: Issam Alaga
 * Course: CS-665 Software Designs & Patterns
 * Date: 04/02/2026
 * File Name: UsbCustomerDataImpl.java
 * Description: This class is the concrete implementation of the legacy USB
 *              system. It simulates retrieving customer data via a USB
 *              connection using a mock customer object.
 */

package edu.bu.met.cs665.adapter;

/**
 * This class implements the CustomerDataViaUsb interface and represents
 * the legacy system that retrieves customer data via USB connection.
 */
public class UsbCustomerDataImpl implements CustomerDataViaUsb {

  /**
   * Prints the customer information retrieved from the legacy USB system.
   *
   * @param customerId the unique identifier of the customer
   */
  @Override
  public void printCustomer(int customerId) {
    Customer customer = getCustomerViaUsb(customerId);
    System.out.println("[USB System] " + customer.toString());
  }

  /**
   * Retrieves a mock Customer object from the USB system by customer id.
   *
   * @param customerId the unique identifier of the customer
   * @return Customer a mock customer object
   */
  @Override
  public Customer getCustomerViaUsb(int customerId) {
    return new Customer(customerId, "Test Customer", "test@email.com");
  }

}