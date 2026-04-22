import java.io. *;
import java.util.Scanner;
import java.io.Serializable;
public class color {
    public static void main(String[] args) throws IOException {
       FileOutputStream fout=new FileOutputStream("file13.dat");
       ObjectOutputStream out=new ObjectOutputStream(fout);

       course c1=new course("csc101","intro to programming",3);
       out.writeObject(c1);
       out.close();

        FileInputStream fin=new FileInputStream("file13.dat");
        ObjectInputStream in=new ObjectInputStream(fin);
        course c2=(course) in.readObject();
        System.out.println(c2.toString());
        fin.close();
        in.close();
    }
}


public class course implements Serializable {
    private String cnum,courseTitle;
    private int creditHours;
    public course(String cnum,String courseTitle,int creditHours) {
        this.cnum=cnum;
        this.courseTitle=courseTitle;
        this.creditHours=creditHours;
    }
    public String toString() {
        return cnum+" "+courseTitle+" "+creditHours;
    }
}