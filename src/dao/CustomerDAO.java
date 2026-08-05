package dao;

import model.Customer;

public interface CustomerDAO {

    // Register a new customer
    boolean registerCustomer(Customer customer);

    // Login using email and password
    Customer loginCustomer(String email, String password);

    // Find customer by ID
    Customer getCustomerById(int customerId);

    // Update customer details
    boolean updateCustomer(Customer customer);

    // Delete customer
    boolean deleteCustomer(int customerId);
}