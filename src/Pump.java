import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class Pump extends JFrame {
    private JComboBox<String> pumpBox;
    private JTextField depthField;
    private JLabel resultLabel;
    private Calculations calc;

    // Colors
    private final Color PRIMARY_COLOR = new Color(51, 153, 255);
    private final Color BG_COLOR = new Color(245, 245, 250);
    private final Color TEXT_COLOR = new Color(50, 50, 50);
    private final Color PANEL_BG = Color.WHITE;

    // Pump Types
    private final String[] PUMP_TYPES = {"Submersible electric pump", "Solar pump", "Hand pump"};

    public Pump() {
        calc = new Calculations();

        setTitle("Pump & Depth Setup - Uzima Drilling");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        // Main Container
        JPanel mainContainer = new JPanel(new BorderLayout());
        mainContainer.setBackground(BG_COLOR);

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setBorder(new EmptyBorder(10, 20, 10, 20));
        
        JLabel headerLabel = new JLabel("Pump & Borehole Depth Page");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel, BorderLayout.WEST);

        // Back Button in Header
        JButton backBtn = new JButton("Previous");
        backBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        backBtn.setForeground(Color.BLACK);
        backBtn.setBackground(new Color(0, 0, 0, 50)); // Transparent black
        backBtn.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBtn.addActionListener(e -> {
            new Client();
            dispose();
        });
        headerPanel.add(backBtn, BorderLayout.EAST);

        mainContainer.add(headerPanel, BorderLayout.NORTH);

        // Content Area
        JPanel contentPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        contentPanel.setBackground(BG_COLOR);
        contentPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Input Form
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(PANEL_BG);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)) ,
                new EmptyBorder(20, 30, 20, 30)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 0, 5, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.gridx = 0;

        // Pump Type
        JLabel pumpLabel = createLabel("Select Pump Type:");
        gbc.gridy = 0;
        formPanel.add(pumpLabel, gbc);

        pumpBox = new JComboBox<>(PUMP_TYPES);
        styleComboBox(pumpBox);
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 20, 0);
        formPanel.add(pumpBox, gbc);

        // Depth Input
        JLabel depthLabel = createLabel("Borehole Depth (meters):");
        gbc.insets = new Insets(10, 0, 5, 0);
        gbc.gridy = 2;
        formPanel.add(depthLabel, gbc);

        depthField = new JTextField();
        depthField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        depthField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 30, 0);
        formPanel.add(depthField, gbc);

        // Buttons Panel
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        buttonPanel.setBackground(PANEL_BG);

        JButton confirmButton = createButton("Calculate Costs");
        confirmButton.addActionListener(e -> calculateCosts());

        JButton nextButton = createButton("Next");
        nextButton.setBackground(new Color(70, 70, 70));
        nextButton.addActionListener(e -> {
            String depthStr = depthField.getText().trim();
            if (depthStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter the borehole depth.", "Input Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                Session.depth = Integer.parseInt(depthStr);
                Session.pumpType = (String) pumpBox.getSelectedItem();
                
                new Tank();
                dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid depth. Please enter a valid number.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        buttonPanel.add(confirmButton);
        buttonPanel.add(nextButton);

        gbc.gridy = 4;
        gbc.insets = new Insets(0, 0, 20, 0);
        formPanel.add(buttonPanel, gbc);

        // Result Label
        resultLabel = new JLabel(" ");
        resultLabel.setFont(new Font("Segoe UI", Font.ITALIC, 14));
        resultLabel.setForeground(new Color(0, 100, 0));
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 5;
        formPanel.add(resultLabel, gbc);

        contentPanel.add(formPanel);

        // Information
        JPanel infoPanel = new JPanel(new BorderLayout());
        infoPanel.setBackground(PANEL_BG);
        infoPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                new EmptyBorder(20, 20, 20, 20)
        ));

        JLabel infoTitle = new JLabel("Pump Cost Guide");
        infoTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        infoTitle.setForeground(PRIMARY_COLOR);
        infoTitle.setBorder(new EmptyBorder(0, 0, 10, 0));
        infoPanel.add(infoTitle, BorderLayout.NORTH);

        JTextArea infoArea = new JTextArea();
        infoArea.setEditable(false);
        infoArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        infoArea.setBackground(new Color(250, 250, 250));
        infoArea.setMargin(new Insets(10, 10, 10, 10));

        StringBuilder infoText = new StringBuilder();
        infoText.append("=== Available Pump Types ===\n\n");
        for (String type : PUMP_TYPES) {
            int cost = calc.getPump(type);
            infoText.append(String.format("- %s:\n    Estimated Cost: %d\n\n", type, cost));
        }
        infoArea.setText(infoText.toString());

        JScrollPane scrollPane = new JScrollPane(infoArea);
        scrollPane.setBorder(null);
        infoPanel.add(scrollPane, BorderLayout.CENTER);

        contentPanel.add(infoPanel);

        mainContainer.add(contentPanel, BorderLayout.CENTER);
        add(mainContainer);

        setVisible(true);
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setForeground(TEXT_COLOR);
        return label;
    }

    private void styleComboBox(JComboBox<String> box) {
        box.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        box.setBackground(Color.LIGHT_GRAY);
        ((JComponent) box.getRenderer()).setBorder(new EmptyBorder(5, 5, 5, 5));
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(PRIMARY_COLOR);
        btn.setForeground(Color.BLACK);
        btn.setFocusPainted(false);
        btn.setBorder(new EmptyBorder(10, 20, 10, 20));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void calculateCosts() {
        String pumpType = (String) pumpBox.getSelectedItem();
        String depthStr = depthField.getText().trim();
        int pumpCost = calc.getPump(pumpType);
        
        if (depthStr.isEmpty()) {
            resultLabel.setText("Please enter the borehole depth.");
            resultLabel.setForeground(Color.RED);
            return;
        }

        try {
            int depth = Integer.parseInt(depthStr);
            int depthCost = calc.getDepth(depth);
            resultLabel.setText(String.format("<html>Pump Cost: <b>%d</b><br> Depth Cost: <b>%d</b><br>Depth Recorded: %d meters</html>",
                    pumpCost, depthCost, depth));
            resultLabel.setForeground(new Color(0, 100, 0));
        } catch (NumberFormatException e) {
            resultLabel.setText("Invalid depth. Please enter a number.");
            resultLabel.setForeground(Color.RED);
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new Pump());
    }
}
