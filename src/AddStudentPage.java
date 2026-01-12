import javax.swing.*;
import java.awt.*;

public class AddStudentPage {

    private JFrame frame;
    private JTextField txtName, txtID;
    private JPasswordField txtPassword;
    private JButton btnSave, btnCancel;

    private StudentManagementPage parentPage; // reference to update table

    public AddStudentPage(StudentManagementPage parent) {
        this.parentPage = parent;
        createGUI();
        registerEvents();
    }

    private void createGUI() {
        frame = new JFrame("Add Student");

        txtName = new JTextField();
        txtID = new JTextField();
        txtPassword = new JPasswordField();

        btnSave = new JButton("Save");
        btnCancel = new JButton("Cancel");

        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(txtName);
        inputPanel.add(new JLabel("Student ID:"));
        inputPanel.add(txtID);
        inputPanel.add(new JLabel("Password:"));
        inputPanel.add(txtPassword);

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(btnSave);
        bottomPanel.add(btnCancel);

        frame.setLayout(new BorderLayout(10, 10));
        frame.add(inputPanel, BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        frame.setSize(350, 200);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void registerEvents() {
        btnSave.addActionListener(e -> saveStudent());
        btnCancel.addActionListener(e -> frame.dispose());
    }

    private void saveStudent() {
        String name = txtName.getText().trim();
        String id = txtID.getText().trim();
        String pass = new String(txtPassword.getPassword()).trim();

        if (name.isEmpty() || id.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Please fill all fields");
            return;
        }

        // check duplicate
        for (Student s : StudentData.students) {
            if (s.getId().equalsIgnoreCase(id)) {
                JOptionPane.showMessageDialog(frame, "Student ID already exists");
                return;
            }
        }

        // add student
        Student s = new Student(name, id, pass);
        StudentData.students.add(s);
        StudentData.saveStudents();

        // add user login
        User u = new User(id, pass, "student");
        boolean added = HostelSystem.addUser(u);
        if (!added) {
            JOptionPane.showMessageDialog(frame, "User ID already exists in login system");
            return;
        }

        JOptionPane.showMessageDialog(frame, "Student added successfully!");
        frame.dispose(); // close AddStudentPage

        // refresh parent table
        parentPage.loadStudentTable();
    }
}
