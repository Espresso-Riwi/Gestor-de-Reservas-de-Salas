package dao.Reserve;

import error.DataAccessException;
import model.Reserve;
import model.Room;
import model.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReserveIMP implements ReserveRepository{

    private final Connection connection;

    public ReserveIMP(Connection connection){
        this.connection = connection;
    }

    @Override
    public Reserve insert(Reserve reserve) throws DataAccessException {
        String sql = "INSERT INTO reserve(id_room, user_id, date, start_time, end_time) VALUES (?, ?, ?, ?, ?)";

        try {
            User user = findByDni(reserve.getDni());
            if (user == null) {
                throw new DataAccessException("User with DNI " + reserve.getDni() + " not found");
            }

            Room room = findRoomByName(reserve.getRoom());
            if (room == null) {
                throw new DataAccessException("Room " + reserve.getRoom() + " not found");
            }

            try(PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                stmt.setInt(1, room.getId_room());
                stmt.setInt(2, user.getUser_id());
                stmt.setDate(3, reserve.getDate());
                stmt.setTime(4, reserve.getStart_Time());
                stmt.setTime(5, reserve.getEnd_Time());
                stmt.executeUpdate();

                try (ResultSet rs = stmt.getGeneratedKeys()){
                    if (rs.next()){
                        reserve.setId_Reserve(rs.getInt(1));
                    }
                }
                return reserve;
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error inserting reserve: " + e.getMessage(), e);
        }
    }

    @Override
    public Reserve update(Reserve obj) throws DataAccessException {
        throw new DataAccessException("Update method not implemented yet");
    }

    @Override
    public boolean delete(int id) throws DataAccessException {
        throw new DataAccessException("Delete method not implemented yet");
    }

    @Override
    public Reserve findById(int id) throws DataAccessException {
        String sql = "SELECT * FROM reserve where id_reserve = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)){
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()){
                    return new Reserve(
                            rs.getInt("id_reserve"),
                            rs.getInt("id_room"),
                            rs.getDate("date"),
                            rs.getTime("start_time"),
                            rs.getTime("end_time"),
                            rs.getInt("user_id")
                    );
                }
                return null;
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error finding reserve by id: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Reserve> findAll() throws DataAccessException {
        List<Reserve> reserves = new ArrayList<>();
        String sql = """
        SELECT r.id_reserve, r.id_room, r.date, r.start_time, r.end_time, r.user_id,
               room.room, u.dni
        FROM reserve r
        INNER JOIN room ON r.id_room = room.id_room
        INNER JOIN user u ON r.user_id = u.user_id
        """;

        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()){

            while (rs.next()){
                reserves.add(new Reserve(
                        rs.getInt("id_reserve"),
                        rs.getString("room"),
                        rs.getDate("date"),
                        rs.getTime("start_time"),
                        rs.getTime("end_time"),
                        rs.getString("dni"))
                );
            }
            return reserves;
        } catch (SQLException e) {
            throw new DataAccessException("Error finding all reserves: " + e.getMessage(), e);
        }
    }

    private User findByDni(String dni) throws DataAccessException {
        String sql = "SELECT * FROM user WHERE dni = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, dni);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new User(
                            rs.getInt("user_id"),
                            rs.getString("name"),
                            rs.getString("dni"),
                            rs.getString("email")
                    );
                }
                return null;
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error finding user by DNI: " + e.getMessage(), e);
        }
    }

    private Room findRoomByName(String room) throws DataAccessException {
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
