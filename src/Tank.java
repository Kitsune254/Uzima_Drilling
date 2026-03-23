import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class Tank extends JFrame {
    private JComboBox<String> materialBox;
    private JTextField heightField, capacityField;
    private JLabel resultLabel;
    private Calculations calc;

    // Colors
    private final Color PRIMARY_COLOR = new Color(51, 153, 255);
    private final Color BG_COLOR = new Color(245, 245, 250);
    private final Color TEXT_COLOR = new Color(50, 50, 50);
    private final Color PANEL_BG = Color.WHITE;

    // Tank Materials
    private final String[] MATERIALS = {"Plastic", "Stainless Steel"};

    public Tank() {
        calc = new Calculations();

        setTitle("Tank Setup - Uzima Drilling");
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

        JLabel headerLabel = new JLabel("Tank Selection Page");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel, BorderLayout.WEST);

        // Back Button
        JButton backBtn = new JButton("Previous");
        backBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        backBtn.setForeground(Color.BLACK);
        backBtn.setBackground(new Color(0, 0, 0, 50));
        backBtn.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBtn.addActionListener(e -> {
            new Pump();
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
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                new EmptyBorder(20, 30, 20, 30)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 0, 4, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.gridx = 0;

        // Material Type
        JLabel materialLabel = createLabel("Select Tank Material:");
        gbc.gridy = 0;
        formPanel.add(materialLabel, gbc);

        materialBox = new JComboBox<>(MATERIALS);
        styleComboBox(materialBox);
        gbc.gridy = 1;
        formPanel.add(materialBox, gbc);

        // Height Input
        JLabel heightLabel = createLabel("Tank Installation Height (meters):");
        gbc.gridy = 2;
        formPanel.add(heightLabel, gbc);

        heightField = createTextField();
        gbc.gridy = 3;
        formPanel.add(heightField, gbc);

        // Capacity Input
        JLabel capacityLabel = createLabel("Tank Capacity (litres):");
        gbc.gridy = 4;
        formPanel.add(capacityLabel, gbc);

        capacityField = createTextField();
        gbc.gridy = 5;
        formPanel.add(capacityField, gbc);

        // Buttons
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        buttonPanel.setBackground(PANEL_BG);
        buttonPanel.setBorder(new EmptyBorder(20, 0, 10, 0));

        JButton confirmButton = createButton("Calculate Costs");
        confirmButton.addActionListener(e -> calculateCosts());

        JButton nextButton = createButton("Next");
        nextButton.setBackground(new Color(70, 70, 70));
        nextButton.addActionListener(e -> {
            String heightStr = heightField.getText().trim();
            String capacityStr = capacityField.getText().trim();
            
            if (heightStr.isEmpty() || capacityStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Input Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            try {
                Session.tankHeight = Integer.parseInt(heightStr);
                Session.tankCapacity = Integer.parseInt(capacityStr);
                Session.tankMaterial = (String) materialBox.getSelectedItem();
                
                new Pipe();
                dispose();
            } catch (NumberFormatException ex) {
                 JOptionPane.showMessageDialog(this, "Invalid input. Please enter valid numbers.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        buttonPanel.add(confirmButton);
        buttonPanel.add(nextButton);

        gbc.gridy = 6;
        formPanel.add(buttonPanel, gbc);

        // Result Label
        resultLabel = new JLabel(" ");
        resultLabel.setFont(new Font("Segoe UI", Font.ITALIC, 14));
        resultLabel.setForeground(new Color(0, 100, 0));
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 7;
        formPanel.add(resultLabel, gbc);

        contentPanel.add(formPanel);

        // Information
        JPanel infoPanel = new JPanel(new BorderLayout());
        infoPanel.setBackground(PANEL_BG);
        infoPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                new EmptyBorder(20, 20, 20, 20)
        ));

        JLabel infoTitle = new JLabel("Tank Installation Guide");
        infoTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        infoTitle.setForeground(PRIMARY_COLOR);
        infoTitle.setBorder(new EmptyBorder(0, 0, 10, 0));
        infoPanel.add(infoTitle, BorderLayout.NORTH);

        JTextArea infoArea = new JTextArea();
        infoArea.setEditable(false);
        infoArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        infoArea.setBackground(new Color(250, 250, 250));
        infoArea.setMargin(new Insets(10, 10, 10, 10));

        infoArea.setText("=== Tank Selection ===\n\n" +
                "- Material impacts the base cost per litre.\n" +
                "- Height determines the elevation structure cost.\n" +
                "- Capacity ranges affect the price per litre.\n\n" +
                "Available Materials:\n" +
                "1. Plastic (Cost-effective)\n" +
                "2. Stainless Steel (Durable)\n\n" +
                "Note: Costs are calculated dynamically based on capacity ranges and installation height.");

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

    private JTextField createTextField() {
        JTextField field = new JTextField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        return field;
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
        String material = (String) materialBox.getSelectedItem();
        String heightStr = heightField.getText().trim();
        String capacityStr = capacityField.getText().trim();

        if (heightStr.isEmpty() || capacityStr.isEmpty()) {
            resultLabel.setText("Please fill in all fields.");
            resultLabel.setForeground(Color.RED);
            return;
        }

        try {
            int height = Integer.parseInt(heightStr);
            int capacity = Integer.parseInt(capacityStr);
            
            int capacityCost = calc.getCapacity(material, capacity);
            int heightCost = calc.getHeight(height);
            int totalCost = capacityCost + heightCost;
            
            if (capacityCost != -1) {
                resultLabel.setText(String.format("<html>Capacity Cost: <b>%d</b><br> Height Cost: <b>%d</b><br> Total Cost: <b>%d</b><br>Height: %d m, Capacity: %d L</html>",
                        capacityCost,heightCost, totalCost, height, capacity));
                resultLabel.setForeground(new Color(0, 100, 0));
            } else {
                resultLabel.setText("No pricing found for this capacity.");
                resultLabel.setForeground(Color.RED);
            }
        } catch (NumberFormatException e) {
            resultLabel.setText("Invalid input. Please enter numbers.");
            resultLabel.setForeground(Color.RED);
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new Tank());
    }
}