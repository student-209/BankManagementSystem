package daoimpl;


import dao.TransactionDAO;
import model.Transaction;
import util.DBConnection;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class TransactionDAOImpl
        implements TransactionDAO {


    @Override
    public boolean addTransaction(
            Transaction transaction) {


        String sql =
                """
                        INSERT INTO TransactionHistory
                        (account_no,
                         transaction_type,
                         amount,
                         description)
                        
                        VALUES(?,?,?,?)
                        """;


        try (Connection con =
                     DBConnection.getConnection();


             PreparedStatement ps =
                     con.prepareStatement(sql)) {


            ps.setLong(
                    1,
                    transaction.getAccountNo()
            );


            ps.setString(
                    2,
                    transaction.getTransactionType()
            );


            ps.setDouble(
                    3,
                    transaction.getAmount()
            );


            ps.setString(
                    4,
                    transaction.getDescription()
            );


            return ps.executeUpdate() > 0;


        } catch (Exception e) {

            throw new RuntimeException(e);

        }

    }


    @Override
    public List<Transaction> getTransactionsByAccount(
            long accountNo) {


        List<Transaction> list =
                new ArrayList<>();


        String sql =
                """
                        SELECT *
                        FROM TransactionHistory
                        WHERE account_no=?
                        ORDER BY transaction_date DESC
                        """;


        try (Connection con =
                     DBConnection.getConnection();


             PreparedStatement ps =
                     con.prepareStatement(sql)) {


            ps.setLong(
                    1,
                    accountNo
            );


            ResultSet rs =
                    ps.executeQuery();


            while (rs.next()) {


                Transaction t =
                        new Transaction();


                t.setTransactionId(
                        rs.getInt(
                                "transaction_id")
                );


                t.setAccountNo(
                        rs.getLong(
                                "account_no")
                );


                t.setTransactionType(
                        rs.getString(
                                "transaction_type")
                );


                t.setAmount(
                        rs.getDouble(
                                "amount")
                );


                t.setDescription(
                        rs.getString(
                                "description")
                );


                // IMPORTANT
                t.setTransactionDate(
                        rs.getTimestamp(
                                "transaction_date"
                        ).toLocalDateTime()
                );


                list.add(t);


            }


        } catch (Exception e) {

            e.printStackTrace();

        }


        return list;


    }


}