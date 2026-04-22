import java.io.*;
import java.util.Scanner;
public class demofile{
    public static void main(String[] args) {
        File f=new File("file.txt");
        System.out.println("Enter text to write to file: ");
        try (Scanner input = new Scanner(System.in);
             FileWriter fw = new FileWriter(f,true)) { // true to append mode
            String str=input.nextLine();
            fw.write(str);
        } catch (IOException e) {
            e.printStackTrace();
        }

        try (Scanner S = new Scanner(f)) {
            if (S.hasNextLine()) {
                String output=S.nextLine();
                System.out.println(output);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}