import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class DonorDetails {
   private JFrame mainFrame;
   private JLabel headerLabel;
   private JPanel controlPanel;

   // Main method to launch the application
   public static void main(String[] args) {
      // This ensures that the GUI creation happens on the Event Dispatch Thread (EDT)
      SwingUtilities.invokeLater(() -> {
         DonorDetails swingControlDemo = new DonorDetails();
         try {
            swingControlDemo.prepareGUI();
            swingControlDemo.showButtonDemo();
         } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error initializing the application.");
         }
      });
   }
   public void donor(){
      SwingUtilities.invokeLater(() -> {
         DonorDetails swingControlDemo = new DonorDetails();
         try {
            swingControlDemo.prepareGUI();
            swingControlDemo.showButtonDemo();
         } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error initializing the application.");
         }
      });
   }

   // Prepare the GUI components
  public void prepareGUI() {
      mainFrame = new JFrame("Donor Details");
      mainFrame.setSize(700, 400);
      mainFrame.getContentPane().setBackground(Color.red);
      mainFrame.setLayout(new FlowLayout());
      mainFrame.addWindowListener(new WindowAdapter() {
         public void windowClosing(WindowEvent windowEvent){
            System.exit(0);  // Close the program when window is closed
         }
      });

      // Header for the application
      headerLabel = new JLabel("Blood Bank Management System", JLabel.CENTER);
      headerLabel.setFont(new Font(null, Font.BOLD, 25));

      // Control panel for the content
      controlPanel = new JPanel();
      controlPanel.setSize(700, 400);
      controlPanel.setLayout(new FlowLayout());
      mainFrame.add(headerLabel);
      mainFrame.add(controlPanel);
   }

   // Show donor details in a JTable
   public void showButtonDemo() throws SQLException {
      String[] columnNames = {"Donor ID", "Donor Name", "Blood Group", "Quantity"};
      Object[][] data = new Object[100][4];

      PreparedStatement pst;
      ResultSet rs;
      DBConnection con = new DBConnection();
      try {
         // Fetch data from the database
         pst = con.mkDataBase().prepareStatement("SELECT * FROM bloodbank");
         rs = pst.executeQuery();
         int i = 0;
         while(rs.next()){
            data[i][0] = rs.getInt("id");
            data[i][1] = rs.getString("name");
            data[i][2] = rs.getString("bloodgroup");  // Changed to getString for blood group
            data[i][3] = rs.getInt("quantity");
            i++;
         }
         mainFrame.setVisible(false);  // Hide the frame after data is fetched
      } catch (Exception ex) {
         ex.printStackTrace();
         JOptionPane.showMessageDialog(null, "Error fetching data!");
      }

      // Create a JTable and add it to the JScrollPane
      JTable table = new JTable(data, columnNames);
      table.setSize(400, 400);
      table.setVisible(true);
      controlPanel.add(new JScrollPane(table, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED));

      mainFrame.setLocationRelativeTo(null);  // Center the window
      mainFrame.setVisible(true);
   }

   // Sample DBConnection class for database connectivity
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
}
