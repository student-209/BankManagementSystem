package service;


import model.Customer;
import exception.CustomerNotFoundException;


public interface CustomerService {


    boolean registerCustomer(Customer customer)
            throws Exception;


    Customer loginCustomer(
            String email,
            String password
    )
            throws CustomerNotFoundException;


    Customer getCustomerById(
            int customerId
    )
            throws CustomerNotFoundException;


    boolean updateCustomer(
            Customer customer
    )
            throws CustomerNotFoundException;


    boolean deleteCustomer(
            int customerId
    )
            throws CustomerNotFoundException;


}