import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Database extends Component {
    Connection conn;

    public Database(){
        try {
            conn = DriverManager.getConnection(
                    "jdbc:mysql://127.0.0.1:3306/uzima_database",
                    "root",
                    "Kitsune@254"
            );
        } catch (SQLException e){
            JOptionPane.showMessageDialog(null, "Database Connection Failed");
        }
    }


    public boolean registerUsers(String fname, String lname, String username, String email, String password){
        try{
            String sql = "INSERT INTO users (firstName, lastName, username, emailAddress, password) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, fname);
            pst.setString(2, lname);
            pst.setString(3, username);
            pst.setString(4, email);
            pst.setString(5, password);

            pst.executeUpdate();
            return true;
        } catch (SQLException e){
            JOptionPane.showMessageDialog(null, "Error registering the user: "+ e.getMessage());
            return false;
        }
    }


    public DefaultTableModel getUsersTable(){
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("First Name");
        model.addColumn("Last Name");
        model.addColumn("Username");
        model.addColumn("Email Address");

        try {
            // Updated to pull from 'users' table which is used by Registration.java
            String sql = "SELECT userID, firstName, lastName, username, emailAddress FROM users";
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()){
                model.addRow(new Object[]{
                        rs.getInt("userID"),
                        rs.getString("firstName"),
                        rs.getString("lastName"),
                        rs.getString("username"),
                        rs.getString("emailAddress")
                });
            }
        } catch (SQLException e){
            JOptionPane.showMessageDialog(null, "Error Loading users: " + e.getMessage());
        }
        return model;
    }

    public boolean updateUser(int id, String fname, String lname, String username, String email) {
        try {
            String sql = "UPDATE users SET firstName=?, lastName=?, username=?, emailAddress=? WHERE userID=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, fname);
            pst.setString(2, lname);
            pst.setString(3, username);
            pst.setString(4, email);
            pst.setInt(5, id);
            
            int rows = pst.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
             JOptionPane.showMessageDialog(null, "Error updating user: " + e.getMessage());
             return false;
        }
    }

    public boolean deleteUser(int id) {
        try {
            String sql = "DELETE FROM users WHERE userID=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, id);
            
            int rows = pst.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
             JOptionPane.showMessageDialog(null, "Error deleting user: " + e.getMessage());
             return false;
        }
    }

    public boolean login(String username, String password){
        try {
            String sql = "SELECT * FROM users WHERE userName = ? AND password = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, username);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();
            return rs.next();//if true
        } catch (SQLException e){
            JOptionPane.showMessageDialog(null, "Login Error: " + e.getMessage());
            return false;
        }
    }
}
