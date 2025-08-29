import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeleteDonor {
   private JFrame mainFrame;
   private JLabel headerLabel;
   private JPanel controlPanel;
   private JLabel name;
   private static int count = 0;

   // Constructor for setting up the GUI
   public DeleteDonor() {
      prepareGUI();
   }

   public static void main(String[] args) {
      DeleteDonor swingControlDemo = new DeleteDonor();
      swingControlDemo.showButtonDemo();
   }
   public void DeieteDonors()
   {
      DeleteDonor swingControlDemo = new DeleteDonor();
      swingControlDemo.showButtonDemo();

   }

   // Prepare the main frame and UI components
   public void prepareGUI() {
      mainFrame = new JFrame("Delete Donor Details");
      mainFrame.setSize(700, 400);
      mainFrame.getContentPane().setBackground(Color.red);
      mainFrame.setLayout(new GridLayout(3, 1));

      // Adding window listener to close the window
      mainFrame.addWindowListener(new WindowAdapter() {
         public void windowClosing(WindowEvent windowEvent) {
            mainFrame.setVisible(false);
         }
      });

      headerLabel = new JLabel("", JLabel.CENTER);
      controlPanel = new JPanel();
      controlPanel.setLayout(new FlowLayout());

      mainFrame.add(headerLabel);
      mainFrame.add(controlPanel);
      mainFrame.setVisible(true);
   }

   // Display UI components and handle delete action
   public void showButtonDemo() {
      headerLabel.setText("Blood Bank Management System");
      headerLabel.setFont(new Font(null, Font.BOLD, 27));
      headerLabel.setForeground(Color.white);

      // Create labels and input fields
      name = new JLabel("Enter Donor Name");
      JTextField tf2 = new JTextField(20);  // Set length of text field

      JButton deleteButton = new JButton("DELETE");
      deleteButton.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent e) {
            deleteDonor(tf2.getText());
         }
      });

      JPanel jp = new JPanel();
      jp.add(name);
      jp.add(tf2);
      jp.add(deleteButton);
      jp.setSize(700, 400);
      jp.setLayout(new FlowLayout());

      controlPanel.add(jp);
      mainFrame.setLocationRelativeTo(null);  // Center the window
      mainFrame.setVisible(true);
   }

   // Method to delete a donor from the database
   private void deleteDonor(String donorName) {
      PreparedStatement pst;
      DBConnection con = new DBConnection();

      try {
         pst = con.mkDataBase().prepareStatement("DELETE FROM bloodbank WHERE name = ?");
         pst.setString(1, donorName);
         int rowsAffected = pst.executeUpdate();

         if (rowsAffected > 0) {
            JOptionPane.showMessageDialog(null, "Donor " + donorName + " deleted successfully.");
         } else {
            JOptionPane.showMessageDialog(null, "No donor found with name: " + donorName);
         }

         mainFrame.setVisible(false);  // Close the window after action

      } catch (SQLException ex) {
         System.out.println(ex);
         JOptionPane.showMessageDialog(null, "Error deleting donor: " + donorName);
      }
   }
}

// Assuming the DBConnection class is defined elsewhere with a method mkDataBase()

class DBConnection {
    public java.sql.Connection mkDataBase() throws SQLException {
        try {
            // Assuming you're using MySQL, change the URL, username, and password accordingly
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/bloodbank";  // Update DB URL
            String user = "root";  // Update DB username
            String password = "password";  // Update DB password
            return java.sql.DriverManager.getConnection(url, user, password);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            throw new SQLException("Database connection failed", e);
        }
    }
}