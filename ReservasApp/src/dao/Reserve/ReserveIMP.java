package dao.Reserve;

import model.Reserve;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReserveIMP implements ReserveRepository{

    private Connection connection;

    public ReserveIMP(Connection connection){
        this.connection = connection;
    }


    @Override
    public Reserve insert(Reserve reserve) {
        String sql = "INSERT INTO reserve(id_room, user_id, date, start_time, end_time);";
        try(PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, reserve.getId_Room());
            stmt.setInt(2, reserve.getUser().getUser_id());
            stmt.setDate(3, (Date) reserve.getDate());
            stmt.setTime(4, (Time) reserve.getStart_Time());
            stmt.setTime(5, (Time) reserve.getEnd_Time());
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
        return null;
    }

    @Override
    public List<Reserve> findAll() {
        List<Reserve> reserves = new ArrayList<>();
        String sql = "SELECT * FROM reserve;";

        try (PreparedStatement stmt = connection.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery()){

            while (rs.next()){
                rs.getInt()
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
