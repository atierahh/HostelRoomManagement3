import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StudentManagementPage {

    private JFrame frame;
    private JTable table;
    private JButton btnAdd, btnBack;
    private User user;

    public StudentManagementPage(User user) {
        this.user = user;

        // Load existing data
        StudentData.loadStudents();
        HostelSystem.loadUsers();

        createGUI();
        loadStudentTable();
        registerEvents();
    }

    private void createGUI() {
        frame = new JFrame("Student Management");

        btnAdd = new JButton("Add Student");
        btnBack = new JButton("Back");

        // Table for student list
        table = new JTable();
        JScrollPane tableScroll = new JScrollPane(table);

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(btnAdd);
        bottomPanel.add(btnBack);

        frame.setLayout(new BorderLayout(10, 10));
        frame.add(tableScroll, BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        frame.setSize(500, 350);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // Make table non-editable
    public void loadStudentTable() {
        String[] columns = {"Name", "Student ID"};
        Object[][] data = new Object[StudentData.students.size()][2];

        for (int i = 0; i < StudentData.students.size(); i++) {
            Student s = StudentData.students.get(i);
            data[i][0] = s.getName();
            data[i][1] = s.getId();
        }

        table.setModel(new DefaultTableModel(data, columns) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // make table read-only
            }
        });
    }

    private void registerEvents() {
        // Open new page to add student
        btnAdd.addActionListener(e -> new AddStudentPage(this));

        btnBack.addActionListener(e -> {
            frame.dispose();
            new StudentManagementHubPage(user); // return to hub
        });
    }
}
