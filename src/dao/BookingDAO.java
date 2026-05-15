package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Booking;
import util.DBConnection;

public class BookingDAO {

    // Book a ticket
     public boolean bookTicket(Booking b) {
    String sql = "INSERT INTO Booking (pnr_number, passenger_id, train_id, journey_date, class_type, seats_booked, total_amount, booking_status, payment_method, payment_status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setString(1, b.pnr);
        ps.setInt(2, b.passengerId);
        ps.setInt(3, b.trainId);
        ps.setDate(4, (Date) b.journeyDate);
        ps.setString(5, b.classType);
        ps.setInt(6, b.seats);
        ps.setDouble(7, b.totalAmount);
        ps.setString(8, b.status);
        ps.setString(9, b.paymentMethod);
        ps.setString(10, b.paymentStatus);

        int rows = ps.executeUpdate();
        return rows > 0;
    } catch (SQLException e) {
        e.printStackTrace();  // log error
        return false;
    }
}

    // Cancel ticket (update booking status)
    public boolean cancelTicket(String pnr) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "UPDATE Booking SET booking_status='Cancelled' WHERE pnr_number=?")) {
            ps.setString(1, pnr);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    // View bookings by passenger
    public List<Booking> viewBookings(int passengerId) {
        List<Booking> bookings = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "SELECT * FROM Booking WHERE passenger_id=?")) {
            ps.setInt(1, passengerId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                bookings.add(new Booking(rs.getInt("booking_id"), rs.getString("pnr_number"),
                        rs.getInt("passenger_id"), rs.getInt("train_id"),
                        rs.getDate("journey_date"), rs.getString("class_type"),
                        rs.getInt("seats_booked"), rs.getDouble("total_amount"),
                        rs.getString("booking_status"), rs.getString("payment_method"),
                        rs.getString("payment_status")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return bookings;
    }
}

