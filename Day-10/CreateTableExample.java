import java.sql.*;

public class CreateTableExample {
    public static void main(String[] args) {
        try {
            // 1. Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Establish Connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/testdb", "root", "pass123");

            // 3. Create Statement
            Statement stmt = con.createStatement();

            // 4. Execute SQL command
            String sql = "CREATE TABLE Employees (" +
                         "id INT PRIMARY KEY AUTO_INCREMENT, " +
                         "name VARCHAR(50), " +
                         "salary INT)";
            
            stmt.executeUpdate(sql);
            System.out.println("✅ Table 'employees' created successfully!");

            // 5. Close connection
            stmt.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}