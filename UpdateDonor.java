import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class UpdateDonor {
    private JFrame mainFrame;
    private JTextField tfName, tfBloodGroup, tfQuantity;
    private JButton updateButton;

    // Constructor
    public UpdateDonor() {
        prepareGUI();
    }

    // Prepare GUI
    private void prepareGUI() {
        mainFrame = new JFrame("Update Donor Details");
        mainFrame.setSize(700, 400);
        mainFrame.setLayout(new BorderLayout());
        mainFrame.getContentPane().setBackground(Color.RED);
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Header (Blood Bank Title)
        JLabel headerLabel = new JLabel("Blood Bank Management System", JLabel.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 24));
        headerLabel.setForeground(Color.WHITE);
        headerLabel.setOpaque(true);
        headerLabel.setBackground(Color.RED);
        headerLabel.setPreferredSize(new Dimension(700, 70));

        // Form Panel (Light Gray Background)
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.LIGHT_GRAY);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Donor Name
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Enter Donor Name"), gbc);
        gbc.gridx = 1;
        tfName = new JTextField(15);
        formPanel.add(tfName, gbc);

        // Blood Group
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Enter Blood Group"), gbc);
        gbc.gridx = 1;
        tfBloodGroup = new JTextField(15);
        formPanel.add(tfBloodGroup, gbc);

        // Quantity
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Enter Quantity"), gbc);
        gbc.gridx = 1;
        tfQuantity = new JTextField(15);
        formPanel.add(tfQuantity, gbc);

        // Update Button
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        updateButton = new JButton("UPDATE");
        updateButton.setBackground(Color.LIGHT_GRAY);
        updateButton.setForeground(Color.BLACK);
        updateButton.addActionListener(e -> updateDonorDetails());
        formPanel.add(updateButton, gbc);

        // Footer
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(Color.RED);
        JLabel footerLabel = new JLabel("Update the Donor Module", JLabel.CENTER);
        footerLabel.setForeground(Color.WHITE);
        footerPanel.add(footerLabel);

        // Adding panels to main frame
        mainFrame.add(headerLabel, BorderLayout.NORTH);
        mainFrame.add(formPanel, BorderLayout.CENTER);
        mainFrame.add(footerPanel, BorderLayout.SOUTH);

        mainFrame.setVisible(true);
    }

    // Method to update donor details
    public void updateDonorDetails() {
        String name = tfName.getText().trim();
        String bloodGroup = tfBloodGroup.getText().trim();
        String quantityText = tfQuantity.getText().trim();

        if (name.isEmpty() || bloodGroup.isEmpty() || quantityText.isEmpty()) {
            JOptionPane.showMessageDialog(mainFrame, "All fields must be filled!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int quantity = Integer.parseInt(quantityText);

            // Connect to database and update record
            DBConnection con = new DBConnection();
            PreparedStatement pst = con.mkDataBase().prepareStatement(
                    "UPDATE bloodbank SET quantity = ?, bloodgroup = ? WHERE name = ?");

            pst.setInt(1, quantity);
            pst.setString(2, bloodGroup);
            pst.setString(3, name);

            int rowsUpdated = pst.executeUpdate();
            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(mainFrame, "Donor details updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                mainFrame.dispose();
            } else {
                JOptionPane.showMessageDialog(mainFrame, "No donor found with the given name.", "Error", JOptionPane.ERROR_MESSAGE);
            }

            pst.close();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(mainFrame, "Quantity must be a number!", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(mainFrame, "Database error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Main method to launch the GUI
    public static void main(String[] args) {
        SwingUtilities.invokeLater(UpdateDonor::new);
    }
}

// Database connection class
class DBConnection {
    public Connection mkDataBase() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // MySQL Driver
            String url = "jdbc:mysql://localhost:3306/bloodbank"; // Update DB URL
            String user = "root";  // Update DB username
            String password = "password";  // Update DB password
            return DriverManager.getConnection(url, user, password);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            throw new SQLException("Database connection failed", e);
        }
    }
}