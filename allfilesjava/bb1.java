import java.sql.*;
import java.util.Scanner;
public class bb1 {
public static void main(String[] args) throws ClassNotFoundException, SQLException {
Class.forName("com.mysql.cj.jdbc.Driver");//loads the driver class
Connection con=DriverManager.getConnection("jdbc:mysql://localhost/abcschool","root","");//establish connection
Statement stmt=con.createStatement();//creates statement
String instStmt= "insert into student values("+9+",'Saba','female',"+22+");";
stmt.executeUpdate(instStmt);
String selectstmt="select * from student";
ResultSet rst=stmt.executeQuery(selectstmt);
while(rst.next())
        System.out.println(rst.getInt("id")+" "+rst.getString("name")+" "+rst.getString("sex")+" "+rst.getInt("age"));

    }
}