package dao;

import java.sql.*;
import model.Admin;
import util.DBConnection;

public class AdminDAO {

    // Admin login
    public boolean login(Admin a) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "SELECT * FROM Admin WHERE username=? AND password=?")) {
            ps.setString(1, a.username);
            ps.setString(2, a.password);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }
    public void ensureDefaultAdmin() {
    try (Connection conn = DBConnection.getConnection();
         Statement st = conn.createStatement()) {
        // Check if any admin exists
        ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM Admin");
        rs.next();
        if (rs.getInt(1) == 0) {
            // No admin exists → create one
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO Admin (username, password) VALUES (?, ?)");
            ps.setString(1, "admin");
            ps.setString(2, "admin123"); // default password
            ps.executeUpdate();
            System.out.println("Default admin created: admin/admin123");
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
}

}

