
import java.io.*;

public class ra {
    
    public static void main(String[] args) {
        
        RandomAccessFile file = null;
        
        try {
            file = new RandomAccessFile("rand.dat", "rw");
            
            // Writing to the file
            file.writeChar('X');
            file.writeInt(555);
            file.writeDouble(3.1412);
            
            System.out.println("Data written successfully!\n");
            
            // Go back to the beginning of the file
            file.seek(0);
            
            // Reading from the file
            System.out.println("Reading data:");
            System.out.println("Char   : " + file.readChar());
            System.out.println("Int    : " + file.readInt());
            System.out.println("Double : " + file.readDouble());
            
            // Go to the second item (after the char, which takes 2 bytes)
            file.seek(2);
            System.out.println("\nReading Int at position 2: " + file.readInt());
            
            // Go to the end and append a boolean
            file.seek(file.length());
            file.writeBoolean(false);
            System.out.println("\nAppended boolean 'false' at the end.");
            
            // Read the boolean we just appended (it should be at the end)
            file.seek(file.length() - 1);   // Boolean takes 1 byte
            System.out.println("Reading last boolean: " + file.readBoolean());
            
        } 
        catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        } 
        finally {
            try {
                if (file != null) {
                    file.close();
                    System.out.println("\nFile closed successfully.");
                }
            } catch (IOException e) {
                System.out.println("Error closing file: " + e.getMessage());
            }
        }
    }
}