import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class Pipe extends JFrame {
    private JComboBox<String> pipeTypeBox;
    private JTextField diameterField, lengthField, outletsField;
    private JLabel resultLabel;
    private Calculations calc;

    // Colors
    private final Color PRIMARY_COLOR = new Color(51, 153, 255);
    private final Color BG_COLOR = new Color(245, 245, 250);
    private final Color TEXT_COLOR = new Color(50, 50, 50);
    private final Color PANEL_BG = Color.WHITE;

    // Pipe Types
    private final String[] PIPE_TYPES = {"PVC", "HDPE", "GI", "Copper"};

    public Pipe() {
        calc = new Calculations();

        setTitle("Piping Setup - Uzima Drilling");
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

        JLabel headerLabel = new JLabel("Pipe Selection Page");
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
            new Tank();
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
        gbc.insets = new Insets(8, 0, 4, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.gridx = 0;

        // Pipe Type
        JLabel pipeLabel = createLabel("Select Pipe Type:");
        gbc.gridy = 0;
        formPanel.add(pipeLabel, gbc);

        pipeTypeBox = new JComboBox<>(PIPE_TYPES);
        styleComboBox(pipeTypeBox);
        gbc.gridy = 1;
        formPanel.add(pipeTypeBox, gbc);

        // Diameter Input
        JLabel diameterLabel = createLabel("Pipe Diameter (inches):");
        gbc.gridy = 2;
        formPanel.add(diameterLabel, gbc);

        diameterField = createTextField();
        gbc.gridy = 3;
        formPanel.add(diameterField, gbc);

        // Length Input
        JLabel lengthLabel = createLabel("Pipe Length (meters):");
        gbc.gridy = 4;
        formPanel.add(lengthLabel, gbc);

        lengthField = createTextField();
        gbc.gridy = 5;
        formPanel.add(lengthField, gbc);
        
        // Outlets Input
        JLabel outletsLabel = createLabel("Number of Outlets:");
        gbc.gridy = 6;
        formPanel.add(outletsLabel, gbc);

        outletsField = createTextField();
        gbc.gridy = 7;
        formPanel.add(outletsField, gbc);

        // Buttons
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        buttonPanel.setBackground(PANEL_BG);
        buttonPanel.setBorder(new EmptyBorder(20, 0, 10, 0));

        JButton confirmButton = createButton("Calculate");
        confirmButton.addActionListener(e -> calculateCosts());

        JButton finishButton = createButton("Finish");
        finishButton.setBackground(new Color(40, 167, 69)); // Green for finish
        finishButton.addActionListener(e -> {
            String diamStr = diameterField.getText().trim();
            String lenStr = lengthField.getText().trim();
            String outletStr = outletsField.getText().trim();

            if (diamStr.isEmpty() || lenStr.isEmpty() || outletStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Input Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                Session.pipeDiameter = Integer.parseInt(diamStr);
                Session.pipeLength = Integer.parseInt(lenStr);
                Session.pipeOutlets = Integer.parseInt(outletStr);
                Session.pipeType = (String) pipeTypeBox.getSelectedItem();

                new Final();
                dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid input. Please enter valid numbers.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        buttonPanel.add(confirmButton);
        buttonPanel.add(finishButton);

        gbc.gridy = 8;
        formPanel.add(buttonPanel, gbc);

        // Result Label
        resultLabel = new JLabel(" ");
        resultLabel.setFont(new Font("Segoe UI", Font.ITALIC, 14));
        resultLabel.setForeground(new Color(0, 100, 0));
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 9;
        formPanel.add(resultLabel, gbc);

        contentPanel.add(formPanel);

        // Information
        JPanel infoPanel = new JPanel(new BorderLayout());
        infoPanel.setBackground(PANEL_BG);
        infoPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)) ,
                new EmptyBorder(20, 20, 20, 20)
        ));

        JLabel infoTitle = new JLabel("Piping Cost Breakdown");
        infoTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        infoTitle.setForeground(PRIMARY_COLOR);
        infoTitle.setBorder(new EmptyBorder(0, 0, 10, 0));
        infoPanel.add(infoTitle, BorderLayout.NORTH);

        JTextArea infoArea = new JTextArea();
        infoArea.setEditable(false);
        infoArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        infoArea.setBackground(new Color(250, 250, 250));
        infoArea.setMargin(new Insets(10, 10, 10, 10));

        // Populate basic pipe costs
        StringBuilder infoText = new StringBuilder();
        infoText.append("=== Pipe Base Costs ===\n\n");
        for (String type : PIPE_TYPES) {
            int cost = calc.getPipe(type);
            infoText.append(String.format("- %s: %d per unit\n", type, cost));
        }
        infoText.append("\nNote: Total cost includes diameter charges, length fees, and outlet installations.");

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

    private JTextField createTextField() {
        JTextField field = new JTextField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY) ,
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
        String pipeType = (String) pipeTypeBox.getSelectedItem();
        String diamStr = diameterField.getText().trim();
        String lenStr = lengthField.getText().trim();
        String outletStr = outletsField.getText().trim();

        if (diamStr.isEmpty() || lenStr.isEmpty() || outletStr.isEmpty()) {
            resultLabel.setText("Please fill in all fields.");
            resultLabel.setForeground(Color.RED);
            return;
        }

        try {
            int diameter = Integer.parseInt(diamStr);
            int length = Integer.parseInt(lenStr);
            int outlets = Integer.parseInt(outletStr);

            int baseCost = calc.getPipe(pipeType);
            int lenCost = calc.getLength(length);
            int diameterCost = calc.getDiameter(diameter);
            int outletCost = calc.getOutlets(outlets);
            

            if (baseCost != -1) {
                 int totalEst = baseCost + lenCost + outletCost + diameterCost;
                 resultLabel.setText(String.format("<html>Est. Pipe Cost: <b>%d</b><br>(Base: %d, Len: %d, Diameter: %d, Outlets: %d)</html>",
                        totalEst, baseCost, lenCost, diameterCost, outletCost));
                 resultLabel.setForeground(new Color(0, 100, 0));
            } else {
                 resultLabel.setText("Error calculating pipe cost.");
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
        SwingUtilities.invokeLater(() -> new Pipe());
    }
}