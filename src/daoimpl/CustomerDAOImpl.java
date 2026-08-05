package daoimpl;

import dao.CustomerDAO;
import model.Customer;
import util.DBConnection;

import java.sql.*;

public class CustomerDAOImpl implements CustomerDAO {
    @Override
    public boolean registerCustomer(Customer customer) {

        String sql =
                "INSERT INTO Customer(name,email,phone,address,password) VALUES(?,?,?,?,?)";


        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {


            ps.setString(1, customer.getName());

            ps.setString(2, customer.getEmail());

            ps.setString(3, customer.getPhone());

            ps.setString(4, customer.getAddress());

            ps.setString(5, customer.getPassword());


            int rows =
                    ps.executeUpdate();


            return rows > 0;


        } catch (SQLException e) {

            e.printStackTrace();

        }
        return false;

    }


    @Override
    public Customer loginCustomer(String email, String password) {


        String sql =
                "SELECT * FROM Customer WHERE email=? AND password=?";


        try (Connection con = DBConnection.getConnection();

             PreparedStatement ps = con.prepareStatement(sql)) {


            ps.setString(1, email);

            ps.setString(2, password);


            ResultSet rs =
                    ps.executeQuery();


            if (rs.next()) {


                Customer customer =
                        new Customer();


                customer.setCustomerId(
                        rs.getInt("customer_id")
                );


                customer.setName(
                        rs.getString("name")
                );


                customer.setEmail(
                        rs.getString("email")
                );


                customer.setPhone(
                        rs.getString("phone")
                );


                customer.setAddress(
                        rs.getString("address")
                );


                return customer;

            }


        } catch (SQLException e) {

            e.printStackTrace();

        }


        return null;

    }


    @Override
    public Customer getCustomerById(int customerId) {


        String sql =
                "SELECT * FROM Customer WHERE customer_id=?";


        try (Connection con = DBConnection.getConnection();

             PreparedStatement ps =
                     con.prepareStatement(sql)) {


            ps.setInt(1, customerId);


            ResultSet rs =
                    ps.executeQuery();


            if (rs.next()) {


                Customer customer =
                        new Customer();


                customer.setCustomerId(
                        rs.getInt("customer_id")
                );


                customer.setName(
                        rs.getString("name")
                );


                customer.setEmail(
                        rs.getString("email")
                );


                customer.setPhone(
                        rs.getString("phone")
                );


                customer.setAddress(
                        rs.getString("address")
                );


                return customer;

            }


        } catch (SQLException e) {

            e.printStackTrace();

        }


        return null;

    }


    @Override
    public boolean updateCustomer(Customer customer) {


        String sql =
                "UPDATE Customer SET name=?, phone=?, address=? WHERE customer_id=?";


        try (Connection con = DBConnection.getConnection();

             PreparedStatement ps =
                     con.prepareStatement(sql)) {


            ps.setString(1, customer.getName());

            ps.setString(2, customer.getPhone());

            ps.setString(3, customer.getAddress());

            ps.setInt(4, customer.getCustomerId());


            int rows =
                    ps.executeUpdate();


            return rows > 0;


        } catch (SQLException e) {

            e.printStackTrace();

        }


        return false;

    }


    @Override
    public boolean deleteCustomer(int customerId) {


        String sql =
                "DELETE FROM Customer WHERE customer_id=?";


        try (Connection con = DBConnection.getConnection();

             PreparedStatement ps =
                     con.prepareStatement(sql)) {


            ps.setInt(1, customerId);

            int rows =
                    ps.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return false;

    }

}