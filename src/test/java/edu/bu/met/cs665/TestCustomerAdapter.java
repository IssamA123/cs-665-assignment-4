/**
 * Name: Issam Alaga
 * Course: CS-665 Software Designs & Patterns
 * Date: 04/02/2026
 * File Name: TestCustomerAdapter.java
 * Description: This class contains JUnit tests to verify the functionality
 *              of the Adapter pattern implementation for the customer data
 *              systems.
 */

package edu.bu.met.cs665;

import edu.bu.met.cs665.adapter.Customer;
import edu.bu.met.cs665.adapter.CustomerDataAdapter;
import edu.bu.met.cs665.adapter.CustomerDataViaHttps;
import edu.bu.met.cs665.adapter.UsbCustomerDataImpl;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * This class tests the CustomerDataAdapter to verify that the legacy USB
 * system is correctly adapted to the new HTTPS interface.
 */
public class TestCustomerAdapter {

  /**
   * Tests that the adapter returns a non-null customer object.
   */
  @Test
  public void testAdapterReturnsCustomer() {
    CustomerDataViaHttps adapter = new CustomerDataAdapter(new UsbCustomerDataImpl());
    Customer customer = adapter.getCustomerViaHttps(1);
    assertNotNull(customer);
  }

  /**
   * Tests that the adapter returns a customer with the correct id.
   */
  @Test
  public void testAdapterReturnsCorrectCustomerId() {
    CustomerDataViaHttps adapter = new CustomerDataAdapter(new UsbCustomerDataImpl());
    Customer customer = adapter.getCustomerViaHttps(1);
    assertEquals(1, customer.getId());
  }

  /**
   * Tests that the adapter returns a customer with the correct name.
   */
  @Test
  public void testAdapterReturnsCorrectCustomerName() {
    CustomerDataViaHttps adapter = new CustomerDataAdapter(new UsbCustomerDataImpl());
    Customer customer = adapter.getCustomerViaHttps(1);
    assertEquals("Test Customer", customer.getName());
  }

  /**
   * Tests that the adapter returns a customer with the correct email.
   */
  @Test
  public void testAdapterReturnsCorrectCustomerEmail() {
    CustomerDataViaHttps adapter = new CustomerDataAdapter(new UsbCustomerDataImpl());
    Customer customer = adapter.getCustomerViaHttps(1);
    assertEquals("test@email.com", customer.getEmail());
  }

  /**
   * Tests that the adapter printCustomer method runs without errors.
   */
  @Test
  public void testAdapterPrintCustomer() {
    CustomerDataViaHttps adapter = new CustomerDataAdapter(new UsbCustomerDataImpl());
    try {
      adapter.printCustomer(1);
    } catch (Exception e) {
      fail("printCustomer threw an exception: " + e.getMessage());
    }
  }

}