package dao.Room;

import model.Room;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RoomIMP implements RoomRepository{

    private Connection connection;

    public RoomIMP(Connection connection){
        this.connection = connection;
    }

    @Override
    public Room insert(Room room) {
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

        }catch (SQLException e){
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Room update(Room obj) {
        return null;
    }

    @Override
    public boolean delete(int id) {
        return false;
    }

    @Override
    public Room findById(int id) {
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
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    @Override
    public List<Room> findAll() {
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
            e.printStackTrace();
            return new ArrayList<>();

        }
    }

    public Room findRoomByName(String room){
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
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }
}
