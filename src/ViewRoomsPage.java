import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ViewRoomsPage {

    private JFrame frame;
    private JTable table;
    private DefaultTableModel tableModel;

    public ViewRoomsPage() {
        createGUI();
        loadRooms();
    }

    private void createGUI() {
        frame = new JFrame("View Rooms");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        tableModel = new DefaultTableModel(new Object[]{"Room No", "Capacity", "Occupancy", "Students", "Status"}, 0);
        table = new JTable(tableModel);
        table.setEnabled(false);

        frame.add(new JScrollPane(table));
        frame.setSize(700, 400);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void loadRooms() {
        tableModel.setRowCount(0);
        for (Room r : RoomData.rooms) {
            String studentNames = r.getStudents().isEmpty() ? "None" : "";
            for (Student s : r.getStudents()) studentNames += s.getName() + " ";
            String status = r.isAvailable() ? "Available" : "Full";
            tableModel.addRow(new Object[]{r.getRoomNo(), r.getCapacity(), r.getCurrentOccupancy(), studentNames.trim(), status});
        }
    }
}
