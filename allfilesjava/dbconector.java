import java.sql.*;
import java.util.Scanner;
public class dbconector {
    public static void main(String[] args)  throws ClassNotFoundException, SQLException {
        String crsnum,title;
        int crhr;
        Scanner input=new Scanner(System.in);

        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con=DriverManager.getConnection("jdbc:mysql://localhost/abc_school","root","");
        Statement stmt=con.createStatement();


         System.out.println("Enter crs num, title and cr_hr in this order");
          crsnum=input.nextLine();
          title=input.nextLine();
          crhr=input.nextInt();
          String insertStatement= "insert into course values (?,?,?)";
          PreparedStatement p=con.prepareStatement(insertStatement);
          p.setString(1, crsnum);
          p.setString(2, title);
          p.setInt(3, crhr);
          p.executeUpdate();
      
    }
}