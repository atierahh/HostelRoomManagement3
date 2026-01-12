import java.io.*;
import java.util.ArrayList;

public class RoomData {

    public static ArrayList<Room> rooms = new ArrayList<>();
    private static final String FILE = "rooms.txt";

    // save rooms + assigned students
    public static void saveRooms() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE))) {
            for (Room r : rooms) {
                StringBuilder sb = new StringBuilder();
                sb.append(r.getRoomNo()).append(",").append(r.getCapacity());
                for (Student s : r.getStudents()) {
                    sb.append(",").append(s.getId()); // simpan ID instead of name
                }
                pw.println(sb.toString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // load rooms + assigned students
    public static void loadRooms() {
        rooms.clear();
        File f = new File(FILE);
        if (!f.exists()) return; // file belum ada

        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 2) {
                    String roomNo = parts[0];
                    int capacity = Integer.parseInt(parts[1]);
                    Room r = new Room(roomNo, capacity);

                    // load assigned students from StudentData using ID
                    for (int i = 2; i < parts.length; i++) {
                        String studentId = parts[i];
                        Student s = null;
                        for (Student st : StudentData.students) {
                            if (st.getId().equalsIgnoreCase(studentId)) {
                                s = st;
                                break;
                            }
                        }
                        if (s != null) {
                            r.addStudent(s);
                        }
                    }

                    rooms.add(r);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
