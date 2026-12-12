import java.io.*;
import java.util.*;

public class Lab10_StudentFileStorage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        File file = new File("student_records.txt");

        try {
            FileWriter writer = new FileWriter(file, true);

            System.out.print("Enter student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter course: ");
            String course = sc.nextLine();

            System.out.print("Enter marks: ");
            double marks = sc.nextDouble();

            writer.write(id + "," + name + "," + course + "," + marks + "\n");
            writer.close();

            System.out.println("Student record saved in student_records.txt");

            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;

            System.out.println("\nSaved student records:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            reader.close();

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }

        sc.close();
    }
}
