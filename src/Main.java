
import config.DBConnection;
import java.sql.Connection;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {

        try (Connection con = DBConnection.getConnection()) {

            if (con != null) {
                System.out.println("================================");
                System.out.println(" SMART EXPENSE TRACKER");
                System.out.println("================================");
                System.out.println("Database connected successfully!");
                System.out.println("Database: smart_expense_tracker");
                System.out.println("================================");
            }

        } catch (SQLException e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
    }
}