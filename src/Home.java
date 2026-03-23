import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class Home extends JFrame {

    // Colors
    private final Color PRIMARY_COLOR = new Color(51, 153, 255);
    private final Color BG_COLOR = new Color(245, 245, 250);
    private final Color TEXT_COLOR = new Color(50, 50, 50);
    private final Color PANEL_BG = Color.WHITE;

    public Home() {
        setTitle("Uzima Drilling System - Welcome");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 650);
        setLocationRelativeTo(null);

        // Main Container
        JPanel mainContainer = new JPanel(new BorderLayout());
        mainContainer.setBackground(BG_COLOR);

        // Header
        JPanel heroPanel = new JPanel();
        heroPanel.setLayout(new BoxLayout(heroPanel, BoxLayout.Y_AXIS));
        heroPanel.setBackground(PRIMARY_COLOR);
        heroPanel.setBorder(new EmptyBorder(50, 20, 50, 20));

        JLabel titleLabel = new JLabel("UZIMA DRILLING SYSTEM");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Providing Sustainable Water Solutions Since 2010");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        subtitleLabel.setForeground(new Color(230, 230, 230));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitleLabel.setBorder(new EmptyBorder(10, 0, 0, 0));

        heroPanel.add(titleLabel);
        heroPanel.add(subtitleLabel);
        mainContainer.add(heroPanel, BorderLayout.NORTH);

        // Content Section
        JPanel contentPanel = new JPanel(new GridBagLayout());
        contentPanel.setBackground(BG_COLOR);
        contentPanel.setBorder(new EmptyBorder(40, 60, 40, 60));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.weightx = 1.0;

        // About Us Section
        JLabel aboutHeader = new JLabel("About Our Services");
        aboutHeader.setFont(new Font("Segoe UI", Font.BOLD, 22));
        aboutHeader.setForeground(PRIMARY_COLOR);
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 15, 0);
        contentPanel.add(aboutHeader, gbc);

        String aboutText = "<html><div style='text-align: justify; line-height: 1.5;'>"
                + "At Uzima Drilling, we specialize in comprehensive water infrastructure development. "
                + "Our team of experts utilizes state-of-the-art drilling technology to reach deep aquifers, "
                + "ensuring a reliable and clean water supply for domestic, commercial, and industrial needs.<br><br>"
                + "<b>Our core services include:</b><br>"
                + "• Geological Surveys & Site Assessment<br>"
                + "• Precision Borehole Drilling (Core, Symmetrical, Geotechnical)<br>"
                + "• Advanced Water Pump Installation (Electric, Solar, Hand)<br>"
                + "• Tank Storage Solutions & Distribution Piping Systems"
                + "</div></html>";

        JLabel aboutContent = new JLabel(aboutText);
        aboutContent.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        aboutContent.setForeground(TEXT_COLOR);
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 40, 0);
        contentPanel.add(aboutContent, gbc);

        // Start Button
        JButton startButton = new JButton("Select Services");
        startButton.setFont(new Font("Segoe UI", Font.BOLD, 18));
        startButton.setBackground(PRIMARY_COLOR);
        startButton.setForeground(Color.BLACK);
        startButton.setFocusPainted(false);
        startButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        startButton.setBorder(new EmptyBorder(15, 40, 15, 40));
        
        startButton.addActionListener(e -> {
            new Client();
            dispose();
        });

        gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        contentPanel.add(startButton, gbc);

        mainContainer.add(contentPanel, BorderLayout.CENTER);

        // Footer
        JPanel footerPanel = new JPanel(new BorderLayout());
        footerPanel.setBackground(new Color(220, 220, 225));
        footerPanel.setBorder(new EmptyBorder(5, 10, 5, 10));

        JLabel footerLabel = new JLabel("© 2026 Uzima Drilling System. All rights reserved. Contact: info@uzimadrilling.com");
        footerLabel.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        footerPanel.add(footerLabel, BorderLayout.WEST);

        JButton adminBtn = new JButton("Admin Portal");
        adminBtn.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        adminBtn.setBackground(new Color(200, 200, 200));
        adminBtn.setBorder(new EmptyBorder(2, 5, 2, 5));
        adminBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        adminBtn.addActionListener(e -> {
            new Admin();
            dispose();
        });
        footerPanel.add(adminBtn, BorderLayout.EAST);

        mainContainer.add(footerPanel, BorderLayout.SOUTH);

        add(mainContainer);
        setVisible(true);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new Home());
    }
}