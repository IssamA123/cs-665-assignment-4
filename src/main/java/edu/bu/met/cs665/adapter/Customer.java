/**
 * Name: Issam Alaga
 * Course: CS-665 Software Designs & Patterns
 * Date: 04/02/2026
 * File Name: Customer.java
 * Description: This class represents a customer data model with basic
 *              identifying information such as id, name, and email.
 */

package edu.bu.met.cs665.adapter;

/**
 * This class represents a Customer object with an id, name, and email.
 */
public class Customer {

  private int id;
  private String name;
  private String email;

  /**
   * Constructor for Customer.
   *
   * @param id    the unique identifier for the customer
   * @param name  the name of the customer
   * @param email the email address of the customer
   */
  public Customer(int id, String name, String email) {
    this.id = id;
    this.name = name;
    this.email = email;
  }

  /**
   * Returns the customer's id.
   *
   * @return int customer id
   */
  public int getId() {
    return id;
  }

  /**
   * Returns the customer's name.
   *
   * @return String customer name
   */
  public String getName() {
    return name;
  }

  /**
   * Returns the customer's email.
   *
   * @return String customer email
   */
  public String getEmail() {
    return email;
  }

  /**
   * Returns a formatted string representation of the customer.
   *
   * @return String customer details
   */
  @Override
  public String toString() {
    return "Customer{id=" + id + ", name=" + name + ", email=" + email + "}";
  }
}