/// /package service;
/// /
/// /
/// /import model.Account;
/// /
/// /
/// /public interface AccountService {
/// /
/// /
/// /    boolean createAccount(
/// /            Account account
/// /    );
/// /
/// /
/// /    Account getAccount(
/// /            long accountNo
/// /    );
/// /
/// /
/// /    double checkBalance(
/// /            long accountNo
/// /    );
/// /
/// /
/// /}
//
//package service;
//
//
//import model.Account;
//
//
//public interface AccountService {
//
//
//    boolean createAccount(Account account);
//
//
//    Account getAccount(long accountNo);
//
//
//    double checkBalance(long accountNo);
//
//
//    boolean deposit(
//            long accountNo,
//            double amount
//    );
//
//
//    boolean withdraw(
//            long accountNo,
//            double amount
//    );
//
//    boolean transferMoney(
//            long sender,
//            long receiver,
//            double amount
//    );
//
//    boolean createAccount(Account account) throws Exception;
//
//}

package service;

import model.Account;

import java.util.List;

public interface AccountService {


    boolean createAccount(Account account)
            throws Exception;


    Account getAccount(long accountNo)
            throws Exception;


    double checkBalance(long accountNo)
            throws Exception;


    boolean deposit(
            long accountNo,
            double amount)
            throws Exception;


    boolean withdraw(
            long accountNo,
            double amount)
            throws Exception;


    boolean transferMoney(
            long sender,
            long receiver,
            double amount)
            throws Exception;

    List<Account> getAccountsByCustomerId(int customerId);


}