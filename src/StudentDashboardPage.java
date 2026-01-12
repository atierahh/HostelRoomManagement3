import javax.swing.*;
import java.awt.*;

public class StudentDashboardPage {

    private JFrame frame;
    private JButton btnViewRoom;
    private JButton btnBookRoom;
    private JButton btnLogout;
    private User user;

    public StudentDashboardPage(User user) {
        this.user = user;
        createGUI();
        registerEvents();
    }

    private void createGUI() {

        frame = new JFrame("Student Dashboard");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel label = new JLabel(
                "Welcome Student, " + user.getUsername(),
                JLabel.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 14));

        btnViewRoom = new JButton("View Room Info");
        btnBookRoom = new JButton("Book Room");
        btnLogout = new JButton("Logout");

        JPanel panel = new JPanel();
        panel.add(btnViewRoom);
        panel.add(btnBookRoom);
        panel.add(btnLogout);

        frame.setLayout(new BorderLayout(10, 10));
        frame.add(label, BorderLayout.CENTER);
        frame.add(panel, BorderLayout.SOUTH);

        frame.setSize(400, 180);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void registerEvents() {

        // View student's own room info
        btnViewRoom.addActionListener(e -> {

            for (Room r : RoomData.rooms) {
                for (Student s : r.getStudents()) {
                    if (s.getName().equalsIgnoreCase(user.getUsername())) {
                        JOptionPane.showMessageDialog(frame,
                                "Your Room Number: " + r.getRoomNo());
                        return;
                    }
                }
            }

            JOptionPane.showMessageDialog(frame,
                    "You have not booked any room yet.");
        });

        // Go to booking page
        btnBookRoom.addActionListener(e -> {
            frame.dispose();
            new StudentBookingPage(user);
        });

        // Logout
        btnLogout.addActionListener(e -> {
            frame.dispose();
            new RoleSelectionPage();
        });
    }
}
