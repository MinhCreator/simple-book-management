import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class loginform extends JFrame {
    // Hardcoded credentials for demo (in a real app, use a database)
    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "admin123";
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;

    public loginform() {
        setTitle("Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(350, 200);
        setLocationRelativeTo(null);
        setResizable(false);

        // Create components
        JLabel titleLabel = new JLabel("Login to Library");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel userLabel = new JLabel("Username:");
        JLabel passLabel = new JLabel("Password:");
        
        usernameField = new JTextField(20);
        passwordField = new JPasswordField(20);
        
        loginButton = new JButton("Login");
        
        // Set up panel with GridBagLayout
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Add components to panel
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1;
        panel.add(userLabel, gbc);
        
        gbc.gridx = 1; gbc.gridy = 1;
        panel.add(usernameField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(passLabel, gbc);
        
        gbc.gridx = 1; gbc.gridy = 2;
        panel.add(passwordField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.CENTER;
        panel.add(loginButton, gbc);

        // Add action listener to login button
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());
                
                // Basic validation
                if (username.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(loginform.this, 
                        "Username and password cannot be empty!", 
                        "Error", 
                        JOptionPane.ERROR_MESSAGE);
                } else if (validateLogin(username, password)) {
                    // Login successful
                    JOptionPane.showMessageDialog(loginform.this, 
                        "Login Successful!", 
                        "Success", 
                        JOptionPane.INFORMATION_MESSAGE);
                    // Open Library Management System
                    openLibraryManagementSystem();
                } else {
                    // Invalid credentials
                    JOptionPane.showMessageDialog(loginform.this, 
                        "Invalid username or password!", 
                        "Login Failed", 
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Add panel to frame
        add(panel);
    }

    // Validate login credentials
    private boolean validateLogin(String username, String password) {
        return ADMIN_USERNAME.equals(username) && ADMIN_PASSWORD.equals(password);
    }
    
    // Open the Library Management System window
    private void openLibraryManagementSystem() {
        SwingUtilities.invokeLater(() -> {
            LibraryManagementSystem librarySystem = new LibraryManagementSystem();
            librarySystem.setVisible(true);
            this.dispose(); // Close the login window
        });
    }
    
    public static void main(String[] args) {
        // Run the GUI codes on the Event-Dispatching thread for thread safety
        SwingUtilities.invokeLater(() -> {
            new loginform().setVisible(true);
        });
    }
}
