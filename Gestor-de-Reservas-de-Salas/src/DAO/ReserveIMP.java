package DAO;

import Model.ReserveModel;
import config.DBConfig;
import errors.DataAccesException;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class ReserveIMP implements ReserveRepository {

    DBConfig dbConfig = new DBConfig();

    @Override
    public void createReserve(ReserveModel reserveModel) throws DataAccesException{
        String sql = "INSERT INTO reserve (id_reserve, id_room, date_reserve, start_time, end_time, organize) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = dbConfig.getConnection().prepareStatement(sql)) {

            ps.setInt(1, reserveModel.getId_reserve());
            ps.setInt(2, reserveModel.getId_room());
            ps.setDate(3, java.sql.Date.valueOf(reserveModel.getDate()));     
            ps.setTime(4, java.sql.Time.valueOf(reserveModel.getStart_time())); 
            ps.setTime(5, java.sql.Time.valueOf(reserveModel.getEnd_time()));
            ps.setString(6, reserveModel.getOrganize());

            int rows = ps.executeUpdate();
            System.out.println("Affected rows: " + rows);

        } catch (SQLException e) {
            throw new DataAccesException("Error inserting reservation", e);
        }
    }

    @Override 
    public ReserveModel searchReserve(int id_reserve) throws DataAccesException{
        String sql = "SELECT * FROM reserve WHERE id_reserve = ?";
        try (PreparedStatement ps = dbConfig.getConnection().prepareStatement(sql)) {

            ps.setInt(1, id_reserve);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new ReserveModel(
                        rs.getInt("id_reserve"),
                        rs.getInt("id_room"),
                        rs.getDate("date_reserve").toLocalDate(),
                        rs.getTime("start_time").toLocalTime(),  
                        rs.getTime("end_time").toLocalTime(),
                        rs.getString("organize")
                );
            }
            return null;

        } catch (SQLException e) {
            throw new DataAccesException("error searching reservation",e);
        }
    }

    @Override
    public ArrayList<ReserveModel> listReserve() throws DataAccesException{
        String sql = "SELECT * FROM reserve";
        ArrayList<ReserveModel> reserves = new ArrayList<>();

        try (PreparedStatement ps = dbConfig.getConnection().prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                reserves.add(new ReserveModel(
                        rs.getInt("id_reserve"),
                        rs.getInt("id_room"),
                        rs.getDate("date_reserve").toLocalDate(),
                        rs.getTime("start_time").toLocalTime(),
                        rs.getTime("end_time").toLocalTime(),
                        rs.getString("organize")
                ));
            }

        } catch (SQLException e) {
            throw new DataAccesException("Error listing reservations", e);
        }
        return reserves;
    }

    @Override 
    public void cancelReserve(int id_reserve) throws DataAccesException{
        String sql = "DELETE FROM reserve WHERE id_reserve = ?"; 
        try (PreparedStatement ps = dbConfig.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id_reserve);
            int rows = ps.executeUpdate();
            System.out.println("Affected rows: " + rows);
        } catch (SQLException e) {
            throw new DataAccesException("Error deleting reservation", e);    
        }
    }

    public boolean hasConflict(ReserveModel newReserve) throws DataAccesException{
    try {
        ArrayList<ReserveModel> reserves = listReserve();
        for (ReserveModel r : reserves) {
            if (r.getId_room() == newReserve.getId_room() && r.getDate().equals(newReserve.getDate())) {
                boolean aux = !(newReserve.getEnd_time().isBefore(r.getEnd_time()) || newReserve.getStart_time().isAfter(r.getEnd_time()));
                if (aux) {
                    return true;
                }
            }
            
        }
        return false;
    } catch (Exception e) {
        throw new DataAccesException("verifing conflicts error", e);
    }
    }
}
