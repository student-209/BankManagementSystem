package serviceimpl;


import dao.TransactionDAO;

import daoimpl.TransactionDAOImpl;

import model.Transaction;

import service.TransactionService;


import java.util.List;


public class TransactionServiceImpl
        implements TransactionService {


    private TransactionDAO dao;


    public TransactionServiceImpl() {

        dao =
                new TransactionDAOImpl();

    }


    @Override
    public boolean addTransaction(
            Transaction transaction) {


        return dao.addTransaction(transaction);

    }


    @Override
    public List<Transaction>
    getTransactionsByAccount(
            long accountNo) {


        return dao
                .getTransactionsByAccount(
                        accountNo
                );


    }


}