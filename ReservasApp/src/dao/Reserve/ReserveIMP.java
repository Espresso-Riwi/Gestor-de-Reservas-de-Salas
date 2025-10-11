package dao.Reserve;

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
    public Reserve insert(Reserve reserve) {
        String sql = "INSERT INTO reserve(id_room, user_id, date, start_time, end_time);";
        User user = findByDni(reserve.getDni());
        Room room = findRoomByName(reserve.getRoom());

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
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Reserve update(Reserve obj) {
        return null;
    }

    @Override
    public boolean delete(int id) {
        return false;
    }

    @Override
    public Reserve findById(int id) {
        String sql = "SELECT * FROM reserve where id_reserve = ?;";

        try (PreparedStatement stmt = connection.prepareStatement(sql)){

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()){
                return new Reserve(
                        rs.getInt("id_reserve"),
                        rs.getInt("id_room"),
                        rs.getDate("date"),
                        rs.getTime("start_Time"),
                        rs.getTime("end_Time"),
                        rs.getInt("user_id")
                );
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    @Override
    public List<Reserve> findAll() {
        List<Reserve> reserves = new ArrayList<>();
        String sql = "SELECT * FROM reserve;";

        try (PreparedStatement stmt = connection.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery()){

            while (rs.next()){
                reserves.add(new Reserve(
                        rs.getInt("id_reserve"),
                        rs.getInt("id_room"),
                        rs.getDate("date"),
                        rs.getTime("start_Time"),
                        rs.getTime("end_Time"),
                        rs.getInt("user_id"))
                );
            }

            return reserves;
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    private User findByDni(String dni) {
        String sql = "SELECT * FROM user WHERE dni = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, dni);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new User(
                            rs.getString("name"),
                            rs.getString("dni"),
                            rs.getString("email")
                    );
                }
                return null; // 404 Not Found
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    private Room findRoomByName(String room){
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
