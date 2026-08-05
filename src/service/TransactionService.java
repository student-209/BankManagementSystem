package service;


import model.Transaction;

import java.util.List;


public interface TransactionService {


    boolean addTransaction(
            Transaction transaction
    );


    List<Transaction>
    getTransactionsByAccount(
            long accountNo
    );


}