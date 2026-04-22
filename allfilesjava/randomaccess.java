import java.io.*;
import java.util.Scanner;

public class randomaccess {
    public static void main(String[] args) throws IOException {
        RandomAccessFile fil=new RandomAccessFile("rand.dat","rw");
        fil.writeChar('X');
        fil.writeInt(555);
        fil.writeDouble(3.1412);

        System.out.println("Data written successfully!\n");

        fil.seek(0);
        System.out.println("Reading data:");
        System.out.println("Char   : " + fil.readChar());
        System.out.println("Int    : " + fil.readInt());
        System.out.println("Double : " + fil.readDouble());
        fil.seek(2);
        System.out.println("\nReading Int at position 2: " + fil.readInt());
        fil.seek(fil.length());
        fil.writeBoolean(false);
        fil.close();
        
    }
    
}
