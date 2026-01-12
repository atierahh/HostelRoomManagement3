public class MainProgram {
    public static void main(String[] args) {

        StudentData.loadStudents(); // load sekali je
        RoomData.loadRooms();       // kalau ada

        new RoleSelectionPage();
    }
}
