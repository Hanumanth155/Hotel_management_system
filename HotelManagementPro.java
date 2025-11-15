import java.awt.*;
import javax.swing.*;

public class HotelManagementPro extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;

    private String[][] rooms = new String[10][5]; // room no, guest, type, days, bill

    public HotelManagementPro() {
        setTitle("Hotel Management System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        for (int i = 0; i < rooms.length; i++) {
            rooms[i][0] = String.valueOf(i + 1);
            rooms[i][1] = "Empty";
            rooms[i][2] = "Standard";
            rooms[i][3] = "0";
            rooms[i][4] = "0";
        }

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        JPanel menuPanel = createMenuPanel();
        mainPanel.add(menuPanel, "Menu");

        add(mainPanel);

        setVisible(true);
    }

    private JPanel createMenuPanel() {
        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        JLabel title = new JLabel("Hotel Management System", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        JButton checkInBtn = new JButton("Check-In");
        JButton checkOutBtn = new JButton("Check-Out");
        JButton viewBtn = new JButton("View Occupancy");
        JButton exitBtn = new JButton("Exit");

        checkInBtn.addActionListener(e -> createAndShowCheckInPanel());
        checkOutBtn.addActionListener(e -> createAndShowCheckOutPanel());
        viewBtn.addActionListener(e -> createAndShowViewPanel());
        exitBtn.addActionListener(e -> System.exit(0));

        panel.add(title);
        panel.add(checkInBtn);
        panel.add(checkOutBtn);
        panel.add(viewBtn);
        panel.add(exitBtn);

        return panel;
    }

    private void createAndShowCheckInPanel() {
        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        JLabel roomLabel = new JLabel("Room Number:");
        JComboBox<String> roomBox = new JComboBox<>();
        for (String[] room : rooms) {
            if (room[1].equals("Empty")) {
                roomBox.addItem(room[0]);
            }
        }

        JLabel guestLabel = new JLabel("Guest Name:");
        JTextField guestField = new JTextField();

        JLabel typeLabel = new JLabel("Room Type:");
        JComboBox<String> typeBox = new JComboBox<>(new String[]{"Standard", "Deluxe", "Suite"});

        JLabel daysLabel = new JLabel("Number of Days:");
        JTextField daysField = new JTextField();

        JButton confirmBtn = new JButton("Confirm Check-In");
        JButton backBtn = new JButton("Back");

        confirmBtn.addActionListener(e -> {
            String roomNo = (String) roomBox.getSelectedItem();
            String guest = guestField.getText().trim();
            String type = (String) typeBox.getSelectedItem();
            String daysText = daysField.getText().trim();

            if (roomNo != null && !guest.isEmpty() && !daysText.isEmpty()) {
                try {
                    int days = Integer.parseInt(daysText);
                    int roomIndex = Integer.parseInt(roomNo) - 1;
                    int pricePerDay = switch (type) {
                        case "Deluxe" -> 2000;
                        case "Suite" -> 3000;
                        default -> 1000;
                    };
                    int bill = days * pricePerDay;

                    rooms[roomIndex][1] = guest;
                    rooms[roomIndex][2] = type;
                    rooms[roomIndex][3] = String.valueOf(days);
                    rooms[roomIndex][4] = String.valueOf(bill);

                    JOptionPane.showMessageDialog(this, "Check-In Successful for Room " + roomNo +
                            "\nTotal Bill: ₹" + bill);
                    cardLayout.show(mainPanel, "Menu");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Please enter a valid number of days.");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please enter all fields.");
            }
        });

        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "Menu"));

        panel.add(roomLabel);
        panel.add(roomBox);
        panel.add(guestLabel);
        panel.add(guestField);
        panel.add(typeLabel);
        panel.add(typeBox);
        panel.add(daysLabel);
        panel.add(daysField);
        panel.add(confirmBtn);
        panel.add(backBtn);

        mainPanel.add(panel, "CheckIn");
        cardLayout.show(mainPanel, "CheckIn");
    }

    private void createAndShowCheckOutPanel() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        JLabel roomLabel = new JLabel("Occupied Rooms:");
        JComboBox<String> occupiedRooms = new JComboBox<>();
        for (String[] room : rooms) {
            if (!room[1].equals("Empty")) {
                occupiedRooms.addItem(room[0]);
            }
        }

        JButton confirmBtn = new JButton("Confirm Check-Out");
        JButton backBtn = new JButton("Back");

        confirmBtn.addActionListener(e -> {
            String roomNo = (String) occupiedRooms.getSelectedItem();
            if (roomNo != null) {
                int roomIndex = Integer.parseInt(roomNo) - 1;
                String guest = rooms[roomIndex][1];
                String days = rooms[roomIndex][3];
                String type = rooms[roomIndex][2];
                String bill = rooms[roomIndex][4];

                JOptionPane.showMessageDialog(this,
                        "Check-Out Successful for Room " + roomNo +
                        "\nGuest: " + guest +
                        "\nRoom Type: " + type +
                        "\nDays Stayed: " + days +
                        "\nTotal Bill: ₹" + bill);

                rooms[roomIndex][1] = "Empty";
                rooms[roomIndex][2] = "Standard";
                rooms[roomIndex][3] = "0";
                rooms[roomIndex][4] = "0";

                cardLayout.show(mainPanel, "Menu");
            }
        });

        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "Menu"));

        panel.add(roomLabel);
        panel.add(occupiedRooms);
        panel.add(confirmBtn);
        panel.add(backBtn);

        mainPanel.add(panel, "CheckOut");
        cardLayout.show(mainPanel, "CheckOut");
    }

    private void createAndShowViewPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        String[] columns = {"Room No", "Guest", "Room Type", "Days", "Bill"};
        JTable table = new JTable(rooms, columns);
        JScrollPane scrollPane = new JScrollPane(table);

        JButton backBtn = new JButton("Back");
        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "Menu"));

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(backBtn, BorderLayout.SOUTH);

        mainPanel.add(panel, "View");
        cardLayout.show(mainPanel, "View");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(HotelManagementPro::new);
    }
}
