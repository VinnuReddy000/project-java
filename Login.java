import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;

public class Login extends JFrame {
    JLabel idLabel, passLabel, background, headerLabel, devInfo;
    JTextField id;
    JPasswordField pass;
    JButton submit;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                // Initialize the database connection
                DBConnection dbConnection = new DBConnection();
                dbConnection.mkDataBase(); // Test the connection to MySQL database
                System.out.println("DB Connected");

                // Launch the Login window
                new Login();
            } catch (SQLException e) {
                System.err.println("Error connecting to the database: " + e.getMessage());
                e.printStackTrace();
            }
        });
    }

    public Login() {
        setTitle("Blood Bank Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null); // Absolute positioning

        init(); // Initialize UI components

        setSize(700, 400);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void init() {
        headerLabel = new JLabel("Blood Bank Management System");
        headerLabel.setBounds(190, 1, 370, 150);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 20));
        headerLabel.setForeground(Color.RED);
        add(headerLabel);

        idLabel = new JLabel("Username");
        idLabel.setBounds(190, 110, 100, 50);
        idLabel.setFont(new Font(null, Font.BOLD, 20));
        idLabel.setForeground(Color.BLACK);
        add(idLabel);

        passLabel = new JLabel("Password");
        passLabel.setBounds(190, 165, 100, 50);
        passLabel.setFont(new Font(null, Font.BOLD, 20));
        passLabel.setForeground(Color.BLACK);
        add(passLabel);

        devInfo = new JLabel("Developer: Your Name");
        devInfo.setBounds(130, 300, 300, 30);
        devInfo.setFont(new Font("Arial", Font.PLAIN, 15));
        devInfo.setForeground(Color.WHITE);
        add(devInfo);

        id = new JTextField();
        id.setBounds(300, 125, 200, 30);
        add(id);

        pass = new JPasswordField();
        pass.setBounds(300, 175, 200, 30);
        add(pass);

        submit = new JButton("Login");
        submit.setBounds(400, 230, 100, 25);
        add(submit);

        submit.addActionListener(e -> submitActionPerformed());

        // Load background image **AFTER** adding all components
        background = new JLabel(new ImageIcon("path/to/background/image.jpg")); // Update path!
        background.setBounds(0, 0, 700, 400);
        add(background);
    }

    public void submitActionPerformed() {
        if (id.getText().equals("root") && new String(pass.getPassword()).equals("mysql")) {
            System.out.println("INSIDE");
            this.setVisible(false);
            SwingUtilities.invokeLater(() -> {
                Home swingControlDemo = new Home();
                  swingControlDemo.prepareGUI();
               swingControlDemo.showButtonDemo();
                //DonorDetails donorDetails = new DonorDetails();
                //donorDetails.prepareGUI();
                //donorDetails.showButtonDemo();
            });
        } else {
            JOptionPane.showMessageDialog(this, "Invalid username or password!");
        }
    }
}

// ======================== DATABASE CONNECTION ========================
class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/bloodbank";
    private static final String USER = "root";
    private static final String PASSWORD = "mysql";

    public Connection mkDataBase() throws SQLException {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Ensure the correct MySQL driver is used
            con = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Database connected successfully!");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(DBConnection.class.getName()).log(Level.SEVERE, "MySQL JDBC Driver not found!", ex);
        }
        return con;
    }
}

// ======================== DONOR DETAILS CLASS ========================
class DonorDetails {
    public void prepareGUI() {
        JFrame frame = new JFrame("Donor Details");
        JButton button = new JButton("Sample Button");
        frame.add(button);
        frame.setSize(300, 200);
        frame.setLayout(new FlowLayout());
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Prevents closing the entire app
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public void showButtonDemo() {
        JOptionPane.showMessageDialog(null, "Donor Details section loaded!");
    }
}

// ======================DELETEDONOR CLASS ===================
class DeleteDonor {
    public void prepareGUI() {
        JFrame frame = new JFrame("Delete Donor");
        JButton button = new JButton("Delete Donor");
        frame.add(button);
        frame.setSize(300, 200);
        frame.setLayout(new FlowLayout());
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Prevents closing the entire app
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public void showButtonDemo() {
        JOptionPane.showMessageDialog(null, "Delete Donor section loaded!");
    }
}