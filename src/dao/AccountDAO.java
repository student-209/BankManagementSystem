/// /package dao;
/// /
/// /import model.Account;
/// /
/// /public interface AccountDAO {
/// /
/// /    // Create a bank account
/// /    boolean createAccount(Account account);
/// /
/// /    // Find account by account number
/// /    Account getAccountByNumber(long accountNo);
/// /
/// /    // Deposit money
/// /    boolean deposit(long accountNo, double amount);
/// /
/// /    // Withdraw money
/// /    boolean withdraw(long accountNo, double amount);
/// /
/// /    // Get account balance
/// /    double getBalance(long accountNo);
/// /
/// /    // Close account
/// /    boolean closeAccount(long accountNo);
/// /}
//
//package dao;
//
//
//import model.Account;
//
//
//public interface AccountDAO {
//
//
//    boolean createAccount(Account account);
//
//
//    Account getAccountByNumber(long accountNo);
//
//
//    double getBalance(long accountNo);
//
//
//}

package dao;

import model.Account;

import java.util.*;


public interface AccountDAO {


    boolean createAccount(Account account);


    Account getAccountByNumber(long accountNo);


    double getBalance(long accountNo);


    boolean deposit(
            long accountNo,
            double amount
    );


    boolean withdraw(
            long accountNo,
            double amount
    );

    boolean transferMoney(
            long senderAccount,
            long receiverAccount,
            double amount
    );

    List<Account> getAccountsByCustomerId(int customerId);

}