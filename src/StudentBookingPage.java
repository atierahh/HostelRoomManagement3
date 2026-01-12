import javax.swing.*;
import java.awt.*;

public class StudentBookingPage {

    private JFrame frame;
    private JComboBox<String> comboRooms;
    private JButton btnBook, btnBack;
    private User user;

    public StudentBookingPage(User user) {
        this.user = user;
        createGUI();
        loadAvailableRooms();
        registerEvents();
    }

    private void createGUI() {
        frame = new JFrame("Book a Room");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel label = new JLabel("Select Room to Book", JLabel.CENTER);
        comboRooms = new JComboBox<>();
        btnBook = new JButton("Book Room");
        btnBack = new JButton("Back");

        JPanel panelTop = new JPanel(new GridLayout(2, 1, 5, 5));
        panelTop.add(label);
        panelTop.add(comboRooms);

        JPanel panelBottom = new JPanel();
        panelBottom.add(btnBook);
        panelBottom.add(btnBack);

        frame.setLayout(new BorderLayout(10, 10));
        frame.add(panelTop, BorderLayout.CENTER);
        frame.add(panelBottom, BorderLayout.SOUTH);

        frame.setSize(350, 150);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void loadAvailableRooms() {
        comboRooms.removeAllItems();

        for (Room r : RoomData.rooms) {
            if (r.isAvailable()) {
                comboRooms.addItem(r.getRoomNo());
            }
        }

        if (comboRooms.getItemCount() == 0) {
            comboRooms.addItem("No rooms available");
            comboRooms.setEnabled(false);
            btnBook.setEnabled(false);
        }
    }

    private void registerEvents() {

        btnBook.addActionListener(e -> {
            String selectedRoom = (String) comboRooms.getSelectedItem();
            if (selectedRoom == null || selectedRoom.equals("No rooms available")) return;

            // prevent multiple bookings for the same student
            for (Room r : RoomData.rooms) {
                for (Student s : r.getStudents()) {
                    if (s.getId().equalsIgnoreCase(user.getUsername())) {
                        JOptionPane.showMessageDialog(frame, "You have already booked a room!");
                        return;
                    }
                }
            }

            // add student to room
            for (Room r : RoomData.rooms) {
                if (r.getRoomNo().equalsIgnoreCase(selectedRoom)) {
                    // find student object from StudentData
                    Student s = null;
                    for (Student st : StudentData.students) {
                        if (st.getId().equalsIgnoreCase(user.getUsername())) {
                            s = st;
                            break;
                        }
                    }
                    if (s == null) {
                        JOptionPane.showMessageDialog(frame, "Student not found in system!");
                        return;
                    }

                    if (r.addStudent(s)) {
                        JOptionPane.showMessageDialog(frame, "Room booked: " + selectedRoom);
                        RoomData.saveRooms(); // save booking
                        frame.dispose();
                        new StudentDashboardPage(user);
                        return;
                    } else {
                        JOptionPane.showMessageDialog(frame, "Room is full!");
                        return;
                    }
                }
            }
        });

        btnBack.addActionListener(e -> {
            frame.dispose();
            new StudentDashboardPage(user);
        });
    }
}
