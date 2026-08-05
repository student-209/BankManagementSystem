//package util;
//
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.SQLException;
//
//public class DBConnection {
//    private static final String URL =
//            "jdbc:mysql://localhost:3306/BankManagement";
//
//    private static final String USER =
//            "root";
//
//    private static final String PASSWORD =
//            "root";
//
//    private static Connection connection;
//
//    public static Connection getConnection()
//            throws SQLException {
//
//
//        if(connection == null){
//            connection = DriverManager.getConnection(URL,USER, PASSWORD);
//        }
//
//        return connection;
//    }
//
//}
//
//

package util;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DBConnection {


    private static final String URL =
            "jdbc:mysql://localhost:3306/BankManagement";


    private static final String USER =
            "root";


    private static final String PASSWORD =
            "root";


    public static Connection getConnection()
            throws SQLException {


        return DriverManager.getConnection(
                URL,
                USER,
                PASSWORD
        );


    }


}