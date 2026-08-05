package serviceimpl;


import dao.CustomerDAO;
import daoimpl.CustomerDAOImpl;

import exception.CustomerNotFoundException;

import model.Customer;

import service.CustomerService;


public class CustomerServiceImpl
        implements CustomerService {


    private CustomerDAO customerDAO;


    public CustomerServiceImpl() {

        customerDAO = new CustomerDAOImpl();

    }


    @Override
    public boolean registerCustomer(Customer customer)
            throws Exception {


        // Name validation

        if (customer.getName() == null ||
                customer.getName().trim().isEmpty()) {


            throw new Exception(
                    "Name cannot be empty"
            );

        }


        // Email validation

        if (customer.getEmail() == null ||
                !customer.getEmail().contains("@")) {


            throw new Exception(
                    "Invalid Email"
            );

        }


        // Password validation

        if (customer.getPassword() == null ||
                customer.getPassword().length() < 5) {


            throw new Exception(
                    "Password must contain minimum 5 characters"
            );

        }


        boolean result =
                customerDAO.registerCustomer(customer);


        if (!result) {


            throw new Exception(
                    "Customer registration failed"
            );


        }


        return true;


    }


    @Override
    public Customer loginCustomer(
            String email,
            String password)
            throws CustomerNotFoundException {


        Customer customer =
                customerDAO.loginCustomer(
                        email,
                        password
                );


        if (customer == null) {


            throw new CustomerNotFoundException(
                    "Invalid Email or Password"
            );


        }


        return customer;


    }


    @Override
    public Customer getCustomerById(
            int customerId)
            throws CustomerNotFoundException {


        Customer customer =
                customerDAO.getCustomerById(customerId);


        if (customer == null) {


            throw new CustomerNotFoundException(
                    "Customer not found"
            );


        }


        return customer;


    }


    @Override
    public boolean updateCustomer(
            Customer customer)
            throws CustomerNotFoundException {


        boolean result =
                customerDAO.updateCustomer(customer);


        if (!result) {


            throw new CustomerNotFoundException(
                    "Customer update failed"
            );


        }


        return true;


    }


    @Override
    public boolean deleteCustomer(
            int customerId)
            throws CustomerNotFoundException {


        boolean result =
                customerDAO.deleteCustomer(customerId);


        if (!result) {


            throw new CustomerNotFoundException(
                    "Customer deletion failed"
            );


        }


        return true;


    }


}