/**
 * Name: Issam Alaga
 * Course: CS-665 Software Designs & Patterns
 * Date: 04/02/2026
 * File Name: CustomerDataViaUsb.java
 * Description: This interface represents the legacy system API for accessing
 *              customer data via a USB connection to external disks.
 */

package edu.bu.met.cs665.adapter;

/**
 * This interface represents the legacy USB system for retrieving customer data.
 * It defines the contract that the old system must follow.
 */
public interface CustomerDataViaUsb {

  /**
   * Prints the customer information for the given customer id.
   *
   * @param customerId the unique identifier of the customer
   */
  void printCustomer(int customerId);

  /**
   * Retrieves a Customer object from the legacy USB system by customer id.
   *
   * @param customerId the unique identifier of the customer
   * @return Customer the customer object retrieved from the USB system
   */
  Customer getCustomerViaUsb(int customerId);

}