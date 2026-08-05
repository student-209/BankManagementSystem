package menu;


import model.Customer;

import service.CustomerService;

import serviceimpl.CustomerServiceImpl;
import menu.AccountMenu;

import java.util.Scanner;


public class CustomerMenu {


    private Scanner sc;

    private CustomerService customerService;


    public CustomerMenu() {


        sc = new Scanner(System.in);


        customerService =
                new CustomerServiceImpl();


    }


    public void showMenu() {


        while (true) {


            System.out.println("\n===== CUSTOMER MENU =====");


            System.out.println("1. Register Customer");

            System.out.println("2. Login Customer");

            System.out.println("3. Exit");


            System.out.print("Enter choice: ");


            int choice =
                    sc.nextInt();


            switch (choice) {


                case 1:

                    registerCustomer();

                    break;


                case 2:

                    loginCustomer();

                    break;


                case 3:

                    System.out.println(
                            "Thank You"
                    );

                    return;


                default:

                    System.out.println(
                            "Invalid Choice"
                    );


            }


        }


    }


    private void registerCustomer() {


        try {


            sc.nextLine();


            Customer customer =
                    new Customer();


            System.out.print(
                    "Enter Name: "
            );

            customer.setName(
                    sc.nextLine()
            );


            System.out.print(
                    "Enter Email: "
            );

            customer.setEmail(
                    sc.nextLine()
            );


            System.out.print(
                    "Enter Phone: "
            );

            customer.setPhone(
                    sc.nextLine()
            );


            System.out.print(
                    "Enter Address: "
            );


            customer.setAddress(
                    sc.nextLine()
            );


            System.out.print(
                    "Enter Password: "
            );


            customer.setPassword(
                    sc.nextLine()
            );


            boolean result =
                    customerService
                            .registerCustomer(customer);


            if (result) {


                System.out.println(
                        "Customer Registered Successfully"
                );


            }


        } catch (Exception e) {


            System.out.println(
                    e.getMessage()
            );


        }


    }


    private void loginCustomer() {

        try {


            sc.nextLine();


            System.out.print(
                    "Enter Email: "
            );

            String email =
                    sc.nextLine();


            System.out.print(
                    "Enter Password: "
            );

            String password =
                    sc.nextLine();


            Customer customer =
                    customerService.loginCustomer(
                            email,
                            password
                    );


            if (customer != null) {


                System.out.println(
                        "\nLogin Successful"
                );


                System.out.println(
                        "Welcome "
                                + customer.getName()
                );


                AccountMenu accountMenu =
                        new AccountMenu(customer.getCustomerId());


                accountMenu.showMenu();


            } else {


                System.out.println(
                        "Invalid Email or Password"
                );


            }


        } catch (Exception e) {


            System.out.println(
                    e.getMessage()
            );


        }


    }


}