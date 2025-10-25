import java.sql.*;
import java.util.Scanner;

public class InsertEmployeeExample {
    public static void main(String[] args) {
        try {
            // Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/testdb", "root", "pass123");

            // SQL Insert Query
            String sql = "INSERT INTO employees(name, salary) VALUES(?, ?)";

            // PreparedStatement for dynamic values
            PreparedStatement pstmt = con.prepareStatement(sql);

            Scanner sc = new Scanner(System.in);
            System.out.print("Enter Employee name: ");
            String name = sc.nextLine();

            System.out.print("Enter salary: ");
            int salary = sc.nextInt();

            pstmt.setString(1, name);
            pstmt.setInt(2, salary);

            int rows = pstmt.executeUpdate();
            if (rows > 0)
                System.out.println("✅ Record inserted successfully!");

            pstmt.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}