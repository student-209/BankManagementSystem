package serviceimpl;


import dao.AccountDAO;
import daoimpl.AccountDAOImpl;

import exception.InvalidAmountException;
import exception.AccountNotFoundException;
import exception.InsufficientBalanceException;

import model.Account;

import service.AccountService;

import java.util.List;


public class AccountServiceImpl implements AccountService {


    private final AccountDAO accountDAO;


    public AccountServiceImpl() {

        accountDAO = new AccountDAOImpl();

    }


    @Override
    public boolean createAccount(Account account)
            throws Exception {


        if (account.getBalance() < 500) {

            throw new InvalidAmountException(
                    "Minimum opening balance should be 500"
            );

        }


        return accountDAO.createAccount(account);

    }


    @Override
    public Account getAccount(long accountNo)
            throws AccountNotFoundException {


        Account account =
                accountDAO.getAccountByNumber(accountNo);


        if (account == null) {

            throw new AccountNotFoundException(
                    "Account not found"
            );

        }


        return account;

    }


    @Override
    public double checkBalance(long accountNo)
            throws AccountNotFoundException {


        Account account =
                accountDAO.getAccountByNumber(accountNo);


        if (account == null) {

            throw new AccountNotFoundException(
                    "Account not found"
            );

        }


        return accountDAO.getBalance(accountNo);

    }


    @Override
    public boolean deposit(
            long accountNo,
            double amount)
            throws Exception {


        if (amount <= 0) {


            throw new InvalidAmountException(
                    "Deposit amount must be greater than zero"
            );

        }


        Account account =
                accountDAO.getAccountByNumber(accountNo);


        if (account == null) {


            throw new AccountNotFoundException(
                    "Account not found"
            );

        }


        return accountDAO.deposit(
                accountNo,
                amount
        );


    }


    @Override
    public boolean withdraw(
            long accountNo,
            double amount)
            throws Exception {


        if (amount <= 0) {


            throw new InvalidAmountException(
                    "Withdrawal amount must be greater than zero"
            );


        }


        Account account =
                accountDAO.getAccountByNumber(accountNo);


        if (account == null) {


            throw new AccountNotFoundException(
                    "Account not found"
            );


        }


        if (account.getBalance() < amount) {


            throw new InsufficientBalanceException(
                    "Insufficient Balance"
            );


        }


        return accountDAO.withdraw(
                accountNo,
                amount
        );


    }


    @Override
    public boolean transferMoney(
            long sender,
            long receiver,
            double amount)
            throws Exception {


        if (amount <= 0) {


            throw new InvalidAmountException(
                    "Transfer amount must be greater than zero"
            );


        }


        Account senderAccount =
                accountDAO.getAccountByNumber(sender);


        Account receiverAccount =
                accountDAO.getAccountByNumber(receiver);


        if (senderAccount == null) {


            throw new AccountNotFoundException(
                    "Sender account not found"
            );


        }


        if (receiverAccount == null) {


            throw new AccountNotFoundException(
                    "Receiver account not found"
            );


        }


        if (senderAccount.getBalance() < amount) {


            throw new InsufficientBalanceException(
                    "Insufficient balance"
            );


        }


        return accountDAO.transferMoney(
                sender,
                receiver,
                amount
        );

    }

    @Override
    public List<Account> getAccountsByCustomerId(int customerId) {


        return accountDAO
                .getAccountsByCustomerId(customerId);

    }


}