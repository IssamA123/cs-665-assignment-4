/**
 * Name: Issam Alaga
 * Course: CS-665 Software Designs & Patterns
 * Date: 04/02/2026
 * File Name: CustomerDataViaHttps.java
 * Description: This interface represents the new system API for accessing
 *              customer data via a secure HTTPS connection to a REST API.
 */

package edu.bu.met.cs665.adapter;

/**
 * This interface represents the new HTTPS system for retrieving customer data.
 * It defines the contract that the new system must follow.
 */
public interface CustomerDataViaHttps {

  /**
   * Prints the customer information for the given customer id.
   *
   * @param customerId the unique identifier of the customer
   */
  void printCustomer(int customerId);

  /**
   * Retrieves a Customer object from the new HTTPS system by customer id.
   *
   * @param customerId the unique identifier of the customer
   * @return Customer the customer object retrieved via HTTPS
   */
  Customer getCustomerViaHttps(int customerId);

}