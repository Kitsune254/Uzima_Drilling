import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Admin extends JFrame {
    private JTable usersTable;
    private Database db;
    private JTextField fNameField, lNameField, userField, emailField;
    private JLabel idLabel;

    // Colors
    private final Color PRIMARY_COLOR = new Color(51, 153, 255);
    private final Color BG_COLOR = new Color(245, 245, 250);
    private final Color PANEL_BG = Color.WHITE;
    
    // Fonts
    private final Font LABEL_FONT = new Font("Segoe UI", Font.BOLD, 16);
    private final Font FIELD_FONT = new Font("Segoe UI", Font.PLAIN, 16);
    private final Font BUTTON_FONT = new Font("Segoe UI", Font.BOLD, 16);

    public Admin() {
        db = new Database();

        setTitle("Admin Dashboard - Client Management");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);

        // Main Layout
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG_COLOR);

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setBorder(new EmptyBorder(15, 20, 15, 20));

        JLabel titleLabel = new JLabel("Registered Users Administration");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel, BorderLayout.WEST);

        JButton homeBtn = new JButton("Home");
        homeBtn.setFont(BUTTON_FONT);
        homeBtn.setBackground(Color.WHITE);
        homeBtn.setForeground(Color.BLACK);
        homeBtn.addActionListener(e -> {
            new Home();
            dispose();
        });
        headerPanel.add(homeBtn, BorderLayout.EAST);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Content
        JPanel contentPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        contentPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        contentPanel.setBackground(BG_COLOR);

        // 1. Table Panel
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(PANEL_BG);
        tablePanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY), "Registered Users List", 0, 0, LABEL_FONT));

        usersTable = new JTable();
        usersTable.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        usersTable.setFillsViewportHeight(true);
        usersTable.setRowHeight(30);
        
        JTableHeader header = usersTable.getTableHeader();
        header.setFont(LABEL_FONT);
        
        usersTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = usersTable.getSelectedRow();
                if (row != -1) {
                    idLabel.setText(usersTable.getModel().getValueAt(row, 0).toString());
                    fNameField.setText(usersTable.getModel().getValueAt(row, 1).toString());
                    lNameField.setText(usersTable.getModel().getValueAt(row, 2).toString());
                    userField.setText(usersTable.getModel().getValueAt(row, 3).toString());
                    emailField.setText(usersTable.getModel().getValueAt(row, 4).toString());
                }
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(usersTable);
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        
        JButton refreshBtn = new JButton("Refresh List");
        refreshBtn.setFont(BUTTON_FONT);
        refreshBtn.setBackground(Color.WHITE);
        refreshBtn.setForeground(Color.BLACK);
        refreshBtn.addActionListener(e -> loadData());
        tablePanel.add(refreshBtn, BorderLayout.SOUTH);

        contentPanel.add(tablePanel);

        // 2. Form Panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(PANEL_BG);
        formPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY), "Manage User", 0, 0, LABEL_FONT));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.weightx = 1.0;

        // ID
        gbc.gridy = 0;
        JLabel idTitle = new JLabel("Selected User ID:");
        idTitle.setFont(LABEL_FONT);
        formPanel.add(idTitle, gbc);
        
        idLabel = new JLabel("-");
        idLabel.setFont(LABEL_FONT);
        gbc.gridx = 1;
        formPanel.add(idLabel, gbc);

        // Fields
        gbc.gridx = 0; gbc.gridy = 1;
        JLabel fnTitle = new JLabel("First Name:");
        fnTitle.setFont(LABEL_FONT);
        formPanel.add(fnTitle, gbc);
        
        fNameField = new JTextField(15);
        fNameField.setFont(FIELD_FONT);
        gbc.gridx = 1;
        formPanel.add(fNameField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        JLabel lnTitle = new JLabel("Last Name:");
        lnTitle.setFont(LABEL_FONT);
        formPanel.add(lnTitle, gbc);
        
        lNameField = new JTextField(15);
        lNameField.setFont(FIELD_FONT);
        gbc.gridx = 1;
        formPanel.add(lNameField, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        JLabel unTitle = new JLabel("Username:");
        unTitle.setFont(LABEL_FONT);
        formPanel.add(unTitle, gbc);
        
        userField = new JTextField(15);
        userField.setFont(FIELD_FONT);
        gbc.gridx = 1;
        formPanel.add(userField, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        JLabel emTitle = new JLabel("Email:");
        emTitle.setFont(LABEL_FONT);
        formPanel.add(emTitle, gbc);
        
        emailField = new JTextField(15);
        emailField.setFont(FIELD_FONT);
        gbc.gridx = 1;
        formPanel.add(emailField, gbc);

        // Buttons
        JPanel btnPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        btnPanel.setBackground(PANEL_BG);
        
        JButton updateBtn = new JButton("Update User");
        updateBtn.setFont(BUTTON_FONT);
        updateBtn.setBackground(new Color(144, 238, 144)); // Light Green for black text visibility
        updateBtn.setForeground(Color.BLACK);
        updateBtn.addActionListener(e -> updateUser());
        
        JButton deleteBtn = new JButton("Delete User");
        deleteBtn.setFont(BUTTON_FONT);
        deleteBtn.setBackground(new Color(255, 182, 193)); // Light Pink/Red for black text visibility
        deleteBtn.setForeground(Color.BLACK);
        deleteBtn.addActionListener(e -> deleteUser());

        btnPanel.add(updateBtn);
        btnPanel.add(deleteBtn);

        gbc.gridx = 0; gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(30, 15, 15, 15);
        formPanel.add(btnPanel, gbc);

        contentPanel.add(formPanel);

        mainPanel.add(contentPanel, BorderLayout.CENTER);
        add(mainPanel);

        // Initial Load
        loadData();
        setVisible(true);
    }

    private void loadData() {
        DefaultTableModel model = db.getUsersTable();
        usersTable.setModel(model);
    }

    private void updateUser() {
        try {
            int id = Integer.parseInt(idLabel.getText());
            String f = fNameField.getText();
            String l = lNameField.getText();
            String u = userField.getText();
            String e = emailField.getText();

            if(db.updateUser(id, f, l, u, e)) {
                JOptionPane.showMessageDialog(this, "User updated successfully.");
                loadData();
                clearForm();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please select a user first.");
        }
    }

    private void deleteUser() {
        try {
            int id = Integer.parseInt(idLabel.getText());
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this user?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                if(db.deleteUser(id)) {
                    JOptionPane.showMessageDialog(this, "User deleted successfully.");
                    loadData();
                    clearForm();
                }
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please select a user first.");
        }
    }
    
    private void clearForm() {
        idLabel.setText("-");
        fNameField.setText("");
        lNameField.setText("");
        userField.setText("");
        emailField.setText("");
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new Admin());
    }
}
