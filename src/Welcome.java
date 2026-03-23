import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class Welcome extends JFrame {
    private JButton registerBtn, loginBtn, adminBtn;

    // Colors
    private final Color PRIMARY_COLOR = new Color(51, 153, 255);
    private final Color BG_COLOR = new Color(245, 245, 250);
    private final Color TEXT_COLOR = new Color(50, 50, 50);
    private final Color PANEL_BG = Color.WHITE;

    public Welcome() {
        setTitle("Welcome - Uzima Drilling System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG_COLOR);

        // Hero Section (Top)
        JPanel heroPanel = new JPanel();
        heroPanel.setLayout(new BoxLayout(heroPanel, BoxLayout.Y_AXIS));
        heroPanel.setBackground(PRIMARY_COLOR);
        heroPanel.setBorder(new EmptyBorder(60, 20, 60, 20));

        JLabel titleLabel = new JLabel("Welcome to Uzima Drilling Company");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Your Reliable Partner in Borehole Drilling & Water Solutions");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        subtitleLabel.setForeground(new Color(230, 230, 230));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitleLabel.setBorder(new EmptyBorder(15, 0, 0, 0));

        heroPanel.add(titleLabel);
        heroPanel.add(subtitleLabel);
        mainPanel.add(heroPanel, BorderLayout.NORTH);

        //Navigation Section (Center)
        JPanel navPanel = new JPanel(new GridBagLayout());
        navPanel.setBackground(BG_COLOR);
        navPanel.setBorder(new EmptyBorder(40, 40, 40, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.weightx = 1.0;

        // Button Font
        Font btnFont = new Font("Segoe UI", Font.BOLD, 18);

        // Register Button
        registerBtn = createStyledButton("User Registration", new Color(173, 216, 230)); // Light Blue
        registerBtn.setFont(btnFont);
        gbc.gridy = 0;
        navPanel.add(registerBtn, gbc);

        // Login Button
        loginBtn = createStyledButton("User Login", new Color(144, 238, 144)); // Light Green
        loginBtn.setFont(btnFont);
        gbc.gridy = 1;
        navPanel.add(loginBtn, gbc);

        // Admin Button
        adminBtn = createStyledButton("Administrator Portal", new Color(255, 182, 193)); // Light Pink/Red
        adminBtn.setFont(btnFont);
        gbc.gridy = 2;
        navPanel.add(adminBtn, gbc);

        mainPanel.add(navPanel, BorderLayout.CENTER);

        // Footer
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(220, 220, 225));
        JLabel footerLabel = new JLabel("Select an option above to proceed with our system.");
        footerLabel.setFont(new Font("Segoe UI", Font.ITALIC, 14));
        footerLabel.setForeground(TEXT_COLOR);
        footerPanel.add(footerLabel);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        // Action Listeners
        registerBtn.addActionListener(e -> {
            new Registration();
            dispose();
        });

        loginBtn.addActionListener(e -> {
            new Login();
            dispose();
        });

        adminBtn.addActionListener(e -> {
            new Admin();
            dispose();
        });

        add(mainPanel);
        setVisible(true);
    }

    private JButton createStyledButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setBackground(bg);
        btn.setForeground(Color.BLACK);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY, 1),
                BorderFactory.createEmptyBorder(15, 30, 15, 30)
        ));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new Welcome());
    }
}