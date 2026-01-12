import javax.swing.*;
import java.awt.*;

public class LoginPage {

    private JFrame frame;
    private JTextField textUser;
    private JPasswordField textPass;
    private JButton btnLogin, btnSignup, btnBack;

    private HostelSystem hostel;
    private String role;

    public LoginPage(String role) {
        this.role = role;
        hostel = new HostelSystem();
        createGUI();
        registerEvents();
    }

    private void createGUI() {

        frame = new JFrame(role + " Login");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        panel.add(new JLabel("Role:"));
        panel.add(new JLabel(role));

        panel.add(new JLabel("Username:"));
        textUser = new JTextField(12);
        panel.add(textUser);

        panel.add(new JLabel("Password:"));
        textPass = new JPasswordField(12);
        panel.add(textPass);

        btnLogin = new JButton("Login");
        btnSignup = new JButton("Sign Up");
        btnBack = new JButton("Back");

        panel.add(btnLogin);
        panel.add(btnSignup);
        panel.add(btnBack);
        panel.add(new JLabel());

        frame.add(panel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void registerEvents() {

        btnLogin.addActionListener(e -> {

            String username = textUser.getText();
            String password = new String(textPass.getPassword());

            User user = hostel.verifyUser(role, username, password);

            if (user != null) {
                frame.dispose();
                if (role.equals("Admin")) {
                    new DashboardPage(user);
                } else {
                    new StudentDashboardPage(user);
                }
            } else {
                JOptionPane.showMessageDialog(frame,
                        "Invalid username or password");
            }
        });

        btnSignup.addActionListener(e -> {
            frame.dispose();
            new SignUpPage(role);
        });

        btnBack.addActionListener(e -> {
            frame.dispose();
            new RoleSelectionPage();
        });
    }
}
