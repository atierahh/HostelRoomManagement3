import java.util.ArrayList;

public class Room {

    private String roomNo;
    private int capacity;
    private ArrayList<Student> students; // list of assigned students

    public Room(String roomNo, int capacity) {
        this.roomNo = roomNo;
        this.capacity = capacity;
        this.students = new ArrayList<>();
    }

    public String getRoomNo() {
        return roomNo;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity; // untuk admin update
    }

    public int getCurrentOccupancy() {
        return students.size();
    }

    public boolean isAvailable() {
        return students.size() < capacity;
    }

    // assign student to room
    public boolean addStudent(Student student) {
        if (isAvailable()) {
            students.add(student);
            return true;
        }
        return false;
    }

    // remove student by name
    public boolean removeStudent(String studentName) {
        return students.removeIf(s -> s.getName().equalsIgnoreCase(studentName));
    }

    // getter untuk assigned students
    public ArrayList<Student> getStudents() {
        return students;
    }

    @Override
    public String toString() {
        String status = isAvailable() ? "Available" : "Full";
        String studentNames = students.isEmpty() ? "None" : "";
        for (Student s : students) {
            studentNames += s.getName() + " ";
        }
        return roomNo + " | Capacity: " + capacity +
                " | Occupancy: " + students.size() +
                " | Students: " + studentNames.trim() +
                " | Status: " + status;
    }
}
