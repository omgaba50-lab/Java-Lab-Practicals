import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

class Box<T> {
    private T value;

    void store(T value) {
        this.value = value;
    }

    T get() {
        return value;
    }
}

class CsvStudent {
    int id;
    String name;
    double marks;

    CsvStudent(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return id + "," + name + "," + marks;
    }
}

public class Lab20_GenericsFileHandling {
    public static void main(String[] args) {
        Box<String> stringBox = new Box<>();
        stringBox.store("Java");
        System.out.println("String in box: " + stringBox.get());

        Box<Integer> integerBox = new Box<>();
        integerBox.store(100);
        System.out.println("Integer in box: " + integerBox.get());

        Box<CsvStudent> studentBox = new Box<>();
        studentBox.store(new CsvStudent(1, "Aman", 88.5));
        System.out.println("Student in box: " + studentBox.get());

        Path inputFile = Paths.get("students.csv");
        Path outputFile = Paths.get("updated_students.csv");
        List<CsvStudent> students = new ArrayList<>();

        try {
            // Create a sample CSV file automatically if it is not present.
            if (!Files.exists(inputFile)) {
                List<String> sampleData = new ArrayList<>();
                sampleData.add("id,name,marks");
                sampleData.add("1,Aman,88.5");
                sampleData.add("2,Riya,92.0");
                sampleData.add("3,Karan,76.5");
                Files.write(inputFile, sampleData);
            }

            try (BufferedReader reader = Files.newBufferedReader(inputFile)) {
                String line;

                while ((line = reader.readLine()) != null) {
                    if (line.trim().isEmpty() || line.toLowerCase().startsWith("id,")) {
                        continue;
                    }

                    String[] values = line.split(",");
                    if (values.length != 3) {
                        System.out.println("Skipping invalid row: " + line);
                        continue;
                    }

                    try {
                        int id = Integer.parseInt(values[0].trim());
                        String name = values[1].trim();
                        double marks = Double.parseDouble(values[2].trim());
                        students.add(new CsvStudent(id, name, marks));
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid values in row: " + line);
                    }
                }
            }

            // Search for student ID 2 and update the marks.
            for (CsvStudent student : students) {
                if (student.id == 2) {
                    student.marks = 95.0;
                    System.out.println("Student record updated: " + student);
                    break;
                }
            }

            System.out.println("\nAll student records:");
            for (CsvStudent student : students) {
                System.out.println(student);
            }

            try (BufferedWriter writer = Files.newBufferedWriter(outputFile)) {
                writer.write("id,name,marks");
                writer.newLine();

                for (CsvStudent student : students) {
                    writer.write(student.toString());
                    writer.newLine();
                }
            }

            System.out.println("\nUpdated data saved in: " + outputFile.toAbsolutePath());

        } catch (IOException e) {
            System.out.println("File operation failed: " + e.getMessage());
        }
    }
}
