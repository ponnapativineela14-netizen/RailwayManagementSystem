package dao;

import java.sql.*;
import model.Passenger;
import util.DBConnection;

public class PassengerDAO {

    // Register a new passenger
    public boolean registerPassenger(Passenger p) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "INSERT INTO Passenger(name, age, gender, email, phone, username, password) VALUES(?,?,?,?,?,?,?)")) {
            ps.setString(1, p.name);
            ps.setInt(2, p.age);
            ps.setString(3, p.gender);
            ps.setString(4, p.email);
            ps.setString(5, p.phone);
            ps.setString(6, p.username);
            ps.setString(7, p.password);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Login passenger
    public Passenger loginPassenger(String username, String password) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "SELECT * FROM Passenger WHERE username=? AND password=?")) {
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Passenger(rs.getInt("passenger_id"), rs.getString("name"), rs.getInt("age"),
                        rs.getString("gender"), rs.getString("email"), rs.getString("phone"),
                        rs.getString("username"), rs.getString("password"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }
}
