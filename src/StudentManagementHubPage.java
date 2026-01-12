import javax.swing.*;
import java.awt.*;

public class StudentManagementHubPage {

    private JFrame frame;
    private JButton btnAdd, btnUpdate, btnBack;
    private User user;

    public StudentManagementHubPage(User user) {
        this.user = user;
        createGUI();
        registerEvents();
    }

    private void createGUI() {
        frame = new JFrame("Student Management Hub");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel label = new JLabel("Choose action:", JLabel.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 16));

        btnAdd = new JButton("Add Student Profile");
        btnUpdate = new JButton("Update Student Profile");
        btnBack = new JButton("Back");

        JPanel panel = new JPanel(new GridLayout(3, 1, 10, 10));
        panel.add(btnAdd);
        panel.add(btnUpdate);
        panel.add(btnBack);

        frame.setLayout(new BorderLayout(10, 10));
        frame.add(label, BorderLayout.NORTH);
        frame.add(panel, BorderLayout.CENTER);

        frame.setSize(300, 220);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void registerEvents() {
        // Add Student Profile
        btnAdd.addActionListener(e -> {
            frame.dispose();
            new StudentManagementPage(user); // buka halaman tambah student
        });

        // Update Student Profile
        btnUpdate.addActionListener(e -> {
            frame.dispose();
            new UpdateStudentPage(user); // buka halaman update student (pastikan class wujud)
        });

        // Back to Dashboard
        btnBack.addActionListener(e -> {
            frame.dispose();
            new DashboardPage(user); // kembali ke dashboard
        });
    }
}
