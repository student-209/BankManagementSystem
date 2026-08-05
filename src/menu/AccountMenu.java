

package menu;

import model.Transaction;

import service.TransactionService;

import serviceimpl.TransactionServiceImpl;
import model.Account;

import service.AccountService;
import serviceimpl.AccountServiceImpl;

import util.AccountGenerator;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;


public class AccountMenu {


    private final int customerId;

    private static final Scanner sc =
            new Scanner(System.in);


    private final AccountService service;


    public AccountMenu(int customerId) {

        this.customerId = customerId;

        service = new AccountServiceImpl();

    }


    public void showMenu() {


        while (true) {


            System.out.println("\n==================================");
            System.out.println("          ACCOUNT MENU");
            System.out.println("==================================");

            System.out.println("1. View My Accounts");
            System.out.println("2. Open New Account");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Check Balance");
            System.out.println("6. Transfer Money");
            System.out.println("7. View Transaction History");
            System.out.println("8. Exit");


            System.out.print(
                    "Enter Choice : "
            );


            int choice =
                    sc.nextInt();


            switch (choice) {


                case 1:
                    viewAccounts();
                    break;


                case 2:
                    createAccount();
                    break;


                case 3:
                    deposit();
                    break;


                case 4:
                    withdraw();
                    break;


                case 5:
                    checkBalance();
                    break;


                case 6:
                    transferMoney();
                    break;


                case 7:

                    viewTransactions();

                    break;


                case 8:

                    System.out.println(
                            "Logging Out..."
                    );

                    return;


                default:

                    System.out.println(
                            "Invalid Choice"
                    );

            }

        }

    }


    private void viewAccounts() {


        try {


            List<Account> accounts =
                    service.getAccountsByCustomerId(
                            customerId
                    );


            System.out.println(
                    "\n===== MY ACCOUNTS ====="
            );


            if (accounts.isEmpty()) {


                System.out.println(
                        "No Account Found"
                );

                return;

            }


            for (Account account : accounts) {


                System.out.println(
                        "Account Number : "
                                + account.getAccountNo()
                );


                System.out.println(
                        "Account Type : "
                                + account.getAccountType()
                );


                System.out.println(
                        "Balance : ₹"
                                + account.getBalance()
                );


                System.out.println(
                        "Status : "
                                + account.getStatus()
                );


                System.out.println(
                        "-------------------------"
                );


            }


        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );

        }

    }


    private void createAccount() {


        try {


            Account account =
                    new Account();


            account.setAccountNo(
                    AccountGenerator.generateAccountNumber()
            );


            account.setCustomerId(
                    customerId
            );


            System.out.print(
                    "Enter Account Type : "
            );


            account.setAccountType(
                    sc.next()
            );


            System.out.print(
                    "Enter Opening Balance : "
            );


            account.setBalance(
                    sc.nextDouble()
            );


            account.setStatus(
                    "ACTIVE"
            );


            account.setCreatedDate(
                    LocalDate.now()
            );


            boolean result =
                    service.createAccount(account);


            if (result) {


                System.out.println(
                        "Account Created Successfully"
                );


                System.out.println(
                        "Account Number : "
                                + account.getAccountNo()
                );

            }


        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );

        }


    }


    private void deposit() {


        try {


            long accountNo =
                    selectAccount();


            if (accountNo == 0)
                return;


            System.out.print(
                    "Enter Amount : "
            );


            double amount =
                    sc.nextDouble();


            boolean result =
                    service.deposit(
                            accountNo,
                            amount
                    );


            System.out.println(
                    result ?
                            "Deposit Successful" :
                            "Deposit Failed"
            );


        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );

        }


    }


    private void withdraw() {


        try {


            long accountNo =
                    selectAccount();


            if (accountNo == 0)
                return;


            System.out.print(
                    "Enter Amount : "
            );


            double amount =
                    sc.nextDouble();


            boolean result =
                    service.withdraw(
                            accountNo,
                            amount
                    );


            System.out.println(
                    result ?
                            "Withdrawal Successful" :
                            "Withdrawal Failed"
            );


        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );

        }


    }


    private void checkBalance() {


        try {


            long accountNo =
                    selectAccount();


            if (accountNo == 0)
                return;


            double balance =
                    service.checkBalance(
                            accountNo
                    );


            System.out.println(
                    "Available Balance : ₹"
                            + balance
            );


        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );

        }


    }


    private void transferMoney() {


        try {


            System.out.print(
                    "Sender Account Number : "
            );


            long sender =
                    sc.nextLong();


            System.out.print(
                    "Receiver Account Number : "
            );


            long receiver =
                    sc.nextLong();


            System.out.print(
                    "Amount : "
            );


            double amount =
                    sc.nextDouble();


            boolean result =
                    service.transferMoney(
                            sender,
                            receiver,
                            amount
                    );


            System.out.println(
                    result ?
                            "Transfer Successful" :
                            "Transfer Failed"
            );


        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );

        }


    }


    private long selectAccount() {


        try {


            List<Account> accounts =
                    service.getAccountsByCustomerId(
                            customerId
                    );


            if (accounts.isEmpty()) {


                System.out.println(
                        "No Account Available"
                );


                return 0;

            }


            System.out.println(
                    "\n===== SELECT ACCOUNT ====="
            );


            for (int i = 0; i < accounts.size(); i++) {


                Account acc =
                        accounts.get(i);


                System.out.println(
                        (i + 1)
                                + ". "
                                + acc.getAccountNo()
                                + " - "
                                + acc.getAccountType()
                );


            }


            System.out.print(
                    "Select Account : "
            );


            int choice =
                    sc.nextInt();


            if (choice < 1 || choice > accounts.size()) {


                System.out.println(
                        "Invalid Account Selection"
                );


                return 0;

            }


            return accounts
                    .get(choice - 1)
                    .getAccountNo();


        } catch (Exception e) {


            System.out.println(
                    e.getMessage()
            );


        }


        return 0;

    }

    private void viewTransactions() {


        try {


            long accountNo =
                    selectAccount();


            if (accountNo == 0) {

                return;

            }


            TransactionService transactionService =
                    new TransactionServiceImpl();


            List<Transaction> transactions =
                    transactionService
                            .getTransactionsByAccount(
                                    accountNo
                            );


            System.out.println(
                    "\n========== TRANSACTION HISTORY =========="
            );


            if (transactions.isEmpty()) {


                System.out.println(
                        "No Transactions Found"
                );


                return;

            }


            for (Transaction transaction : transactions) {


                System.out.println(
                        "Transaction ID : "
                                + transaction.getTransactionId()
                );


                System.out.println(
                        "Type : "
                                + transaction.getTransactionType()
                );


                System.out.println(
                        "Amount : ₹"
                                + transaction.getAmount()
                );


                System.out.println(
                        "Description : "
                                + transaction.getDescription()
                );


                System.out.println(
                        "-----------------------------------------"
                );


            }


        } catch (Exception e) {


            System.out.println(
                    e.getMessage()
            );


        }


    }

}