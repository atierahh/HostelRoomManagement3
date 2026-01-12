import javax.swing.*;
import java.awt.*;

public class DashboardPage {

    private JFrame frame;
    private JButton btnRoom;
    private JButton btnStudent;
    private JButton btnLogout;
    private User user;

    public DashboardPage(User user) {
        this.user = user;
        createGUI();
        registerEvents();
    }

    private void createGUI() {

        frame = new JFrame("Hostel Dashboard");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Welcome label
        JLabel labelWelcome = new JLabel(
                "Welcome, " + user.getUsername(),
                JLabel.CENTER);
        labelWelcome.setFont(new Font("Arial", Font.BOLD, 16));
        labelWelcome.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        // Buttons
        btnRoom = new JButton("Room Management");
        btnStudent = new JButton("Student Management");
        btnLogout = new JButton("Logout");

        // Panel for buttons
        JPanel panelButtons = new JPanel();
        panelButtons.setLayout(new GridLayout(1, 3, 10, 10)); // 1 row, 3 columns
        panelButtons.add(btnRoom);
        panelButtons.add(btnStudent);
        panelButtons.add(btnLogout);
        panelButtons.setBorder(BorderFactory.createEmptyBorder(0, 20, 20, 20));

        // Add to frame
        frame.setLayout(new BorderLayout());
        frame.add(labelWelcome, BorderLayout.NORTH);
        frame.add(panelButtons, BorderLayout.SOUTH);

        frame.setSize(450, 180);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void registerEvents() {

        // ROOM MANAGEMENT
        btnRoom.addActionListener(e -> {
            frame.dispose();
            new RoomManagementPage(user);
        });

        // STUDENT MANAGEMENT HUB
        btnStudent.addActionListener(e -> {
            frame.dispose();
            new StudentManagementHubPage(user);
        });

        // LOGOUT → BACK TO ROLE SELECTION
        btnLogout.addActionListener(e -> {
            frame.dispose();
            new RoleSelectionPage();
        });
    }
}
