import javax.swing.*;
import java.awt.*;

public class SignUpPage {

    private JFrame frame;
    private JTextField textUser;
    private JPasswordField textPass;
    private JButton btnRegister, btnBack;

    private HostelSystem hostel;
    private String role;

    public SignUpPage(String role) {
        this.role = role;
        hostel = new HostelSystem();
        createGUI();
        registerEvents();
    }

    private void createGUI() {

        frame = new JFrame("Sign Up (" + role + ")");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        panel.add(new JLabel("Role:"));
        panel.add(new JLabel(role));

        panel.add(new JLabel("Username:"));
        textUser = new JTextField(12);
        panel.add(textUser);

        panel.add(new JLabel("Password:"));
        textPass = new JPasswordField(12);
        panel.add(textPass);

        btnRegister = new JButton("Register");
        btnBack = new JButton("Back");

        panel.add(btnRegister);
        panel.add(btnBack);

        frame.add(panel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void registerEvents() {

        btnRegister.addActionListener(e -> {

            String username = textUser.getText();
            String password = new String(textPass.getPassword());

            if (hostel.usernameExists(username)) {
                JOptionPane.showMessageDialog(frame,
                        "Username already exists. Please login.");
                frame.dispose();
                new LoginPage(role);
            } else {
                hostel.addUser(new User(username, password, role));
                JOptionPane.showMessageDialog(frame,
                        "Registration successful!");
                frame.dispose();
                new LoginPage(role);
            }
        });

        btnBack.addActionListener(e -> {
            frame.dispose();
            new LoginPage(role);
        });
    }
}
