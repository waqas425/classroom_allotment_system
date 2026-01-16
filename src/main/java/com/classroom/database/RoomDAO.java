package com.classroom.database;

import com.classroom.model.Room;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RoomDAO {

    public void saveRoom(Room room) {
        String query = "INSERT INTO rooms (room_no, capacity) VALUES (?, ?) " +
                       "ON DUPLICATE KEY UPDATE capacity=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setString(1, room.getRoomNo());
            stmt.setInt(2, room.getCapacity());
            stmt.setInt(3, room.getCapacity());

            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void clearAll() {
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("DELETE FROM rooms");
        } catch (SQLException e) {
            e.printStackTrace();
        } // fk constraints might prevent this if students exist, but students have null on delete so it should be fine or order matters
    }

    public List<Room> getAllRooms() {
        List<Room> rooms = new ArrayList<>();
        String query = "SELECT * FROM rooms";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                rooms.add(new Room(
                    rs.getString("room_no"),
                    rs.getInt("capacity")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rooms;
    }
}
