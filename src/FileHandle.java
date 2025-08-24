import java.io.*;
import java.util.ArrayList;
import java.util.List;

/// Xử lý đọc/ghi file
public class FileHandle {
    private static final String FILE_NAME = "src/student.csv";

    // Write list in file
    public static void writeToFile(List<Student> students) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student student : students) {
                bw.write(student.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Read students from file
    public static List<Student> readFromFile() {
        List<Student> students = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                Student student = new Student(data[0], data[1], Integer.parseInt(data[2]), Double.parseDouble(data[3]));
                students.add(student);
            }
        } catch (IOException e) {
            System.out.println("Could not open file " + FILE_NAME);
        }
        return students;
    }
}