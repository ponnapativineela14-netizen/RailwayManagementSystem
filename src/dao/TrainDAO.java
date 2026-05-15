package dao;

import java.sql.*;
import model.Train;
import util.DBConnection;

public class TrainDAO {

    // Add new train
    public boolean addTrain(Train t) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "INSERT INTO Train(train_name, source_station, destination_station, departure_time, arrival_time, total_seats, available_seats,train_type) VALUES(?,?,?,?,?,?,?,?)")) {
            ps.setString(1, t.name);
            ps.setString(2, t.source);
            ps.setString(3, t.destination);
            ps.setTime(4, t.departure);
            ps.setTime(5, t.arrival);
            ps.setInt(6, t.totalSeats);
            ps.setInt(7, t.availableSeats);
            ps.setString(8, t.type);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    // Update train details
    public boolean updateTrain(Train t) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "UPDATE Train SET train_name=?, source_station=?, destination_station=?, departure_time=?, arrival_time=?, total_seats=?, available_seats=?, train_type=? WHERE train_id=?")) {
            ps.setString(1, t.name); ps.setString(2, t.source); ps.setString(3, t.destination);
            ps.setTime(4, t.departure); ps.setTime(5, t.arrival);
            ps.setInt(6, t.totalSeats); ps.setInt(7, t.availableSeats); ps.setString(8, t.type);
            ps.setInt(9, t.id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    // Delete train
    public boolean deleteTrain(int trainId) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM Train WHERE train_id=?")) {
            ps.setInt(1, trainId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    // Update seats after booking/cancellation
    public boolean updateSeats(int trainId, int newAvailableSeats) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "UPDATE Train SET available_seats=? WHERE train_id=?")) {
            ps.setInt(1, newAvailableSeats);
            ps.setInt(2, trainId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }
}

