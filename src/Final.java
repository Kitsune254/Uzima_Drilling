import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class Final extends JFrame {

    // Colors
    private final Color PRIMARY_COLOR = new Color(51, 153, 255);
    private final Color BG_COLOR = new Color(245, 245, 250);
    private final Color PANEL_BG = Color.WHITE;
    
    private Calculations calc;

    public Final() {
        calc = new Calculations();
        
        setTitle("Final Report - Uzima Drilling");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 700);
        setLocationRelativeTo(null);

        // Main Container
        JPanel mainContainer = new JPanel(new BorderLayout());
        mainContainer.setBackground(BG_COLOR);

        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setBorder(new EmptyBorder(15, 0, 15, 0));
        JLabel headerLabel = new JLabel("Configuration Summary & Invoice");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel);
        mainContainer.add(headerPanel, BorderLayout.NORTH);

        // Receipt Area
        JTextArea receiptArea = new JTextArea();
        receiptArea.setEditable(false);
        receiptArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        receiptArea.setMargin(new Insets(20, 20, 20, 20));
        
        //  Calculate Costs
        
        // 1. Client & Fees
        // Trim inputs just in case to fix potential whitespace mismatches
        int clientFees = calc.getCost(Session.clientType != null ? Session.clientType.trim() : "");
        
        // 2. Drilling
        int drillingCost = calc.getDrillingCost(Session.drillingType != null ? Session.drillingType.trim() : "");
        
        // 3. Pump
        int pumpCost = calc.getPump(Session.pumpType != null ? Session.pumpType.trim() : "");
        
        // 4. Depth & Height
        int depthCost = calc.getDepth(Session.depth);
        int heightCost = calc.getHeight(Session.tankHeight);
        
        // 5. Tank Capacity
        int tankCost = calc.getCapacity(Session.tankMaterial != null ? Session.tankMaterial.trim() : "", Session.tankCapacity);
        
        // 6. Pipe Base
        int pipeBaseCost = calc.getPipe(Session.pipeType != null ? Session.pipeType.trim() : "");
        
        // 7. Pipe Length
        int pipeLengthCost = calc.getLength(Session.pipeLength);
        
        // 8. Pipe Outlets
        int outletsCost = calc.getOutlets(Session.pipeOutlets);
        
        // Subtotal
        // Note: We need to handle -1 errors (not found) by treating them as 0
        if (clientFees == -1) clientFees = 0;
        if (drillingCost == -1) drillingCost = 0;
        if (pumpCost == -1) pumpCost = 0;
        if (depthCost == -1) depthCost = 0;
        if (heightCost == -1) heightCost = 0;
        if (tankCost == -1) tankCost = 0;
        if (pipeBaseCost == -1) pipeBaseCost = 0;
        if (pipeLengthCost == -1) pipeLengthCost = 0;
        if (outletsCost == -1) outletsCost = 0;
        
        int totalPipeCost = pipeBaseCost + pipeLengthCost + outletsCost;
        
        int subTotal = clientFees + drillingCost + pumpCost + depthCost + heightCost + tankCost + totalPipeCost;
        
        // Tax (16%)
        double tax = subTotal * 0.16;
        
        // Grand Total
        double grandTotal = subTotal + tax;

        // --- Generate Report Text ---
        StringBuilder report = new StringBuilder();
        report.append("----------------------------------------------------------\n");
        report.append("                   UZIMA DRILLING SYSTEM                  \n");
        report.append("                       Final Invoice                      \n");
        report.append("----------------------------------------------------------\n\n");
        report.append("Date: " + java.time.LocalDate.now() + "\n\n");
        
        report.append("BILL TO:\n");
        report.append(String.format("  Category: %-25s  %10d\n", Session.clientType, clientFees));
        report.append("  (Includes Survey & Local Authority Fees)\n\n");
        
        report.append("DRILLING SERVICES:\n");
        report.append(String.format("  Type:     %-25s  %10d\n", Session.drillingType, drillingCost));
        report.append(String.format("  Depth:    %-25s \n", Session.depth + " m"));
        report.append(String.format("  Tank Hgt: %-25s \n", Session.tankHeight + " m"));
        report.append(String.format("  Depth Cost:                          %10d\n", depthCost));
        report.append(String.format("  Height Cost:                         %10d\n\n", heightCost));

        report.append("EQUIPMENT:\n");
        report.append(String.format("  Pump:     %-25s  %10d\n", Session.pumpType, pumpCost));
        report.append(String.format("  Tank:     %-25s \n", Session.tankMaterial + " (" + Session.tankCapacity + "L)"));
        report.append(String.format("  Tank Cost:                           %10d\n\n", tankCost));

        report.append("PIPING SYSTEM:\n");
        report.append(String.format("  Type:     %-25s  %10d\n", Session.pipeType, pipeBaseCost));
        report.append(String.format("  Length:   %-25s  %10d\n", Session.pipeLength + " m", pipeLengthCost));
        report.append(String.format("  Outlets:  %-25s  %10d\n", Session.pipeOutlets, outletsCost));
        report.append(String.format("  Sub-Total Pipe:                      %10d\n\n", totalPipeCost));
        
        report.append("----------------------------------------------------------\n");
        report.append(String.format("SUBTOTAL:                              %10d\n", subTotal));
        report.append(String.format("TAX (16%%):                              %10.2f\n", tax));
        report.append("----------------------------------------------------------\n");
        report.append(String.format("TOTAL AMOUNT PAYABLE:              KES %10.2f\n", grandTotal));
        report.append("----------------------------------------------------------\n");
        report.append("\n             Thank you for choosing Uzima Drilling!\n");

        receiptArea.setText(report.toString());

        JScrollPane scrollPane = new JScrollPane(receiptArea);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainContainer.add(scrollPane, BorderLayout.CENTER);

        // Bottom Button
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(BG_COLOR);
        buttonPanel.setBorder(new EmptyBorder(0, 0, 20, 0));
        
        JButton closeButton = new JButton("Close Application");
        closeButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        closeButton.setBackground(new Color(220, 53, 69)); // Red for close
        closeButton.setForeground(Color.BLACK);
        closeButton.setFocusPainted(false);
        closeButton.setBorder(new EmptyBorder(10, 20, 10, 20));
        closeButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        closeButton.addActionListener(e -> System.exit(0));

        buttonPanel.add(closeButton);
        mainContainer.add(buttonPanel, BorderLayout.SOUTH);

        add(mainContainer);
        setVisible(true);
    }

    public static void main(String[] args) {
         try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new Final());
    }
}