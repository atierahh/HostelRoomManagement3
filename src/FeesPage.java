import javax.swing.*;
import java.awt.*;

public class FeesPage {

    private JFrame frame;
    private JTextField txtID;
    private JTextArea area;
    private JButton btnPay, btnView, btnBack;
    private User user;

    public FeesPage(User user) {
        this.user = user;
        createGUI();
        registerEvents();
    }

    private void createGUI() {

        frame = new JFrame("Fees & Billing");

        txtID = new JTextField();
        area = new JTextArea(6, 25);
        area.setEditable(false);

        btnPay = new JButton("Mark Paid");
        btnView = new JButton("View Status");
        btnBack = new JButton("Back");

        JPanel top = new JPanel(new GridLayout(2, 2, 5, 5));
        top.add(new JLabel("Student ID:"));
        top.add(txtID);
        top.add(btnPay);
        top.add(btnView);

        frame.add(top, BorderLayout.NORTH);
        frame.add(new JScrollPane(area), BorderLayout.CENTER);
        frame.add(btnBack, BorderLayout.SOUTH);

        frame.setSize(350, 250);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void registerEvents() {

        btnPay.addActionListener(e -> {
            for (Student s : StudentData.students) {
                if (s.getId().equals(txtID.getText())) {
                    s.payFees();
                    area.append("Payment successful\n");
                }
            }
        });

        btnView.addActionListener(e -> {
            area.setText("");
            for (Student s : StudentData.students)
                area.append(s + "\n");
        });

        btnBack.addActionListener(e -> {
            frame.dispose();
            new DashboardPage(user);
        });
    }
}
