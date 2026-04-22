import java.io.*;
import java.util.Scanner;

public class ranoom {
    public static void main(String[] args) throws IOException {
        RandomAccessFile fil=new RandomAccessFile("file.dat","rw");
        int []x=new int[5];
        Scanner input=new Scanner(System.in);
        System.out.println("Enter 5 integers:");
        for(int i=0;i<5;i++)
            x[i]=input.nextInt();
        for(int i=0;i<5;i++)
            fil.writeInt(x[i]);
        fil.seek(fil.length());
             
        fil.seek(0);
            for(int i=0;i<5;i++)
                System.out.println(fil.readInt());
            fil.close();
    }
}