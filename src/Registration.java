import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class Registration extends JFrame {
    private JTextField firstName, lastName, username, emailAddress;
    private JPasswordField password, confirmPassword;
    private JButton registerBtn, loginBtn;
    private Database db;

    // Colors
    private final Color PRIMARY_COLOR = new Color(51, 153, 255);
    private final Color BG_COLOR = new Color(245, 245, 250);
    private final Color TEXT_COLOR = new Color(50, 50, 50);
    private final Color PANEL_BG = Color.WHITE;

    public Registration() {
        db = new Database();

        setTitle("Register - Uzima Drilling System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(550, 700);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG_COLOR);

        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setBorder(new EmptyBorder(25, 20, 25, 20));
        JLabel headerLabel = new JLabel("USER REGISTRATION");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel);

        // Form Panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(PANEL_BG);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 230, 230)),
                new EmptyBorder(25, 40, 25, 40)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 0, 4, 0);
        gbc.weightx = 1.0;
        gbc.gridx = 0;

        // Fields
        gbc.gridy = 0;
        formPanel.add(createLabel("First Name:"), gbc);
        firstName = createTextField();
        gbc.gridy = 1;
        formPanel.add(firstName, gbc);

        gbc.gridy = 2;
        formPanel.add(createLabel("Last Name:"), gbc);
        lastName = createTextField();
        gbc.gridy = 3;
        formPanel.add(lastName, gbc);

        gbc.gridy = 4;
        formPanel.add(createLabel("Username:"), gbc);
        username = createTextField();
        gbc.gridy = 5;
        formPanel.add(username, gbc);

        gbc.gridy = 6;
        formPanel.add(createLabel("Email Address:"), gbc);
        emailAddress = createTextField();
        gbc.gridy = 7;
        formPanel.add(emailAddress, gbc);

        gbc.gridy = 8;
        formPanel.add(createLabel("Password:"), gbc);
        password = createPasswordField();
        gbc.gridy = 9;
        formPanel.add(password, gbc);

        gbc.gridy = 10;
        formPanel.add(createLabel("Confirm Password:"), gbc);
        confirmPassword = createPasswordField();
        gbc.gridy = 11;
        formPanel.add(confirmPassword, gbc);

        // Buttons
        registerBtn = createButton("Register Now", PRIMARY_COLOR);
        gbc.gridy = 12;
        gbc.insets = new Insets(25, 0, 10, 0);
        formPanel.add(registerBtn, gbc);

        loginBtn = new JButton("Already have an account? Log In");
        loginBtn.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        loginBtn.setForeground(PRIMARY_COLOR);
        loginBtn.setBorderPainted(false);
        loginBtn.setContentAreaFilled(false);
        loginBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        gbc.gridy = 13;
        gbc.insets = new Insets(0, 0, 10, 0);
        formPanel.add(loginBtn, gbc);

        // Listeners
        registerBtn.addActionListener(e -> registerUser());
        loginBtn.addActionListener(e -> {
            new Home();
            dispose();
        });

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(BG_COLOR);
        wrapper.add(formPanel);
        mainPanel.add(wrapper, BorderLayout.CENTER);

        add(mainPanel);
        setVisible(true);
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(TEXT_COLOR);
        return label;
    }

    private JTextField createTextField() {
        JTextField field = new JTextField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
        return field;
    }

    private JPasswordField createPasswordField() {
        JPasswordField field = new JPasswordField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
        return field;
    }

    private JButton createButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(bg);
        btn.setForeground(Color.BLACK);
        btn.setFocusPainted(false);
        btn.setBorder(new EmptyBorder(12, 20, 12, 20));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void registerUser() {
        String fn = firstName.getText().trim();
        String ln = lastName.getText().trim();
        String un = username.getText().trim();
        String ea = emailAddress.getText().trim();
        String pw = new String(password.getPassword());
        String cpw = new String(confirmPassword.getPassword());

        if (fn.isEmpty() || ln.isEmpty() || un.isEmpty() || ea.isEmpty() || pw.isEmpty() || cpw.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.", "Input Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!pw.equals(cpw)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        boolean success = db.registerUsers(fn, ln, un, ea, pw);

        if (success) {
            JOptionPane.showMessageDialog(this, "Registration Successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
            new Login();
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Error occurred during Registration", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new Registration());
    }
}