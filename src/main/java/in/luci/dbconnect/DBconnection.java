package in.luci.dbconnect;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconnection {
    public static Connection getconnection() {
        Connection conn = null;
        try {
            System.out.println("▶ Loading JDBC driver...");
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("✅ Driver loaded successfully.");

            System.out.println("▶ Connecting to database...");
           conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/mvcdb", "root", "1243");

            if (conn != null) {
                System.out.println("✅ Connection established.");
            } else {
                System.out.println("❌ Connection is null.");
            }
        } catch (ClassNotFoundException e) {
            System.out.println("❌ JDBC Driver not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("❌ SQL Exception while connecting.");
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("❌ General exception while connecting.");
            e.printStackTrace();
        }
        return conn;
    }
}
