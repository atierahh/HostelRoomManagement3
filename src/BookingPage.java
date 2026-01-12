import javax.swing.*;
import java.awt.*;

public class BookingPage {

    private JFrame frame;
    private JTextField txtStudentID, txtRoomNo;
    private JTextArea area;
    private JButton btnApprove, btnReject, btnBack;
    private User user;

    public BookingPage(User user) {
        this.user = user;
        createGUI();
        registerEvents();
    }

    private void createGUI() {

        frame = new JFrame("Room Booking");

        txtStudentID = new JTextField();
        txtRoomNo = new JTextField();
        area = new JTextArea(5, 25);
        area.setEditable(false);

        btnApprove = new JButton("Approve");
        btnReject = new JButton("Reject");
        btnBack = new JButton("Back");

        JPanel top = new JPanel(new GridLayout(3, 2, 5, 5));
        top.add(new JLabel("Student ID:"));
        top.add(txtStudentID);
        top.add(new JLabel("Room No:"));
        top.add(txtRoomNo);
        top.add(btnApprove);
        top.add(btnReject);

        frame.add(top, BorderLayout.NORTH);
        frame.add(new JScrollPane(area), BorderLayout.CENTER);
        frame.add(btnBack, BorderLayout.SOUTH);

        frame.setSize(400, 250);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void registerEvents() {

        btnApprove.addActionListener(e ->
            area.append("Booking approved for Student "
                + txtStudentID.getText() + "\n")
        );

        btnReject.addActionListener(e ->
            area.append("Booking rejected\n")
        );

        btnBack.addActionListener(e -> {
            frame.dispose();
            new DashboardPage(user);
        });
    }
}
