package dao.Room;

import error.DataAccessException;
import model.Room;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RoomIMP implements RoomRepository{

    private final Connection connection;

    public RoomIMP(Connection connection){
        this.connection = connection;
    }

    @Override
    public Room insert(Room room) throws DataAccessException {
        String sql = "INSERT INTO room(room, room_description, status) VALUES (?, ?, ?);";
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            stmt.setString(1, room.getRoom());
            stmt.setString(2, room.getRoom_Description());
            stmt.setString(3, "available");
            stmt.executeUpdate();

            try(ResultSet rs = stmt.getGeneratedKeys()){
                if (rs.next()){
                    room.setId_room(rs.getInt(1));
                }
            }
            return room;
        } catch (SQLException e){
            throw new DataAccessException("Error inserting room: " + e.getMessage(), e);
        }
    }

    @Override
    public Room update(Room obj) throws DataAccessException {
        throw new DataAccessException("Update method not implemented yet");
    }

    @Override
    public boolean delete(int id) throws DataAccessException {
        throw new DataAccessException("Delete method not implemented yet");
    }

    @Override
    public Room findById(int id) throws DataAccessException {
        String sql = "SELECT * FROM room where id_room = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)){
            stmt.setInt(1, id);
            try(ResultSet rs = stmt.executeQuery()){
                if (rs.next()){
                    return new Room(
                            rs.getInt("id_room"),
                            rs.getString("room"),
                            rs.getString("room_description")
                    );
                }
                return null;
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error finding room by id: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Room> findAll() throws DataAccessException {
        String sql = "SELECT * FROM room;";
        List<Room> roomList = new ArrayList<>();
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()){
            while (rs.next()){
                roomList.add(new Room(
                        rs.getInt("id_room"),
                        rs.getString("room"),
                        rs.getString("room_description")
                ));
            }
            return roomList;
        } catch (SQLException e) {
            throw new DataAccessException("Error finding all rooms: " + e.getMessage(), e);
        }
    }

    public Room findRoomByName(String room) throws DataAccessException {
        String sql = "SELECT * FROM room where room = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)){
            stmt.setString(1, room);
            try(ResultSet rs = stmt.executeQuery()){
                if (rs.next()){
                    return new Room(
                            rs.getInt("id_room"),
                            rs.getString("room"),
                            rs.getString("room_description")
                    );
                }
                return null;
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error finding room by name: " + e.getMessage(), e);
        }
    }
}
