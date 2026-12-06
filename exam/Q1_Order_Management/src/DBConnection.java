
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/ecommerce_db";

    private static final String USER = "root";

    // First try: blank password
    private static final String PASSWORD = "";

    public static Connection getConnection() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    URL, USER, PASSWORD);

            System.out.println("MySQL Connected Successfully!");

            return con;

        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver not found!");
            e.printStackTrace();

        } catch (SQLException e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
        }

        return null;
    }

    public static void main(String[] args) {

        Connection con = getConnection();

        if (con != null) {
            try {
                con.close();
                System.out.println("Connection Closed!");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
