import javax.swing.*;
import java.awt.*;

public class RoomManagementPage {

    private JFrame frame;
    private JTextField txtRoom, txtCapacity;
    private JButton btnAdd, btnDelete, btnView, btnUpdate, btnBack;
    private User user;

    public RoomManagementPage(User user) {
        this.user = user;
        createGUI();
        registerEvents();
    }

    private void createGUI() {
        frame = new JFrame("Room Management");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        txtRoom = new JTextField();
        txtCapacity = new JTextField();

        btnAdd = new JButton("Add Room");
        btnDelete = new JButton("Delete Room");
        btnView = new JButton("View Rooms");
        btnUpdate = new JButton("Update Capacity"); // <-- new
        btnBack = new JButton("Back");

        // Top panel: room no and capacity with add/delete/update
        JPanel top = new JPanel(new GridLayout(4, 2, 5, 5));
        top.add(new JLabel("Room No:"));
        top.add(txtRoom);
        top.add(new JLabel("Capacity:"));
        top.add(txtCapacity);
        top.add(btnAdd);
        top.add(btnDelete);
        top.add(btnUpdate);
        top.add(new JLabel()); // placeholder

        // Bottom panel: view rooms and back
        JPanel bottom = new JPanel();
        bottom.add(btnView);
        bottom.add(btnBack);

        frame.add(top, BorderLayout.NORTH);
        frame.add(bottom, BorderLayout.SOUTH);

        frame.setSize(450, 250);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void registerEvents() {

        // Add room
        btnAdd.addActionListener(e -> {
            try {
                String roomNo = txtRoom.getText().trim();
                int capacity = Integer.parseInt(txtCapacity.getText());

                boolean exists = RoomData.rooms.stream()
                        .anyMatch(r -> r.getRoomNo().equalsIgnoreCase(roomNo));

                if (exists) {
                    JOptionPane.showMessageDialog(frame, "Room already exists!");
                } else {
                    RoomData.rooms.add(new Room(roomNo, capacity));
                    RoomData.saveRooms(); // save immediately
                    JOptionPane.showMessageDialog(frame, "Room added: " + roomNo);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Enter a valid number for capacity.");
            }
        });

        // Delete room
        btnDelete.addActionListener(e -> {
            boolean removed = RoomData.rooms.removeIf(
                    r -> r.getRoomNo().equalsIgnoreCase(txtRoom.getText()) && r.getCurrentOccupancy() == 0
            );
            if (removed) {
                RoomData.saveRooms();
                JOptionPane.showMessageDialog(frame, "Room deleted: " + txtRoom.getText());
            } else {
                JOptionPane.showMessageDialog(frame, "Cannot delete: Room not empty or doesn't exist.");
            }
        });

        // Update room capacity
        btnUpdate.addActionListener(e -> {
            String roomNo = txtRoom.getText().trim();
            try {
                int newCapacity = Integer.parseInt(txtCapacity.getText());
                boolean found = false;
                for (Room r : RoomData.rooms) {
                    if (r.getRoomNo().equalsIgnoreCase(roomNo)) {
                        if (newCapacity < r.getCurrentOccupancy()) {
                            JOptionPane.showMessageDialog(frame,
                                    "Cannot set capacity less than current occupancy (" + r.getCurrentOccupancy() + ")");
                        } else {
                            r.setCapacity(newCapacity); // <-- need setter in Room.java
                            RoomData.saveRooms();
                            JOptionPane.showMessageDialog(frame, "Room capacity updated: " + roomNo);
                        }
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    JOptionPane.showMessageDialog(frame, "Room not found!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Enter a valid number for capacity.");
            }
        });

        // View rooms
        btnView.addActionListener(e -> new ViewRoomsPage());

        // Back
        btnBack.addActionListener(e -> {
            frame.dispose();
            new DashboardPage(user);
        });
    }
}
