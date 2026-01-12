import javax.swing.*;
import java.awt.*;

public class UpdateStudentPage {

    private JFrame frame;
    private JComboBox<String> comboStudents;
    private JTextField txtName, txtID;
    private JPasswordField txtPassword;
    private JButton btnUpdate, btnBack;
    private User user;

    public UpdateStudentPage(User user) {
        this.user = user;
        StudentData.loadStudents(); // pastikan load students dulu
        createGUI();
        loadStudentList();
        registerEvents();
    }

    private void createGUI() {
        frame = new JFrame("Update Student Details");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        comboStudents = new JComboBox<>();
        txtName = new JTextField();
        txtID = new JTextField();
        txtPassword = new JPasswordField();
        btnUpdate = new JButton("Update");
        btnBack = new JButton("Back");

        JPanel top = new JPanel(new GridLayout(4, 2, 5, 5));
        top.add(new JLabel("Select Student:"));
        top.add(comboStudents);
        top.add(new JLabel("Name:"));
        top.add(txtName);
        top.add(new JLabel("Student ID:"));
        top.add(txtID);
        top.add(new JLabel("Password:"));
        top.add(txtPassword);

        JPanel bottom = new JPanel();
        bottom.add(btnUpdate);
        bottom.add(btnBack);

        frame.setLayout(new BorderLayout(10, 10));
        frame.add(top, BorderLayout.CENTER);
        frame.add(bottom, BorderLayout.SOUTH);

        frame.setSize(400, 250);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void loadStudentList() {
        comboStudents.removeAllItems();
        for (Student s : StudentData.students) {
            comboStudents.addItem(s.getId() + " - " + s.getName());
        }
        if (comboStudents.getItemCount() > 0) {
            comboStudents.setSelectedIndex(0);
            loadSelectedStudent();
        }
    }

    private void loadSelectedStudent() {
        String selected = (String) comboStudents.getSelectedItem();
        if (selected == null) return;
        String id = selected.split(" - ")[0];
        for (Student s : StudentData.students) {
            if (s.getId().equals(id)) {
                txtName.setText(s.getName());
                txtID.setText(s.getId());
                txtPassword.setText(s.getPassword());
                break;
            }
        }
    }

    private void registerEvents() {

        comboStudents.addActionListener(e -> loadSelectedStudent());

        btnUpdate.addActionListener(e -> {
            String selected = (String) comboStudents.getSelectedItem();
            if (selected == null) return;

            String oldId = selected.split(" - ")[0];
            for (Student s : StudentData.students) {
                if (s.getId().equals(oldId)) {
                    s.setName(txtName.getText().trim());
                    s.setId(txtID.getText().trim());
                    s.setPassword(new String(txtPassword.getPassword()).trim());
                    StudentData.saveStudents();
                    JOptionPane.showMessageDialog(frame, "Student updated!");
                    loadStudentList();
                    return;
                }
            }
        });

        btnBack.addActionListener(e -> {
            frame.dispose();
            new StudentManagementHubPage(user);
        });
    }
}
