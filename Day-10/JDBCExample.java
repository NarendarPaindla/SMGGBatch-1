import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
public class JDBCExample {
    public static void main(String args[]){
        String url="jdbc:mysql://localhost:3306/testdb";
        String username="root";
        String password="pass123";
        try{
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con=DriverManager.getConnection(url,username,password);
        System.out.println("Connection to database successful");
        Statement stmt=con.createStatement();
        ResultSet rs=stmt.executeQuery("select * from students;");
        while(rs.next()){
            System.out.println("ID: "+rs.getInt("id")+" Name: "+rs.getString("name")+" Age: "+rs.getInt("age"));
        }
        con.close();
        }catch(ClassNotFoundException e){
            System.out.println("Driver is not loaded");
        }catch(SQLException e){
            System.out.println("Connection failed");
        }

    }
    
}
