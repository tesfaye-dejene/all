import java.io.*;
import java.util.Scanner;
public class file {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("enter how many times loop should run");
        int n = scanner.nextInt();
        scanner.nextLine();

        course[] c = new course[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Enter course details for course " + (i + 1) + ":");
            System.out.print("Course cnum: ");
            String courseId = scanner.nextLine();

            System.out.print("Course Title: ");
            String courseTitle = scanner.nextLine();

            System.out.print("Credit Hours: ");
            int creditHours = scanner.nextInt();
            scanner.nextLine();

            c[i] = new course(courseId, courseTitle, creditHours);
        }

        // Write all courses to file
        try (FileOutputStream fout = new FileOutputStream("file.dat");
             ObjectOutputStream out = new ObjectOutputStream(fout)) {

            for (course courseObj : c) {
                out.writeObject(courseObj);
            }
            System.out.println(n + " course objects have been serialized to file.dat");

        } catch (IOException e) {
            System.out.println("Error while writing the objects: " + e.getMessage());
        }
        
      
    }
}

        
        
        
        
    
    

