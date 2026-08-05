//import java.sql.*;
//import util.DBConnection;
//
//public class Main {
//    public static void main(String[] args) {
//
//        try {
//            Connection con = DBConnection.getConnection();
//            if (con != null) {
//                System.out.println(
//                        "Database Connected Successfully"
//                );
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//
//        }
//
//    }
//}
/// ///------------ customer check
//import dao.CustomerDAO;
//import daoimpl.CustomerDAOImpl;
//import model.Customer;
//
//
//public class Main {
//
//
//    public static void main(String args[]) {
//
//
//        Customer customer =
//                new Customer();
//
//
//        customer.setName("Rutuja");
//
//        customer.setEmail("rutuja@gmail.com");
//
//        customer.setPhone("9876543210");
//
//        customer.setAddress("Kolhapur");
//
//        customer.setPassword("12345");
//
//
//        CustomerDAO dao =
//                new CustomerDAOImpl();
//
//
//        boolean result =
//                dao.registerCustomer(customer);
//
//
//        if (result) {
//
//            System.out.println(
//                    "Customer Registered Successfully"
//            );
//
//        } else {
//
//            System.out.println(
//                    "Registration Failed"
//            );
//
//        }
//
//
//    }
//
//}

//----------- registraion check
//
//import model.Customer;
//import service.CustomerService;
//import serviceimpl.CustomerServiceImpl;
//
//
//public class Main {
//
//
//    public static void main(String args[]) {
//
//
//        Customer customer =
//                new Customer();
//
//
//        customer.setName("Amit");
//
//        customer.setEmail(
//                "amit@gmail.com"
//        );
//
//        customer.setPhone(
//                "9999999999"
//        );
//
//        customer.setAddress(
//                "Pune"
//        );
//
//        customer.setPassword(
//                "12345"
//        );
//
//
//        CustomerService service =
//                new CustomerServiceImpl();
//
//
//        boolean result =
//                service.registerCustomer(customer);
//
//
//        if (result) {
//
//            System.out.println(
//                    "Registration Successful"
//            );
//
//        } else {
//
//            System.out.println(
//                    "Registration Failed"
//            );
//
//        }
//
//
//    }
//
//}


//import model.Customer;
//
//import service.CustomerService;
//
//import serviceimpl.CustomerServiceImpl;
//
//
//public class Main {
//
//
//    public static void main(String[] args) {
//
//
//        try {
//
//
//            CustomerService service =
//                    new CustomerServiceImpl();
//
//
//            Customer customer =
//                    service.loginCustomer(
//                            "wrong@gmail.com",
//                            "12345"
//                    );
//
//
//            System.out.println(customer);
//
//
//        } catch (Exception e) {
//
//
//            System.out.println(
//                    e.getMessage()
//            );
//
//
//        }
//
//
//    }
//
//}

//
//import menu.CustomerMenu;
//
//
//public class Main {
//
//
//    public static void main(String[] args) {
//
//
//        CustomerMenu menu =
//                new CustomerMenu();
//
//
//        menu.showMenu();
//
//
//    }
//
//
//}

//
//import model.Account;
//import service.AccountService;
//import serviceimpl.AccountServiceImpl;
//import util.AccountGenerator;
//
//import java.time.LocalDate;
//
//
//public class Main {
//
//
//    public static void main(String[] args) {
//
//
//        Account account =
//                new Account();
//
//
//        account.setAccountNo(
//                AccountGenerator.generateAccountNumber()
//        );
//
//
//        account.setCustomerId(1);
//
//
//        account.setAccountType(
//                "SAVINGS"
//        );
//
//
//        account.setBalance(1000);
//
//
//        account.setStatus(
//                "ACTIVE"
//        );
//
//
//        account.setCreatedDate(
//                LocalDate.now()
//        );
//
//
//        AccountService service =
//                new AccountServiceImpl();
//
//
//        boolean result =
//                service.createAccount(account);
//
//
//        System.out.println(
//                "Account Created : "
//                        + result
//        );
//
//
//        System.out.println(
//                "Account Number : "
//                        + account.getAccountNo()
//        );
//
//
//    }
//
//}
//
//import menu.AccountMenu;
//
//
//public class Main {
//
//    public static void main(String[] args) {
//
//
//        AccountMenu menu =
//                new AccountMenu();
//
//
//        menu.showMenu();
//
//
//    }
//
//}

import menu.CustomerMenu;

public class Main {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("   BANK MANAGEMENT SYSTEM");
        System.out.println("========================================");

        CustomerMenu customerMenu = new CustomerMenu();
        customerMenu.showMenu();
    }
}