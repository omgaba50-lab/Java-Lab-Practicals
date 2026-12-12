import java.io.*;

public class Lab15_FileMetadata {
    public static void main(String[] args) {
        File file = new File("students.csv");

        try {
            if (!file.exists()) {
                FileWriter writer = new FileWriter(file);
                writer.write("id,name,marks\n1,Aman,85.5\n2,Riya,91.0\n");
                writer.close();
            }

            System.out.println("File name: " + file.getName());
            System.out.println("Absolute path: " + file.getAbsolutePath());
            System.out.println("File size: " + file.length() + " bytes");
            System.out.println("Can read: " + file.canRead());
            System.out.println("Can write: " + file.canWrite());

            BufferedReader reader = new BufferedReader(new FileReader(file));
            String header = reader.readLine();

            if (header != null) {
                String[] columns = header.split(",");
                System.out.println("Column count: " + columns.length);

                for (int i = 0; i < columns.length; i++) {
                    System.out.println("Column " + (i + 1) + ": " + columns[i]);
                }
            }

            reader.close();
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
