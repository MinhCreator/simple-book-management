import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LibraryManagementSystem extends JFrame {
    private JTable bookTable;
    private DefaultTableModel tableModel;
    
    public LibraryManagementSystem() {
        setTitle("Library Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        
        // Create table model with columns
        String[] columns = {"Book ID", "Book Name", "Description", "Price", "Quantity"};
        tableModel = new DefaultTableModel(columns, 0);
        
        // Create table with the model
        bookTable = new JTable(tableModel);
        bookTable.setFillsViewportHeight(true);
        
        // Add sample data (in a real application, this would come from a database)
        addSampleData();
        
        // Add components to the frame
        JScrollPane scrollPane = new JScrollPane(bookTable);
        add(scrollPane, BorderLayout.CENTER);
        
        // Add buttons panel
        JPanel buttonPanel = new JPanel();
        JButton addButton = new JButton("Add Book");
//        JButton editButton = new JButton("Edit Book");
        JButton deleteButton = new JButton("Delete Book");
        JButton logoutButton = new JButton("Logout");
        
        buttonPanel.add(addButton);
//        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(logoutButton);
        add(buttonPanel, BorderLayout.SOUTH);
        
        // Add action listeners
        addButton.addActionListener(e -> showAddBookDialog());
        logoutButton.addActionListener(e -> {
            this.dispose();
            new loginform().setVisible(true);
        });
        deleteButton.addActionListener(e -> deleteBook(bookTable.getSelectedRow()));
    }
    
    private void addSampleData() {
        // Add some sample books
        addBook("B001", "Java Programming", "Introduction to Java Programming", 49.99, 10);
        addBook("B002", "Python for Beginners", "Learn Python from scratch", 39.99, 15);
        addBook("B003", "Data Structures", "Advanced data structures and algorithms", 59.99, 8);
    }
    
    public void addBook(String id, String name, String description, double price, int quantity) {
        tableModel.addRow(new Object[]{id, name, description, String.format("$%.2f", price), quantity});
    }

    public void deleteBook(int row) {
        tableModel.removeRow(row);
    }

    private void showAddBookDialog() {
        JDialog dialog = new JDialog(this, "Add New Book", true);
        dialog.setLayout(new GridLayout(6, 2, 5, 5));
        
        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextArea descArea = new JTextArea(3, 20);
        JScrollPane scrollPane = new JScrollPane(descArea);
        JTextField priceField = new JTextField();
        JTextField qtyField = new JTextField();
        
        dialog.add(new JLabel("Book ID:"));
        dialog.add(idField);
        dialog.add(new JLabel("Book Name:"));
        dialog.add(nameField);
        dialog.add(new JLabel("Description:"));
        dialog.add(scrollPane);
        dialog.add(new JLabel("Price:"));
        dialog.add(priceField);
        dialog.add(new JLabel("Quantity:"));
        dialog.add(qtyField);
        
        JButton addButton = new JButton("Add");
        addButton.addActionListener(e -> {
            try {
                String id = idField.getText();
                String name = nameField.getText();
                String description = descArea.getText();
                double price = Double.parseDouble(priceField.getText());
                int quantity = Integer.parseInt(qtyField.getText());
                
                if (id.isEmpty() || name.isEmpty() || description.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Please fill in all fields", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                addBook(id, name, description, price, quantity);
                dialog.dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Please enter valid numbers for price and quantity", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        dialog.add(new JLabel());
        dialog.add(addButton);
        
        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }
}
