import java.util.*;

class StudentEntry {
    int id;
    String name;
    double marks;

    StudentEntry(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println(id + " | " + name + " | " + marks);
    }
}

public class Lab13_MenuDrivenStudentManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<StudentEntry> students = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n1. Add  2. Display  3. Search  4. Update  5. Delete  6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Name: ");
                String name = sc.nextLine();
                System.out.print("Marks: ");
                double marks = sc.nextDouble();
                students.add(new StudentEntry(id, name, marks));
                System.out.println("Student added.");
            } else if (choice == 2) {
                for (StudentEntry student : students) student.display();
            } else if (choice == 3) {
                System.out.print("Enter ID to search: ");
                int id = sc.nextInt();
                boolean found = false;
                for (StudentEntry student : students) {
                    if (student.id == id) {
                        student.display();
                        found = true;
                    }
                }
                if (!found) System.out.println("Student not found.");
            } else if (choice == 4) {
                System.out.print("Enter ID to update: ");
                int id = sc.nextInt();
                System.out.print("Enter new marks: ");
                double marks = sc.nextDouble();
                boolean found = false;
                for (StudentEntry student : students) {
                    if (student.id == id) {
                        student.marks = marks;
                        found = true;
                    }
                }
                System.out.println(found ? "Updated." : "Student not found.");
            } else if (choice == 5) {
                System.out.print("Enter ID to delete: ");
                int id = sc.nextInt();
                boolean removed = students.removeIf(student -> student.id == id);
                System.out.println(removed ? "Deleted." : "Student not found.");
            } else if (choice != 6) {
                System.out.println("Invalid choice.");
            }
        } while (choice != 6);

        sc.close();
    }
}
