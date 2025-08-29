import java.awt.*;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;

public class Home {
    private JFrame mainFrame;
    private JLabel headerLabel;
    private JPanel controlPanel;

    public static void main(String[] args) {
        Home swingControlDemo = new Home();
        swingControlDemo.prepareGUI();
        swingControlDemo.showButtonDemo();
    }

    public void prepareGUI() {
        mainFrame = new JFrame("Blood Bank Management System");
        mainFrame.setSize(700, 400);
        mainFrame.setLayout(new BorderLayout());
        mainFrame.getContentPane().setBackground(Color.RED);
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        headerLabel = new JLabel("Blood Bank Management System", JLabel.CENTER);
        headerLabel.setFont(new Font(null, Font.BOLD, 27));
        headerLabel.setForeground(Color.WHITE);

        controlPanel = new JPanel();
        controlPanel.setLayout(new GridLayout(1, 5));
        controlPanel.setBackground(Color.WHITE);

        mainFrame.add(headerLabel, BorderLayout.NORTH);
        mainFrame.add(controlPanel, BorderLayout.CENTER);
    }

    public void showButtonDemo() {
        JButton fkButton = new JButton("Donors");
        JButton billButton = new JButton("Blood Donations");
        JButton afButton = new JButton("Add Donor");
        JButton ufButton = new JButton("Update Donor");
        JButton dlButton = new JButton("Delete Donor");

        fkButton.addActionListener(e -> {
            try {
                new ItemInfo().showDonorsInfo();
            } catch (SQLException ex) {
                Logger.getLogger(Home.class.getName()).log(Level.SEVERE, null, ex);
            }
        });

        afButton.addActionListener(e -> {
            try {
                new EnterDonor().AddDonor();
            } catch (SQLException ex) {
                Logger.getLogger(Home.class.getName()).log(Level.SEVERE, null, ex);
            }
        });

        ufButton.addActionListener(e -> {
            new UpdateDonor();
        });

        dlButton.addActionListener(e -> {
            new DeleteDonor().showButtonDemo();
        });

        controlPanel.add(fkButton);
        controlPanel.add(afButton);
        controlPanel.add(billButton);
        controlPanel.add(ufButton);
        controlPanel.add(dlButton);

        mainFrame.setVisible(true);
    }
}

// Class to display donor details
class ItemInfo {
    public void showDonorsInfo() throws SQLException {
        new DonorDetails().donor();
    }
}

// Class to handle adding a donor
class EnterDonor {
    public void AddDonor() throws SQLException {
        new AddDonor().addingDonors();
    }
}

// Class to handle donor deletion
class DonorDeletion {
    public void deleteDonorInfo() throws SQLException {
        JOptionPane.showMessageDialog(null, "Donor has been deleted successfully.");
    }
}

// Class to display deleted donor details
class DeletedDetails {
    public void showDeletedDonors() throws SQLException {
        JOptionPane.showMessageDialog(null, "Displaying deleted donor details...");
    }
}

// Placeholder class for donor details
class DonorDetails {
    public void donor() {
        JOptionPane.showMessageDialog(null, "Displaying donor details...");
    }
}

// Placeholder class for adding donors
class AddDonor {
    public void addingDonors() {
        JOptionPane.showMessageDialog(null, "Adding donor...");
    }
}