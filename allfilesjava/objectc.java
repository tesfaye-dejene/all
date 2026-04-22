
import java.io.*;
import java.util.Scanner;
public class objectc {
    public static void main(String[] args) throws IOException { 
       FileOutputStream fos=new FileOutputStream("object.dat");
         ObjectOutputStream oos=new ObjectOutputStream(fos);
         course c1=new course("csc101","intro to programming",3);
         oos.writeObject(c1);
         oos.close();

            FileInputStream fis=new FileInputStream("object.dat");
            ObjectInputStream ois=new ObjectInputStream(fis);
            course c2=(course)ois.readObject();
            System.out.println(c2.toString());
            ois.close();
            fis.close();


       
       
    }
    
}


public class course implements Serializable{
    private String conum;
    private String title;
    private int credit;

    public course(String conum, String title, int credit) {
        this.conum = conum;
        this.title = title;
        this.credit = credit;
    }

    @Override
    public String toString() {
        return "course{" + "code=" + conum + ", title=" + title + ", credit=" + credit + '}';
    }
    
}