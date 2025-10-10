package DAO;
import Model.ReserveModel;
import config.DBConfig;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
public class ReserveIMP implements ReserveRepository{

    DBConfig dbConfig = new DBConfig();
    
    @Override
    public void createReserve(ReserveModel reserveModel){
        String sql = "INSERT INTO reserve (id_reserve, date, startTime, endTime, organize) VALUES(?,?,?,?,?);";
        try (PreparedStatement ps = dbConfig.getConnection().prepareStatement(sql)){
            int id_reserve = reserveModel.getId_reserve();
            String date = reserveModel.getDate();
            String startTime = reserveModel.getStartTime();
            String endTime = reserveModel.getEndTime();
            String organize = reserveModel.getOrganize();

            
            ps.setInt(1, id_reserve);
            ps.setString(2, date );
            ps.setString(3, startTime);
            ps.setString(4, endTime);
            ps.setString(5, organize);

            int rows = ps.executeUpdate();
            System.out.println("Affected rows: "+rows);

        } catch (SQLException e) {
             System.out.println("databse error"+e.getMessage());
        }    
    }

    @Override 
    public ReserveModel searchReserve(int id_reserve){
        String sql = "SELECT * FROM reserve WHERE id_reserve = ?";
        try (PreparedStatement ps = dbConfig.getConnection().prepareStatement(sql);){
            
            ps.setInt(1, id_reserve);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new ReserveModel(
                rs.getInt("id_reserve"),
                rs.getString("date"),
                rs.getString("startTime"),
                rs.getString("endTime"),
                rs.getString("organize")
                );

            }
        }catch(SQLException e){
             System.out.println("databse error"+e.getMessage());
        }
        return null;    
    }

    @Override
    public ArrayList<ReserveModel> listReserve(){
        String sql = "SELECT * FROM reserve ";
        ArrayList<ReserveModel> reserves = new ArrayList<>();
        try (PreparedStatement ps = dbConfig.getConnection().prepareStatement(sql);){

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                reserves.add (new ReserveModel(
                rs.getInt("id_reserve"),
                rs.getString("date"),
                rs.getString("startTime"),
                rs.getString("endTime"),
                rs.getString("organize")
                ));
                return reserves;
                
            }
        }catch(SQLException e){
             System.out.println("databse error"+e.getMessage());
        }
        return null;  
    }

    @Override 
    public void cancelReserve(int id_reserve){
        String sql = "DELETE * FROM reserve WHERE id = ?";
        try (PreparedStatement ps = dbConfig.getConnection().prepareStatement(sql);) {
            int rows = ps.executeUpdate();
            System.out.println("affected rows: "+rows);

        } catch (SQLException e) {
            System.out.println("databse error"+e.getMessage());
        }
    }

}
