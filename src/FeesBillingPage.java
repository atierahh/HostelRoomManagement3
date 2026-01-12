import javax.swing.*;
import java.awt.*;

public class FeesBillingPage {

    private JFrame frame;
    private JButton btnBack;
    private User user;

    public FeesBillingPage(User user) {
        this.user = user;
        createGUI();
        registerEvents();
    }

    private void createGUI() {

        frame = new JFrame("Fees & Billing");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel label = new JLabel("Fees & Billing Page", JLabel.CENTER);
        btnBack = new JButton("Back to Dashboard");

        frame.setLayout(new BorderLayout());
        frame.add(label, BorderLayout.CENTER);
        frame.add(btnBack, BorderLayout.SOUTH);

        frame.setSize(300, 150);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void registerEvents() {
        btnBack.addActionListener(e -> {
            frame.dispose();
            new DashboardPage(user);
        });
    }
}
