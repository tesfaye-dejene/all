
import java.io.*;
import java.util.Scanner;
public class textfile {
    public static void main(String[] args) throws IOException { 
        File file=new File("file.txt");
        Scanner input =new Scanner(System.in);
        FileWriter fw=new FileWriter(file,true);
        System.out.println("Enter content");
        String names=input.nextLine();
        fw.write("\n"+names);
        fw.close();
       
       
    }
    
}
