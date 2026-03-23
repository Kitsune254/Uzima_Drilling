import javax.swing.*;
import java.sql.*;
import java.sql.PreparedStatement;


public class Calculations {
    Database db;
    Connection conn;
    public Calculations(){
        db = new Database();
        conn = db.conn;

    }

    public int getCost(String category){
        if (conn == null) return -1;
        int totalfee;
        try {
            String sql = "SELECT survey_fees, local_authority_fees FROM fees WHERE client_category = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, category.trim());
            ResultSet rs = pst.executeQuery();

            if (rs.next()){
                int surveyFees = rs.getInt("survey_fees");
                int localAuthorityFees = rs.getInt("local_authority_fees");
                totalfee = surveyFees + localAuthorityFees;
                return totalfee;
            }
        } catch (SQLException e){
            JOptionPane.showMessageDialog(null, "Error getting fees: " + e.getMessage());
        }
        return -1;
    }

    public String getAllClientCostDetails() {
        StringBuilder details = new StringBuilder();
        try {
            String sql = "SELECT client_category, survey_fees, local_authority_fees FROM fees";
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                String category = rs.getString("client_category");
                int surveyFees = rs.getInt("survey_fees");
                int localAuthorityFees = rs.getInt("local_authority_fees");
                details.append(String.format("- %s:\n    Survey Fees: %d\n    Local Authority Fees: %d\n", category, surveyFees, localAuthorityFees));
            }
        } catch (SQLException e) {
            return "Error loading client costs: " + e.getMessage();
        }
        return details.toString();
    }

    public String getAllDrillingCostDetails() {
        StringBuilder details = new StringBuilder();
        try {
            String sql = "SELECT drillingType, downpaymentFee FROM drilling_services";
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                String type = rs.getString("drillingType");
                int fee = rs.getInt("downpaymentFee");
                details.append(String.format("- %s: %d\n", type, fee));
            }
        } catch (SQLException e) {
            return "Error loading drilling costs: " + e.getMessage();
        }
        return details.toString();
    }

    public int getDrillingCost(String drillingType) {
        if (conn == null) return -1;
        try {
            String sql = "SELECT downpaymentFee FROM drilling_services WHERE drillingType = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, drillingType.trim());
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return rs.getInt("downpaymentFee");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error getting Drilling cost: " + e.getMessage());
        }
        return -1;
    }

    public int getPump(String pump){
        if (conn == null) return 0;
        int pumpFee;
        try{
            String sql = "SELECT cost FROM pumps WHERE LOWER(pump_type) = LOWER(?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, pump.trim());
            ResultSet rs = pst.executeQuery();
            if (rs.next()){
                pumpFee = rs.getInt("cost");
                return pumpFee;
            }
        } catch (SQLException e){
            JOptionPane.showMessageDialog(null, "Error getting Pump cost: " + e.getMessage());
        }
        return -1;
    }

    public int getDepth(int depth){
        int total;
        try{
            String sql = "SELECT cost_per_metre FROM depth_height WHERE ? BETWEEN min_value AND max_value";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, depth);
            ResultSet rs = pst.executeQuery();
            if (rs.next()){
                int depth_price =  rs.getInt("cost_per_metre");
                total = depth * depth_price;
                return total;
            }
        } catch (SQLException e){
            JOptionPane.showMessageDialog(null, "Error getting Depth and Height cost: " + e.getMessage());
        }
        return -1;
    }
    public int getHeight(int height){
        int total;
        try{
            String sql = "SELECT cost_per_metre FROM depth_height WHERE ? BETWEEN min_value AND max_value";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, height);
            ResultSet rs = pst.executeQuery();
            if (rs.next()){
                int height_price = rs.getInt("cost_per_metre");
                total = height * height_price;
                return total;
            }
        } catch (SQLException e){
            JOptionPane.showMessageDialog(null, "Error getting Height cost: " + e.getMessage());
        }
        return -1;
    }

    public int getCapacity(String material, int capacity){
        int total;
        try{
            String sql = "SELECT base_cost_per_litre FROM tanks WHERE tank_material = ? AND ? BETWEEN min_capacity_litres AND max_capacity_litres";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, material);
            pst.setInt(2, capacity);
            ResultSet rs = pst.executeQuery();
            if (rs.next()){
                int capacity_price =  rs.getInt("base_cost_per_litre");
                total = capacity * capacity_price;
                return total;
            }
        } catch (SQLException e){
            JOptionPane.showMessageDialog(null, "Error getting Capacity cost: " + e.getMessage());
        }
        return -1;
    }

    public int getPipe(String pipe){
        try {
            String sql = "SELECT base_cost FROM pipe_types WHERE pipe_type = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, pipe);
            ResultSet rs = pst.executeQuery();

            if (rs.next()){
                return rs.getInt("base_cost");
            }
        } catch (SQLException e){
            JOptionPane.showMessageDialog(null, "Error getting Pipe cost: " + e.getMessage());
        }
        return -1;
    }

    public int getDiameter(int diameter){
        int total;
        try{
            String sql = "SELECT price_per_m FROM diameter_ranges WHERE ? BETWEEN min_diameter AND max_diameter";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, diameter);
            ResultSet rs = pst.executeQuery();
            if (rs.next()){
                int diameter_price =  rs.getInt("price_per_m");
                total = diameter * diameter_price;
                return total;
            }
        } catch (SQLException e){
            JOptionPane.showMessageDialog(null, "Error getting Diameter cost: " + e.getMessage());
        }
        return -1;
    }

    public int getLength(int length){
        int totalfee;
        try{
            String sql = "SELECT length_price_per_m FROM length_ranges WHERE ? BETWEEN min_length AND max_length";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, length);
            ResultSet rs = pst.executeQuery();
            if (rs.next()){
                int lengthfee = rs.getInt("length_price_per_m");
                totalfee = length * lengthfee;
                return totalfee;
            }
        } catch (SQLException e){
            JOptionPane.showMessageDialog(null, "Error getting Length cost: " + e.getMessage());
        }
        return -1;
    }

    public int getOutlets(int outlet){
        int total;
        try{
            String sql = "SELECT price_per_outlet FROM outlet_ranges WHERE ? BETWEEN min_outlets AND max_outlets";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, outlet);
            ResultSet rs = pst.executeQuery();
            if (rs.next()){
                int outlet_price =  rs.getInt("price_per_outlet");
                total = outlet * outlet_price;
                return total;
            }
        } catch (SQLException e){
            JOptionPane.showMessageDialog(null, "Error getting Outlet cost: " + e.getMessage());
        }
        return -1;
    }
}
