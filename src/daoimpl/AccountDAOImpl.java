package daoimpl;


import dao.AccountDAO;
import model.Account;
import model.Transaction;
import util.DBConnection;

import service.TransactionService;
import serviceimpl.TransactionServiceImpl;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class AccountDAOImpl implements AccountDAO {


    private TransactionService transactionService;


    public AccountDAOImpl() {

        transactionService =
                new TransactionServiceImpl();

    }


    @Override
    public boolean createAccount(Account account) {


        String sql =
                "INSERT INTO Account(account_no,customer_id,account_type,balance,status,created_date) VALUES(?,?,?,?,?,?)";


        try (Connection con =
                     DBConnection.getConnection();

             PreparedStatement ps =
                     con.prepareStatement(sql)) {


            ps.setLong(
                    1,
                    account.getAccountNo()
            );


            ps.setInt(
                    2,
                    account.getCustomerId()
            );


            ps.setString(
                    3,
                    account.getAccountType()
            );


            ps.setDouble(
                    4,
                    account.getBalance()
            );


            ps.setString(
                    5,
                    account.getStatus()
            );


            ps.setDate(
                    6,
                    Date.valueOf(
                            account.getCreatedDate()
                    )
            );


            return ps.executeUpdate() > 0;


        } catch (Exception e) {

            throw new RuntimeException(e);

        }


    }


    @Override
    public Account getAccountByNumber(long accountNo) {


        String sql =
                "SELECT * FROM Account WHERE account_no=?";


        try (Connection con =
                     DBConnection.getConnection();

             PreparedStatement ps =
                     con.prepareStatement(sql)) {


            ps.setLong(1, accountNo);


            ResultSet rs =
                    ps.executeQuery();


            if (rs.next()) {


                Account account =
                        new Account();


                account.setAccountNo(
                        rs.getLong("account_no")
                );


                account.setCustomerId(
                        rs.getInt("customer_id")
                );


                account.setAccountType(
                        rs.getString("account_type")
                );


                account.setBalance(
                        rs.getDouble("balance")
                );


                account.setStatus(
                        rs.getString("status")
                );


                return account;

            }


        } catch (Exception e) {

            throw new RuntimeException(e);

        }


        return null;

    }


    @Override
    public double getBalance(long accountNo) {


        String sql =
                "SELECT balance FROM Account WHERE account_no=?";


        try (Connection con =
                     DBConnection.getConnection();

             PreparedStatement ps =
                     con.prepareStatement(sql)) {


            ps.setLong(1, accountNo);


            ResultSet rs =
                    ps.executeQuery();


            if (rs.next()) {

                return rs.getDouble("balance");

            }


        } catch (Exception e) {

            throw new RuntimeException(e);

        }


        return 0;

    }


    @Override
    public boolean deposit(long accountNo, double amount) {


        String sql =
                "UPDATE Account SET balance=balance+? WHERE account_no=?";


        try (Connection con =
                     DBConnection.getConnection();

             PreparedStatement ps =
                     con.prepareStatement(sql)) {


            ps.setDouble(
                    1,
                    amount
            );


            ps.setLong(
                    2,
                    accountNo
            );


            int rows =
                    ps.executeUpdate();


            if (rows > 0) {


                Transaction transaction =
                        new Transaction();


                transaction.setAccountNo(
                        accountNo
                );


                transaction.setTransactionType(
                        "DEPOSIT"
                );


                transaction.setAmount(
                        amount
                );


                transaction.setDescription(
                        "Money Deposited"
                );


                transactionService.addTransaction(
                        transaction
                );


                return true;

            }


        } catch (Exception e) {

            throw new RuntimeException(e);

        }


        return false;

    }


    @Override
    public boolean withdraw(long accountNo, double amount) {


        String sql =
                "UPDATE Account SET balance=balance-? WHERE account_no=?";


        try (Connection con =
                     DBConnection.getConnection();

             PreparedStatement ps =
                     con.prepareStatement(sql)) {


            ps.setDouble(
                    1,
                    amount
            );


            ps.setLong(
                    2,
                    accountNo
            );


            int rows =
                    ps.executeUpdate();


            if (rows > 0) {


                Transaction transaction =
                        new Transaction();


                transaction.setAccountNo(
                        accountNo
                );


                transaction.setTransactionType(
                        "WITHDRAW"
                );


                transaction.setAmount(
                        amount
                );


                transaction.setDescription(
                        "Money Withdrawn"
                );


                transactionService.addTransaction(
                        transaction
                );


                return true;


            }


        } catch (Exception e) {

            throw new RuntimeException(e);

        }


        return false;

    }

    @Override
    public boolean transferMoney(
            long senderAccount,
            long receiverAccount,
            double amount) {


        Connection con = null;


        try {

            con = DBConnection.getConnection();

            con.setAutoCommit(false);


            // 1. Check sender balance

            PreparedStatement check =
                    con.prepareStatement(
                            "SELECT balance FROM Account WHERE account_no=? FOR UPDATE"
                    );


            check.setLong(1, senderAccount);


            ResultSet rs =
                    check.executeQuery();


            if (!rs.next()) {

                throw new RuntimeException(
                        "Sender account not found"
                );
            }


            double balance =
                    rs.getDouble("balance");


            if (balance < amount) {

                throw new RuntimeException(
                        "Insufficient Balance"
                );

            }


            // 2. Check receiver

            PreparedStatement receiverCheck =
                    con.prepareStatement(
                            "SELECT account_no FROM Account WHERE account_no=?"
                    );


            receiverCheck.setLong(
                    1,
                    receiverAccount
            );


            ResultSet receiverRs =
                    receiverCheck.executeQuery();


            if (!receiverRs.next()) {

                throw new RuntimeException(
                        "Receiver account not found"
                );

            }


            // 3. Debit sender


            PreparedStatement debit =
                    con.prepareStatement(
                            "UPDATE Account SET balance=balance-? WHERE account_no=?"
                    );


            debit.setDouble(
                    1,
                    amount
            );


            debit.setLong(
                    2,
                    senderAccount
            );


            debit.executeUpdate();


            // 4. Credit receiver


            PreparedStatement credit =
                    con.prepareStatement(
                            "UPDATE Account SET balance=balance+? WHERE account_no=?"
                    );


            credit.setDouble(
                    1,
                    amount
            );


            credit.setLong(
                    2,
                    receiverAccount
            );


            credit.executeUpdate();


            // 5. Insert sender history


            PreparedStatement senderHistory =
                    con.prepareStatement(
                            """
                                    INSERT INTO TransactionHistory
                                    (account_no,transaction_type,amount,description)
                                    VALUES(?,?,?,?)
                                    """
                    );


            senderHistory.setLong(
                    1,
                    senderAccount
            );


            senderHistory.setString(
                    2,
                    "TRANSFER"
            );


            senderHistory.setDouble(
                    3,
                    amount
            );


            senderHistory.setString(
                    4,
                    "Transferred to " + receiverAccount
            );


            senderHistory.executeUpdate();


            // 6. Insert receiver history


            PreparedStatement receiverHistory =
                    con.prepareStatement(
                            """
                                    INSERT INTO TransactionHistory
                                    (account_no,transaction_type,amount,description)
                                    VALUES(?,?,?,?)
                                    """
                    );


            receiverHistory.setLong(
                    1,
                    receiverAccount
            );


            receiverHistory.setString(
                    2,
                    "TRANSFER"
            );


            receiverHistory.setDouble(
                    3,
                    amount
            );


            receiverHistory.setString(
                    4,
                    "Received from " + senderAccount
            );


            receiverHistory.executeUpdate();


            // 7. Commit

            con.commit();


            return true;


        } catch (Exception e) {


            try {

                if (con != null)
                    con.rollback();

            } catch (Exception ex) {

                ex.printStackTrace();

            }


            throw new RuntimeException(e);


        } finally {


            try {

                if (con != null) {

                    con.setAutoCommit(true);

                    con.close();

                }

            } catch (Exception e) {

                e.printStackTrace();

            }


        }

    }

    @Override
    public List<Account> getAccountsByCustomerId(int customerId) {


        List<Account> accounts =
                new ArrayList<>();


        String sql =
                "SELECT * FROM Account WHERE customer_id=?";


        try (Connection con =
                     DBConnection.getConnection();

             PreparedStatement ps =
                     con.prepareStatement(sql)) {


            ps.setInt(
                    1,
                    customerId
            );


            ResultSet rs =
                    ps.executeQuery();


            while (rs.next()) {


                Account account =
                        new Account();


                account.setAccountNo(
                        rs.getLong("account_no")
                );


                account.setCustomerId(
                        rs.getInt("customer_id")
                );


                account.setAccountType(
                        rs.getString("account_type")
                );


                account.setBalance(
                        rs.getDouble("balance")
                );


                account.setStatus(
                        rs.getString("status")
                );


                account.setCreatedDate(
                        rs.getDate("created_date")
                                .toLocalDate()
                );


                accounts.add(account);


            }


        } catch (Exception e) {

            throw new RuntimeException(e);

        }


        return accounts;


    }


}