import java.sql.*;

public class DBConnect {
    public static void main(String[] args) {
        try {
            // Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to Database
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/java",
                "root",
                "root"
            );

            System.out.println("Connected successfully!\n");

            // Create Statement
            Statement stmt = con.createStatement();

            // Execute Query
            ResultSet rs = stmt.executeQuery("SELECT * FROM Student");

            // Print Header (proper spacing)
            System.out.printf("%-5s %-15s %-20s %-5s %-15s\n",
                    "ID", "First", "Last", "Age", "City");

            System.out.println("---------------------------------------------------------------------");

            // Print Data
            while (rs.next()) {
                System.out.printf("%-5d %-15s %-20s %-5d %-15s\n",
                        rs.getInt("ID"),
                        rs.getString("First_name"),
                        rs.getString("Last_name"),
                        rs.getInt("Age"),
                        rs.getString("City")
                );
            }

            // Close Connection
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}