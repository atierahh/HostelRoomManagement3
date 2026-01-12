import java.io.*;
import java.util.ArrayList;

public class StudentData {

    public static ArrayList<Student> students = new ArrayList<>();
    private static final String FILE = "students.txt";

    // Load students from file
    public static void loadStudents() {
        students.clear();
        File f = new File(FILE);
        if (!f.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    students.add(new Student(parts[0], parts[1], parts[2]));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Save students to file
    public static void saveStudents() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE))) {
            for (Student s : students) {
                pw.println(s.getName() + "," + s.getId() + "," + s.getPassword());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
