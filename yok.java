
import java.util.Scanner;
import java.sql.*;
public class yok {
      
       public static void main(String[] args) throws ClassNotFoundException, SQLException {
        String title;
        int crhr,crsnum,choise;
        Scanner sc = new Scanner(System.in);
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/uureeg","root","");
        Statement stmt = con.createStatement();

        do{
            System.out.println("===MENU===");
            System.out.println("1. Insert course");
            System.out.println("2. update courses");
            System.out.println("3. delete courses");
            System.out.println("4. display courses");
            System.out.println("5. exit");
            System.out.println("Enter your choice: ");
            choise=sc.nextInt();
            switch(choise){
                case 1:
                    System.out.println("Enter course number: ");
                    crsnum=sc.nextInt();
                    System.out.println("Enter course title: ");
                    title=sc.next();
                    System.out.println("Enter course hours: ");
                    crhr=sc.nextInt();
                   String insertStatement = "INSERT INTO course VALUES (?, ?, ?)";
                    PreparedStatement p=con.prepareStatement(insertStatement);
                    p.setInt(1,crsnum);
                    p.setString(2,title);
                    p.setInt(3,crhr);
                    p.executeUpdate();
                    
                    break;

                case 2:
                    System.out.println("Enter course number: to be updated: ");
                    crsnum=sc.nextInt();
                    System.out.println("Enter  new course title: ");
                    title=sc.next();
                    System.out.println("Enter course hours: ");
                    crhr=sc.nextInt();
                    
                    String updateStatement = "UPDATE course SET title = ?, crhr = ? WHERE crsnum = ?";
                    PreparedStatement p1=con.prepareStatement(updateStatement);
                    p1.setString(1,title);
                    p1.setInt(2,crhr);
                    p1.setInt(3,crsnum);
                    p1.executeUpdate();
                     
                    break;

                case 3:
                    System.out.println("Enter course number: to be deleted: ");
                    crsnum=sc.nextInt();
                   String deleteStatement = "DELETE FROM course WHERE crsnum = ?";
                    PreparedStatement p2=con.prepareStatement(deleteStatement);
                    p2.setInt(1,crsnum);
                    p2.executeUpdate();
                    break;

                case 4:
                    ResultSet rs=stmt.executeQuery("select * from course");
                    while(rs.next()){
                        System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getInt(3));
                    }
                    break;

                case 5:
                    System.out.println("Exit");
                    break;

                default:
                    System.out.println("Invalid choice");
                    break;


            }
        }while (choise !=5);
         
            
        }
       
        
    }
