
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class AddDonor {
   private JFrame mainFrame;
   private JLabel headerLabel;
   private JPanel controlPanel;
   private JLabel nameLabel, bloodGroupLabel, quantityLabel;
   private static int count = 0;
   GridLayout experimentLayout = new GridLayout(0, 2);

   public static void main(String[] args){
      SwingUtilities.invokeLater(() -> {
         AddDonor swingControlDemo = new AddDonor();
         swingControlDemo.prepareGUI();
         swingControlDemo.showButtonDemo();
      });
   }
   public void addingDonors()
   {
      SwingUtilities.invokeLater(() -> {
         AddDonor swingControlDemo = new AddDonor();
         swingControlDemo.prepareGUI();
         swingControlDemo.showButtonDemo();
      });

   }

   private void prepareGUI(){
      mainFrame = new JFrame("Insert a new Donor!");
      mainFrame.setSize(700, 400);
      mainFrame.setLayout(new GridLayout(3, 1));
      mainFrame.getContentPane().setBackground(Color.red);
      mainFrame.addWindowListener(new WindowAdapter() {
         public void windowClosing(WindowEvent windowEvent){
            mainFrame.setVisible(false);
         }
      });
      
      headerLabel = new JLabel("Blood Bank Management System", JLabel.CENTER);
      headerLabel.setFont(new Font(null, Font.BOLD, 27));
      
      controlPanel = new JPanel();
      controlPanel.setLayout(new FlowLayout());
      mainFrame.add(headerLabel);
      mainFrame.add(controlPanel);
      mainFrame.setVisible(true);
   }

   public void showButtonDemo(){
      nameLabel = new JLabel("Enter Donor Name:");
      JTextField tf2 = new JTextField();
      tf2.setSize(100, 40);
      
      bloodGroupLabel = new JLabel("Enter Blood Group:");
      JTextField tf3 = new JTextField();
      tf3.setSize(100, 40);
      
      quantityLabel = new JLabel("Enter Quantity:");
      JTextField tf4 = new JTextField();
      tf4.setSize(100, 40);
      
      JButton okButton = new JButton("OK");
      okButton.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent e) {
            PreparedStatement pst;
            DBConnection con = new DBConnection();
            try {
                pst = con.mkDataBase().prepareStatement("INSERT INTO bloodbank(name, bloodgroup, quantity) VALUES (?, ?, ?)");
                pst.setString(1, tf2.getText());
                pst.setString(2, tf3.getText()); // Changed to setString for blood group
                pst.setInt(3, Integer.parseInt(tf4.getText()));
                pst.executeUpdate();  // Use executeUpdate() for insert operations
                JOptionPane.showMessageDialog(null, "Done Inserting: " + tf2.getText());
                mainFrame.setVisible(false); // Close the window after insertion
            } catch (Exception ex) {
                ex.printStackTrace(); // Printing exception for debugging
                JOptionPane.showMessageDialog(null, "Inserting Error: " + ex.getMessage());
            }
         }
      });
      
      JPanel jp = new JPanel();
      jp.setLayout(experimentLayout);
      jp.add(nameLabel);
      jp.add(tf2);
      jp.add(bloodGroupLabel);
      jp.add(tf3);
      jp.add(quantityLabel);
      jp.add(tf4);
      
      controlPanel.add(jp);
      jp.add(okButton);
      mainFrame.setLocationRelativeTo(null);
      mainFrame.setVisible(true);
   }
}

class DBConnection {
    public Connection mkDataBase() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");  // Assuming MySQL database
            String url = "jdbc:mysql://localhost:3306/bloodbank";  // Replace with your actual DB URL
            String user = "root";  // Replace with your DB username
            String password = "mysql";  // Replace with your DB password
            return DriverManager.getConnection(url, user, password);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            throw new SQLException("Database connection failed", e);
        }
    }
}
