import javax.swing.*;
import java.awt.*;

public class RoleSelectionPage {

    private JFrame frame;
    private JButton btnAdmin, btnStudent;

    public RoleSelectionPage() {
        createGUI();
        registerEvents();
    }

    private void createGUI() {

        frame = new JFrame("Select Role");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel label = new JLabel("Login as:", JLabel.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 16));

        btnAdmin = new JButton("Admin");
        btnStudent = new JButton("Student");

        JPanel panelButtons = new JPanel();
        panelButtons.add(btnAdmin);
        panelButtons.add(btnStudent);

        frame.setLayout(new BorderLayout());
        frame.add(label, BorderLayout.CENTER);
        frame.add(panelButtons, BorderLayout.SOUTH);

        frame.setSize(300, 180);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void registerEvents() {

        btnAdmin.addActionListener(e -> {
            frame.dispose();
            new LoginPage("Admin");
        });

        btnStudent.addActionListener(e -> {
            frame.dispose();
            new LoginPage("Student");
        });
    }
}
